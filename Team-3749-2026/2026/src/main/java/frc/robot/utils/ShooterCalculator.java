package frc.robot.utils;

import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.Radians;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.units.measure.LinearVelocity;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.ShooterRollerConfig;
import frc.robot.config.ShooterConfig.ShooterSpecs;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ShooterCalculator {
	public record ShooterTarget(
			LinearVelocity velocity,
			Rotation2d driveHeading,
			double shotDistanceMeters,
			double timeOfFlightSeconds) {}

	private static final double G = 9.80665;
	private static final double V_MIN = ShooterRollerConfig.LOW.in(MetersPerSecond);
	private static final double V_MAX = ShooterRollerConfig.HIGH.in(MetersPerSecond);
	private static final double FIXED_LAUNCH_ANGLE_RAD = Math.PI / 2.0 - ShooterSpecs.HOOD_ANGLE.in(Radians);

	private static final double MIN_DIST_METERS = 0.25;
	private static final double MAX_DIST_METERS = 20.0;
	private static final int LOOKAHEAD_ITERS = 15;

	private record CacheKey(long xCm, long yCm, long txCm, long tyCm, long vxCm, long vyCm) {
		static CacheKey of(Pose2d pose, Translation2d target, ChassisSpeeds speeds) {
			return new CacheKey(
					Math.round(pose.getX() * 100.0),
					Math.round(pose.getY() * 100.0),
					Math.round(target.getX() * 100.0),
					Math.round(target.getY() * 100.0),
					Math.round(speeds.vxMetersPerSecond * 100.0),
					Math.round(speeds.vyMetersPerSecond * 100.0));
		}
	}

	private static final Map<CacheKey, Optional<ShooterTarget>> solutionCache = new HashMap<>();

	public static void clearCache() {
		solutionCache.clear();
	}

	public static Optional<ShooterTarget> getSolution(
			Pose2d robotPose, Translation2d target, double targetHeightMeters) {
		ChassisSpeeds fieldSpeeds = getFieldRelativeSpeeds(robotPose);

		CacheKey key = CacheKey.of(robotPose, target, fieldSpeeds);
		Optional<ShooterTarget> cached = solutionCache.get(key);
		if (cached != null) {
			return cached;
		}

		Optional<ShooterTarget> result = computeSolution(robotPose, fieldSpeeds, target, targetHeightMeters);
		solutionCache.put(key, result);
		return result;
	}

	public static Optional<ShooterTarget> getSolution(Translation2d target, double targetHeightMeters) {
		return getSolution(Robot.swerve.getPose(), target, targetHeightMeters);
	}

	static ChassisSpeeds getFieldRelativeSpeeds(Pose2d robotPose) {
		ChassisSpeeds robotSpeeds = Robot.swerve.getChassisSpeeds();
		return ChassisSpeeds.fromRobotRelativeSpeeds(robotSpeeds, robotPose.getRotation());
	}

	static double computeShotDistanceMeters(Pose2d robotPose, Translation2d target) {
		double distToRobot = robotPose.getTranslation().getDistance(target);
		double latOffset = ShooterSpecs.SHOOTER_OFFSET.getY();
		double longOffset = ShooterSpecs.SHOOTER_OFFSET.getX();

		if (distToRobot <= Math.abs(latOffset) + 1e-6) {
			return Double.NaN;
		}

		return Math.sqrt(distToRobot * distToRobot - latOffset * latOffset) - longOffset;
	}

	static Rotation2d computeDriveHeading(Pose2d robotPose, Translation2d target) {
		Translation2d robotToTarget = target.minus(robotPose.getTranslation());
		double distToRobot = robotToTarget.getNorm();
		if (distToRobot < 1e-6) {
			return robotPose.getRotation();
		}

		double fieldToTarget = robotToTarget.getAngle().getRadians();
		double lateral = ShooterSpecs.SHOOTER_OFFSET.getY();
		double headingOffset = Math.asin(MathUtil.clamp(lateral / distToRobot, -1.0, 1.0));
		return Rotation2d.fromRadians(fieldToTarget - headingOffset);
	}

	static double solveVelocityFixedHood(double shotDistanceMeters, double targetDeltaHeightMeters) {
		double tanA = Math.tan(FIXED_LAUNCH_ANGLE_RAD);
		double cosA = Math.cos(FIXED_LAUNCH_ANGLE_RAD);
		double rise = shotDistanceMeters * tanA - targetDeltaHeightMeters;

		if (rise <= 0.0 || Math.abs(cosA) < 1e-6) {
			return Double.NaN;
		}

		return (shotDistanceMeters / cosA) * Math.sqrt(G / (2.0 * rise));
	}

	private static Optional<ShooterTarget> computeSolution(
			Pose2d robotPose,
			ChassisSpeeds fieldVelocity,
			Translation2d target,
			double targetHeightMeters) {
		Pose2d predictedPose = robotPose;
		Translation2d robotVelVec =
				new Translation2d(fieldVelocity.vxMetersPerSecond, fieldVelocity.vyMetersPerSecond);

		double targetDeltaHeightMeters = targetHeightMeters - ShooterSpecs.SHOOTER_OFFSET.getZ();
		double shotDistanceMeters = 0.0;
		double velocityMetersPerSecond = 0.0;
		double tofSeconds = 0.0;

		for (int i = 0; i < LOOKAHEAD_ITERS; i++) {
			shotDistanceMeters = computeShotDistanceMeters(predictedPose, target);
			if (Double.isNaN(shotDistanceMeters)
					|| shotDistanceMeters < MIN_DIST_METERS
					|| shotDistanceMeters > MAX_DIST_METERS) {
				return Optional.empty();
			}

			velocityMetersPerSecond = solveVelocityFixedHood(shotDistanceMeters, targetDeltaHeightMeters);
			if (Double.isNaN(velocityMetersPerSecond)
					|| velocityMetersPerSecond < V_MIN
					|| velocityMetersPerSecond > V_MAX) {
				return Optional.empty();
			}

			tofSeconds = shotDistanceMeters / (velocityMetersPerSecond * Math.cos(FIXED_LAUNCH_ANGLE_RAD));
			predictedPose =
					new Pose2d(robotPose.getTranslation().plus(robotVelVec.times(tofSeconds)), robotPose.getRotation());
		}

		Rotation2d heading = computeDriveHeading(predictedPose, target);
		return Optional.of(
				new ShooterTarget(
						MetersPerSecond.of(velocityMetersPerSecond),
						heading,
						shotDistanceMeters,
						tofSeconds));
	}
}
