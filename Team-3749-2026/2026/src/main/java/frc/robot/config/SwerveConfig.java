package frc.robot.config;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.Vector;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.numbers.N3;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.units.measure.*;
import frc.robot.utils.MiscUtils;
import java.util.Map;

/**
 * All constants for the swerve subsystem and swerve modules
 *
 * @author Noah Simon
 * @author Neel Adem
 * @author Rohin Sood
 * @author Raadwan Masum
 */
public final class SwerveConfig {

  private SwerveConfig() {}

  public static final class Control {
    public static final MiscUtils.ControlConfigBuilder MODULE_DRIVE_CONFIG =
        new MiscUtils.ControlConfigBuilder().kP(0.3).kI(0).kD(0).kS(0.17).kV(2.765);

    public static final MiscUtils.ControlConfigBuilder MODULE_TURN_CONFIG =
        new MiscUtils.ControlConfigBuilder().kP(2.6).kI(0).kD(0.05).kS(0.2).kV(0);

    public static final double[] TRANSLATE_PID = new double[] {2, 1, 0.1};
    public static final double[] ROTATE_PID = new double[] {6.22, 0.6, 0.4};

    public static final double TRANSLATE_I_RANGE = 0.3;
    public static final double ROTATE_I_RANGE = 0.1;

    public static final double SPEED_SCALE = 1.0;

    public static final LinearVelocity MAX_VELOCITY = MetersPerSecond.of(4.3 * SPEED_SCALE);
    public static final LinearAcceleration MAX_ACCEL = MetersPerSecondPerSecond.of(3.3);

    public static final AngularVelocity MAX_ANGULAR_VELOCITY =
        RadiansPerSecond.of(11 * SPEED_SCALE);
    public static final AngularAcceleration MAX_ANGULAR_ACCEL = RadiansPerSecondPerSecond.of(9.0);

    public static final Constraints TRANSLATE_CONSTRAINTS =
        new Constraints(MAX_VELOCITY.in(MetersPerSecond), MAX_ACCEL.in(MetersPerSecondPerSecond));
    public static final Constraints ROTATE_CONSTRAINTS =
        new Constraints(
            MAX_ANGULAR_VELOCITY.in(RadiansPerSecond),
            MAX_ANGULAR_ACCEL.in(RadiansPerSecondPerSecond));
  }

  public static final class Motor {
    public static final double DRIVE_GEARING = 6.75;
    public static final double TURN_GEARING = 12.8;

    public static final Angle[] CANCODER_OFFSET = {
      Radians.of(0.486+2.281), Radians.of(-0.709-0.414), Radians.of(1.206+0.776), Radians.of(-2.711+3.63)
    };

    public static final boolean[] DRIVE_INVERTED = {false, true, false, true};
    public static final boolean[] TURN_INVERTED = {false, false, false, false};
  }

  public static final class Drivetrain {
    public static final Distance WHEEL_DIAMETER = Inches.of(4);
    // Distance between right and left wheels
    public static final Distance TRACK_WIDTH = Inches.of(26);
    // Distance between front and back wheels
    public static final Distance WHEEL_BASE = Inches.of(26);
    public static final SwerveDriveKinematics DRIVE_KINEMATICS =
        new SwerveDriveKinematics(
            new Translation2d(WHEEL_BASE.div(2), TRACK_WIDTH.div(2)), // front
            // left
            new Translation2d(WHEEL_BASE.div(2), TRACK_WIDTH.div(-2)), // front right
            new Translation2d(WHEEL_BASE.div(-2), TRACK_WIDTH.div(2)), // back left
            new Translation2d(WHEEL_BASE.div(-2), TRACK_WIDTH.div(-2))); // back right
    public static final Map<Integer, String> MODULE_NAMES =
        Map.of(0, "0 (FL)", 1, "1 (FR)", 2, "2 (BL)", 3, "3 (BR)");

    // Moment of inertia for simulation (kg*m^2)
    public static final double TRANSLATE_MOI = 0.025;
    public static final double ROTATE_MOI = 0.004;
  }

  public static final class PoseEstimator {
    public static final Pose2d INITIAL_POSE =
        new Pose2d(new Translation2d(5.773, 3.963), Rotation2d.fromDegrees(0));

    public static final Vector<N3> STATE_STD_DEVS = VecBuilder.fill(0.045, 0.045, 0.004);
    public static final Vector<N3> VISION_STD_DEVS = VecBuilder.fill(1e-6, 1e-6, 1e-6);
  }
}
