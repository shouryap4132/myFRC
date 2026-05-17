package frc.robot.subsystems.Vision;

import edu.wpi.first.math.geometry.Pose3d;
import java.util.List;
import org.littletonrobotics.junction.AutoLog;

/**
 * IO interface for vision subsystem. Implementations handle all vendor-specific camera and
 * pose-estimation logic (e.g. PhotonVision) and expose results through a vendor-agnostic {@link
 * VisionEstimate} record.
 */
public interface VisionIO {

  /**
   * A single, vendor-agnostic pose estimate produced by the IO layer.
   *
   * @param estimatedPose field-relative robot pose
   * @param timestampSeconds FPGA timestamp of the observation
   * @param tagsUsed the fiducial IDs of the tags used for this estimate
   * @param tagDistances the distances to the tags used
   * @param ambiguity[] ambiguity values from the pose estimation
   * @param isMultiTag whether the estimate used multi-tag PnP
   * @param cameraIndex which camera produced this estimate
   */
  public record VisionEstimate(
      Pose3d estimatedPose,
      double timestampSeconds,
      int[] tagsUsed,
      double[] tagDistances,
      double[] ambiguity,
      boolean isMultiTag,
      int cameraIndex) {}

  @AutoLog
  public static class VisionData {
    public int numCameras = 1;
    public boolean[] connected = new boolean[numCameras];
    public boolean[] hasTarget = new boolean[numCameras];
    public double[] latestTimestampSeconds = new double[numCameras];
    public int[] targetCount = new int[numCameras];
  }

  public void updateData();

  public List<VisionEstimate> getLatestEstimates();

  public java.util.Optional<Pose3d> getRobotPoseFromTag(int tagId, int cameraIndex);
}
