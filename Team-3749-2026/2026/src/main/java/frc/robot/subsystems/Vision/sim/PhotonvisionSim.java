package frc.robot.subsystems.Vision.sim;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Robot;
import frc.robot.config.VisionConfig;
import frc.robot.subsystems.Vision.VisionIO;
import frc.robot.subsystems.Vision.VisionDataAutoLogged;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.littletonrobotics.junction.Logger;
import org.photonvision.EstimatedRobotPose;
import org.photonvision.PhotonCamera;
import org.photonvision.PhotonPoseEstimator;
import org.photonvision.PhotonUtils;
import org.photonvision.simulation.PhotonCameraSim;
import org.photonvision.simulation.SimCameraProperties;
import org.photonvision.simulation.VisionSystemSim;
import org.photonvision.targeting.PhotonPipelineResult;
import org.photonvision.targeting.PhotonTrackedTarget;

/**
 * Simulation implementation of VisionIO using PhotonVision simulation. Handles all
 * PhotonVision-specific logic including simulated cameras and pose estimation via {@link
 * PhotonPoseEstimator}.
 */
public class PhotonvisionSim implements VisionIO {
  private final VisionDataAutoLogged data;
  private final PhotonCamera[] cameras;
  private final PhotonPoseEstimator[] poseEstimators;
  private final VisionSystemSim visionSim;

  /** The latest pipeline results per camera, stored for tag-query support. */
  private final List<PhotonPipelineResult>[] latestResultsList;

  /** Pose estimates produced by the most recent {@link #updateData()} call. */
  private List<VisionEstimate> latestEstimates = new ArrayList<>();

  private final int numCameras;

  /**
   * Constructor to make a new VisionSim object.
   *
   * @param data VisionDataAutoLogged object to update
   */
  @SuppressWarnings("unchecked")
  public PhotonvisionSim(VisionDataAutoLogged data) {
    this.data = data;

    numCameras = VisionConfig.cameraNames.length;
    data.numCameras = numCameras;

    cameras = new PhotonCamera[numCameras];
    poseEstimators = new PhotonPoseEstimator[numCameras];

    visionSim = new VisionSystemSim("main");
    visionSim.addAprilTags(VisionConfig.apriltagField);

    SimCameraProperties cameraProperties =
        new SimCameraProperties()
            .setCalibration(960, 720, Rotation2d.fromDegrees(148))
            .setCalibError(0.035, 0.01)
            .setFPS(55)
            .setAvgLatencyMs(50)
            .setLatencyStdDevMs(15);

    for (int i = 0; i < numCameras; i++) {
      cameras[i] = new PhotonCamera(VisionConfig.cameraNames[i]);
      poseEstimators[i] =
          new PhotonPoseEstimator(VisionConfig.apriltagField, VisionConfig.cameraTransforms[i]);

      PhotonCameraSim cameraSim = new PhotonCameraSim(cameras[i], cameraProperties);
      cameraSim.enableDrawWireframe(true);
      visionSim.addCamera(cameraSim, VisionConfig.cameraTransforms[i]);
    }

    data.connected = new boolean[numCameras];
    data.hasTarget = new boolean[numCameras];
    data.latestTimestampSeconds = new double[numCameras];
    data.targetCount = new int[numCameras];

    ArrayList<PhotonPipelineResult>[] lists = new ArrayList[numCameras];
    for (int i = 0; i < numCameras; i++) {
      lists[i] = new ArrayList<>();
    }
    latestResultsList = lists;
  }

  // VisionIO implementation ///////////////////////////////////////////

  @Override
  public void updateData() {
    visionSim.update(Robot.swerve.getPose());

    for (int i = 0; i < numCameras; i++) {
      data.connected[i] = cameras[i].isConnected();

      List<PhotonPipelineResult> results = cameras[i].getAllUnreadResults();
      latestResultsList[i] = results;

      if (!results.isEmpty()) {
        PhotonPipelineResult latest = results.get(results.size() - 1);
        data.hasTarget[i] = latest.hasTargets();
        data.targetCount[i] = latest.getTargets().size();
        data.latestTimestampSeconds[i] = latest.getTimestampSeconds();
      } else {
        data.hasTarget[i] = false;
        data.targetCount[i] = 0;
        data.latestTimestampSeconds[i] = 0;
      }

      // Run pose estimation for every unread result on this camera
      for (PhotonPipelineResult result : results) {
        if (!result.hasTargets()) {
          continue;
        }

        poseEstimators[i].addHeadingData(
            Timer.getTimestamp(), Robot.swerve.getPose().getRotation());

        Optional<EstimatedRobotPose> poseEstimate =
            poseEstimators[i].estimateCoprocMultiTagPose(result);

        if (poseEstimate.isEmpty()) {
          poseEstimate = poseEstimators[i].estimateLowestAmbiguityPose(result);
        }

        if (poseEstimate.isEmpty()) {
          continue;
        }

        EstimatedRobotPose est = poseEstimate.get();
        boolean isMultiTag =
            est.strategy
                == org.photonvision.PhotonPoseEstimator.PoseStrategy.MULTI_TAG_PNP_ON_COPROCESSOR;

        int[] tagIds =
            est.targetsUsed.stream().mapToInt(PhotonTrackedTarget::getFiducialId).toArray();

        double[] tagDistances =
            est.targetsUsed.stream()
                .mapToDouble(t -> t.getBestCameraToTarget().getTranslation().getNorm())
                .toArray();

        double[] ambiguityArray =
            est.targetsUsed.stream().mapToDouble(PhotonTrackedTarget::getPoseAmbiguity).toArray();

        latestEstimates.add(
            new VisionEstimate(
                est.estimatedPose,
                est.timestampSeconds,
                tagIds,
                tagDistances,
                ambiguityArray,
                isMultiTag,
                i));
      }
    }

    Logger.recordOutput("Vision/LatestEstimatesSize", latestEstimates.size());
  }

  @Override
  public List<VisionEstimate> getLatestEstimates() {
    return latestEstimates;
  }

  @Override
  public Optional<Pose3d> getRobotPoseFromTag(int tagId, int cameraIndex) {
    if (cameraIndex < 0 || cameraIndex >= numCameras) {
      return Optional.empty();
    }

    List<PhotonPipelineResult> results = latestResultsList[cameraIndex];
    if (results == null || results.isEmpty()) {
      return Optional.empty();
    }

    PhotonPipelineResult latestResult = results.get(results.size() - 1);
    if (!latestResult.hasTargets()) {
      return Optional.empty();
    }

    for (PhotonTrackedTarget target : latestResult.getTargets()) {
      if (target.getFiducialId() == tagId) {
        Optional<Pose3d> tagPose = VisionConfig.apriltagField.getTagPose(tagId);
        if (tagPose.isEmpty()) {
          return Optional.empty();
        }

        Pose3d robotPose =
            PhotonUtils.estimateFieldToRobotAprilTag(
                target.getBestCameraToTarget(),
                tagPose.get(),
                VisionConfig.cameraTransforms[cameraIndex].inverse());
        return Optional.of(robotPose);
      }
    }

    return Optional.empty();
  }

  // Helpers ///////////////////////////////////////////////////////////

  /** Compute the average distance from the camera to all tags used in an estimate. */
  private static double getAverageTagDistance(EstimatedRobotPose result) {
    double totalDistance = 0;
    int count = 0;

    for (PhotonTrackedTarget target : result.targetsUsed) {
      Transform3d bestCameraToTarget = target.getBestCameraToTarget();
      totalDistance += bestCameraToTarget.getTranslation().getNorm();
      count++;
    }

    return count > 0 ? totalDistance / count : 0;
  }
}
