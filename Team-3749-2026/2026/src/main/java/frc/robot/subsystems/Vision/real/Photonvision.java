package frc.robot.subsystems.Vision.real;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Robot;
import frc.robot.config.VisionConfig;
import frc.robot.subsystems.Vision.VisionDataAutoLogged;
import frc.robot.subsystems.Vision.VisionIO;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.littletonrobotics.junction.Logger;
import org.photonvision.EstimatedRobotPose;
import org.photonvision.PhotonCamera;
import org.photonvision.PhotonPoseEstimator;
import org.photonvision.PhotonUtils;
import org.photonvision.targeting.PhotonPipelineResult;
import org.photonvision.targeting.PhotonTrackedTarget;

/**
 * Real implementation of VisionIO using PhotonVision cameras. Handles all PhotonVision-specific
 * logic including camera management and pose estimation via {@link PhotonPoseEstimator}.
 */
public class Photonvision implements VisionIO {
  private final VisionDataAutoLogged data;
  private final PhotonCamera[] cameras;
  private final PhotonPoseEstimator[] poseEstimators;

  /** The latest pipeline results per camera, stored for tag-query support. */
  private final List<PhotonPipelineResult>[] latestResultsList;

  /** Pose estimates produced by the most recent {@link #updateData()} call. */
  private List<VisionEstimate> latestEstimates = new ArrayList<>();

  private final int numCameras;

  /**
   * Constructor to make a new VisionReal object.
   *
   * @param data VisionDataAutoLogged object to update
   */
  @SuppressWarnings("unchecked")
  public Photonvision(VisionDataAutoLogged data) {
    this.data = data;

    numCameras = VisionConfig.cameraNames.length;
    data.numCameras = numCameras;

    cameras = new PhotonCamera[numCameras];
    poseEstimators = new PhotonPoseEstimator[numCameras];

    for (int i = 0; i < numCameras; i++) {
      cameras[i] = new PhotonCamera(VisionConfig.cameraNames[i]);
      poseEstimators[i] =
          new PhotonPoseEstimator(VisionConfig.apriltagField, VisionConfig.cameraTransforms[i]);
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

        var estimate =
            new VisionEstimate(
                est.estimatedPose,
                est.timestampSeconds,
                tagIds,
                tagDistances,
                ambiguityArray,
                isMultiTag,
                i);

        Logger.recordOutput("Vision/LatestEstimate", estimate);

        latestEstimates.add(estimate);
      }
    }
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
}
