package frc.robot.utils;

import static edu.wpi.first.units.Units.MetersPerSecond;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import frc.robot.Robot;
import frc.robot.config.ShooterConfig.ShooterSpecs;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ShooterCalculatorInterpolated {
  private static final double FIXED_LAUNCH_ANGLE_RAD =
      Math.PI / 2.0 - ShooterSpecs.HOOD_ANGLE.in(edu.wpi.first.units.Units.Radians);

  private static final int LOOKAHEAD_ITERS = 15;
  private static final double MIN_DIST_METERS = 0.25;
  private static final double MAX_DIST_METERS = 20.0;

  private static final InterpolatingDoubleTreeMap hubVelocityMap = new InterpolatingDoubleTreeMap();
  private static final InterpolatingDoubleTreeMap passVelocityMap = new InterpolatingDoubleTreeMap();

  static {
    // Seeded hub points (distance meters -> exit velocity m/s).
    hubVelocityMap.put(1.0, 5.2);
    hubVelocityMap.put(1.7, 5.8);
    hubVelocityMap.put(2.4, 6.5);
    hubVelocityMap.put(3.1, 7.2);
    hubVelocityMap.put(3.8, 8.0);
    hubVelocityMap.put(4.6, 8.8);

    // Seeded pass points for corner passing (distance meters -> exit velocity m/s).
    passVelocityMap.put(2.0, 5.6);
    passVelocityMap.put(3.0, 6.3);
    passVelocityMap.put(4.0, 7.2);
    passVelocityMap.put(5.0, 8.1);
    passVelocityMap.put(6.0, 9.0);
  }

  private record CacheKey(long xCm, long yCm, long txCm, long tyCm, long vxCm, long vyCm, boolean passMode) {
    static CacheKey of(Pose2d pose, Translation2d target, ChassisSpeeds speeds, boolean passMode) {
      return new CacheKey(
          Math.round(pose.getX() * 100.0),
          Math.round(pose.getY() * 100.0),
          Math.round(target.getX() * 100.0),
          Math.round(target.getY() * 100.0),
          Math.round(speeds.vxMetersPerSecond * 100.0),
          Math.round(speeds.vyMetersPerSecond * 100.0),
          passMode);
    }
  }

  private static final Map<CacheKey, Optional<ShooterCalculator.ShooterTarget>> solutionCache =
      new HashMap<>();

  public static void clearCache() {
    solutionCache.clear();
  }

  public static Optional<ShooterCalculator.ShooterTarget> getHubSolution(
      Pose2d robotPose, Translation2d target) {
    return getSolution(robotPose, target, false);
  }

  public static Optional<ShooterCalculator.ShooterTarget> getHubSolution(Translation2d target) {
    return getHubSolution(Robot.swerve.getPose(), target);
  }

  public static Optional<ShooterCalculator.ShooterTarget> getPassSolution(
      Pose2d robotPose, Translation2d target) {
    return getSolution(robotPose, target, true);
  }

  public static Optional<ShooterCalculator.ShooterTarget> getPassSolution(Translation2d target) {
    return getPassSolution(Robot.swerve.getPose(), target);
  }

  private static Optional<ShooterCalculator.ShooterTarget> getSolution(
      Pose2d robotPose, Translation2d target, boolean passMode) {
    ChassisSpeeds fieldSpeeds = ShooterCalculator.getFieldRelativeSpeeds(robotPose);

    CacheKey key = CacheKey.of(robotPose, target, fieldSpeeds, passMode);
    Optional<ShooterCalculator.ShooterTarget> cached = solutionCache.get(key);
    if (cached != null) {
      return cached;
    }

    Optional<ShooterCalculator.ShooterTarget> result =
        computeSolution(robotPose, fieldSpeeds, target, passMode);
    solutionCache.put(key, result);
    return result;
  }

  private static Optional<ShooterCalculator.ShooterTarget> computeSolution(
      Pose2d robotPose,
      ChassisSpeeds fieldVelocity,
      Translation2d target,
      boolean passMode) {
    Pose2d predictedPose = robotPose;
    Translation2d robotVelVec =
        new Translation2d(fieldVelocity.vxMetersPerSecond, fieldVelocity.vyMetersPerSecond);

    InterpolatingDoubleTreeMap velocityMap = passMode ? passVelocityMap : hubVelocityMap;

    double shotDistanceMeters = 0.0;
    double velocityMetersPerSecond = 0.0;
    double tofSeconds = 0.0;

    for (int i = 0; i < LOOKAHEAD_ITERS; i++) {
      shotDistanceMeters = ShooterCalculator.computeShotDistanceMeters(predictedPose, target);
      if (Double.isNaN(shotDistanceMeters)
          || shotDistanceMeters < MIN_DIST_METERS
          || shotDistanceMeters > MAX_DIST_METERS) {
        return Optional.empty();
      }

      velocityMetersPerSecond = velocityMap.get(shotDistanceMeters);
      if (Double.isNaN(velocityMetersPerSecond) || velocityMetersPerSecond <= 0.0) {
        return Optional.empty();
      }

      tofSeconds = shotDistanceMeters / (velocityMetersPerSecond * Math.cos(FIXED_LAUNCH_ANGLE_RAD));
      predictedPose =
          new Pose2d(robotPose.getTranslation().plus(robotVelVec.times(tofSeconds)), robotPose.getRotation());
    }

    return Optional.of(
        new ShooterCalculator.ShooterTarget(
            MetersPerSecond.of(velocityMetersPerSecond),
            ShooterCalculator.computeDriveHeading(predictedPose, target),
            shotDistanceMeters,
            tofSeconds));
  }
}
