package frc.robot.subsystems.Vision;

import edu.wpi.first.math.Matrix;
import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.numbers.N1;
import edu.wpi.first.math.numbers.N3;
import edu.wpi.first.wpilibj.Notifier;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Robot;
import frc.robot.config.RobotConfig;
import frc.robot.config.RobotConfig.RobotType;
import frc.robot.subsystems.Vision.VisionIO.VisionData;
import frc.robot.subsystems.Vision.VisionIO.VisionEstimate;
import frc.robot.subsystems.Vision.real.Photonvision;
import frc.robot.subsystems.Vision.sim.PhotonvisionSim;
import frc.robot.config.VisionConfig;
import frc.robot.utils.LoggedTracer;
import frc.robot.utils.MiscUtils;
import java.util.Optional;
import org.littletonrobotics.junction.Logger;

public class Vision extends SubsystemBase {
  private final VisionIO io;
  private final VisionDataAutoLogged data = new VisionDataAutoLogged();

  private final Object ioLock = new Object();
  private final Notifier visionNotifier;

  private final Pose3d[] estimatedPoses;

  private final int numCameras = VisionConfig.cameraNames.length;
  private double avgLatency = 0;

  private boolean isEnabled = false;

  public Vision() {
    if (MiscUtils.getRobotType() == RobotType.REAL) {
      io = new Photonvision(data);
    } else {
      io = new PhotonvisionSim(data);
    }

    estimatedPoses = new Pose3d[numCameras];
    for (int i = 0; i < numCameras; i++) {
      estimatedPoses[i] = new Pose3d();
    }

    visionNotifier = new Notifier(this::runVisionThread);
    visionNotifier.setName("VisionThread");
    visionNotifier.startPeriodic(RobotConfig.General.VISION_LOOP_TIME_S);
  }

  public void setIsEnabled(boolean isEnabled) {
    this.isEnabled = isEnabled;
  }

  // Getters ///////////////////////////////////////////////////////////

  public VisionData getData() {
    return data;
  }

  public Optional<Pose3d> getRobotPoseFromTag(int tagId, int cameraIndex) {
    synchronized (ioLock) {
      return io.getRobotPoseFromTag(tagId, cameraIndex);
    }
  }

  // Misc //////////////////////////////////////////////////////////////

  /** Thrown when a vision estimate should be rejected. */
  private static class VisionEstimateRejectedException extends Exception {
    public VisionEstimateRejectedException(String reason) {
      super(reason);
    }
  }

  private Matrix<N3, N1> getStdDevs(VisionEstimate estimate)
      throws VisionEstimateRejectedException {
    int tagCount = estimate.tagsUsed().length;
    double[] distances = estimate.tagDistances();
    double[] ambiguities = estimate.ambiguity();
    Pose3d pose = estimate.estimatedPose();

    // ── 1. Reject if no tags ──────────────────────────────────────
    if (tagCount == 0) {
      throw new VisionEstimateRejectedException("No tags in estimate");
    }

    // ── 2. Compute averages ───────────────────────────────────────
    double avgDistance = 0;
    for (double d : distances)
      avgDistance += d;
    avgDistance /= distances.length;

    double avgAmbiguity = 0;
    for (double a : ambiguities)
      avgAmbiguity += a;
    avgAmbiguity /= ambiguities.length;

    // ── 3. Reject: too far away ───────────────────────────────────
    if (avgDistance > VisionConfig.MAX_TAG_DISTANCE_METERS) {
      throw new VisionEstimateRejectedException(
          "Avg tag distance "
              + String.format("%.2f", avgDistance)
              + " m exceeds max "
              + VisionConfig.MAX_TAG_DISTANCE_METERS
              + " m");
    }

    // ── 4. Reject: too ambiguous ──────────────────────────────────
    double ambiguityLimit = estimate.isMultiTag()
        ? VisionConfig.MAX_AMBIGUITY_MULTI_TAG
        : VisionConfig.MAX_AMBIGUITY_SINGLE_TAG;
    if (avgAmbiguity > ambiguityLimit) {
      throw new VisionEstimateRejectedException(
          "Avg ambiguity "
              + String.format("%.3f", avgAmbiguity)
              + " exceeds limit "
              + ambiguityLimit
              + (estimate.isMultiTag() ? " (multi-tag)" : " (single-tag)"));
    }

    // ── 5. Reject: estimate is not on the ground ─────────────────
    if (Math.abs(pose.getZ()) > VisionConfig.MAX_Z_ERROR_METERS) {
      throw new VisionEstimateRejectedException(
          "Pose Z "
              + String.format("%.2f", pose.getZ())
              + " m exceeds ground-plane tolerance ±"
              + VisionConfig.MAX_Z_ERROR_METERS
              + " m");
    }

    // ── 6. Reject: estimate is outside the field ─────────────────
    double x = pose.getX();
    double y = pose.getY();
    double margin = VisionConfig.FIELD_BORDER_MARGIN_METERS;
    if (x < -margin
        || x > VisionConfig.FIELD_LENGTH_METERS + margin
        || y < -margin
        || y > VisionConfig.FIELD_WIDTH_METERS + margin) {
      throw new VisionEstimateRejectedException(
          "Pose ("
              + String.format("%.2f", x)
              + ", "
              + String.format("%.2f", y)
              + ") is outside field bounds");
    }

    // ── 7. Base std devs from distance tier & tag count ──────────
    int tier = 0;

    for (double d : VisionConfig.STD_DEV_DISTANCE_TIERS) {
      if (avgDistance <= d) {
        break;
      }

      tier++;
    }

    Matrix<N3, N1> stdDevs = (tagCount >= 2)
        ? VisionConfig.MULTI_TAG_STD_DEVS.get(tier).copy()
        : VisionConfig.SINGLE_TAG_STD_DEVS.get(tier).copy();

    // ── 8. Scale by ambiguity ─────────────────────────────────────
    double ambiguityMultiplier = 1.0 + (avgAmbiguity * VisionConfig.AMBIGUITY_SCALE);
    for (int i = 0; i < 3; i++) {
      stdDevs.set(i, 0, stdDevs.get(i, 0) * ambiguityMultiplier);
    }

    // ── 9. Scale down for many tags (more tags -> more confidence)
    if (tagCount >= 3) {
      double tagMultiplier = 2.0 / tagCount;
      for (int i = 0; i < 3; i++) {
        stdDevs.set(i, 0, stdDevs.get(i, 0) * tagMultiplier);
      }
    }

    return stdDevs;
  }

  private void updatePoseEstimation() {
    avgLatency = 0;

    var latestEstimates = io.getLatestEstimates();
    var iterator = latestEstimates.iterator();

    while (iterator.hasNext()) {
      VisionEstimate estimate = iterator.next();

      Matrix<N3, N1> stdDevs;
      try {
        stdDevs = getStdDevs(estimate);
      } catch (VisionEstimateRejectedException e) {
        Logger.recordOutput(
            "Vision/Camera " + estimate.cameraIndex() + "/RejectedReason", e.getMessage());
        iterator.remove();
        continue;
      }

      Logger.recordOutput("Vision/Camera " + estimate.cameraIndex() + "/VisionEstimate", estimate);

      // SwerveDrivePoseEstimator.addVisionMeasurement is thread-safe
      Robot.swerve.addVisionMeasurement(
          estimate.estimatedPose().toPose2d(), estimate.timestampSeconds(), stdDevs);

      iterator.remove();
    }
  }

  private void runVisionThread() {
    synchronized (ioLock) {
      if (!isEnabled) {
        return;
      }

      try {
        io.updateData();
        updatePoseEstimation();
      } catch (Exception e) {
        System.out.println(e.getMessage());
      }
    }
  }

  @Override
  public void periodic() {
    logData();
    LoggedTracer.record("Vision");
  }

  private void logData() {
    Logger.processInputs("Vision", data);

    for (int i = 0; i < data.numCameras; i++) {
      String prefix = "Vision/Camera " + i;
      Logger.recordOutput(prefix + "/Connected", data.connected[i]);
      Logger.recordOutput(prefix + "/HasTarget", data.hasTarget[i]);
      Logger.recordOutput(prefix + "/TargetCount", data.targetCount[i]);
    }

    Logger.recordOutput("Vision/AvgLatency", avgLatency);
  }
}
