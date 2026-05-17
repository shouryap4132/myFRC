package frc.robot.config;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecond;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.LinearVelocity;
import edu.wpi.first.wpilibj.GenericHID.RumbleType;
import edu.wpi.first.wpilibj2.command.StartEndCommand;
import frc.robot.Robot;
import frc.robot.utils.MiscUtils.ControlConfigBuilder;

public class RollerConfig {

  /** Enum for different roller states */
  public enum RollerStates {
    INTAKE(RadiansPerSecond.of(90)),
    OUTTAKE(RadiansPerSecond.of(-90)),

    RUN_HOPPER(RadiansPerSecond.of(90)),
    REVERSE_HOPPER(RadiansPerSecond.of(-45)),
    SHUFFLE_FORWARD(RadiansPerSecond.of(120)),
    SHUFFLE_REVERSE(RadiansPerSecond.of(-120)),
    MANUAL_PASS(RadiansPerSecond.of(315)),

    INDEX(RadiansPerSecond.of(350)),

    TEST_SLOW(RadiansPerSecond.of(10)),

    START_SHOOTER(RadiansPerSecond.of(100)),
    HIGH_SHOOTER_SPEED(RadiansPerSecond.of(182)),
    MEDIUM_SHOOTER_SPEED(RadiansPerSecond.of(130)),
    LOW_SHOOTER_SPEED(RadiansPerSecond.of(100)),

    SHOOT_TOWER(RadiansPerSecond.of(315)),

    SHOOT_TRENCH(RadiansPerSecond.of(315)),

    VELOCITY_TARGET(RadiansPerSecond.of(0)),

    STOP(RadiansPerSecond.of(0)),
    IDLE(RadiansPerSecond.of(0));

    // Radians / sec
    public final AngularVelocity rollerVelocity;

    private RollerStates(AngularVelocity velocity) {
      rollerVelocity = velocity;
    }
  }

  /** Base class for roller configurations */
  public abstract static class RollerConfigBase {
    public final MotorConfig[] motors;
    public final double momentOfInertia;
    public final double gearRatio;
    public final double measurementNoise;
    public final ControlConfigBuilder CONTROL_CONFIG;
    public final IdleMode idleMode;
    public final AngularVelocity velocityTolerance;
    public final boolean doUnjamDetection;
    public final Runnable onJammed;
    public final Current normalCurrent;

    RollerConfigBase(
        MotorConfig[] motors,
        double momentOfInertia,
        double gearRatio,
        double measurementNoise,
        ControlConfigBuilder CONTROL_CONFIG,
        IdleMode idleMode,
        AngularVelocity velocityTolerance, Constraints pidConstraints) {
      this.motors = motors;
      this.momentOfInertia = momentOfInertia;
      this.gearRatio = gearRatio;
      this.measurementNoise = measurementNoise;
      this.velocityTolerance = velocityTolerance;
      this.CONTROL_CONFIG = CONTROL_CONFIG;
      this.idleMode = idleMode;
      this.doUnjamDetection = false;
      this.onJammed = null;
      this.normalCurrent = Amps.of(0);
    }

    RollerConfigBase(
        MotorConfig[] motors,
        double momentOfInertia,
        double gearRatio,
        double measurementNoise,
        ControlConfigBuilder CONTROL_CONFIG,
        IdleMode idleMode,
        AngularVelocity velocityTolerance,
        boolean doUnjamDetection,
        Runnable onJammed,
        Current normalCurrent) {
         
      this.motors = motors;
      this.momentOfInertia = momentOfInertia;
      this.gearRatio = gearRatio;
      this.measurementNoise = measurementNoise;
      this.velocityTolerance = velocityTolerance;
      this.CONTROL_CONFIG = CONTROL_CONFIG;
      this.idleMode = idleMode;
      this.doUnjamDetection = doUnjamDetection;
      this.onJammed = onJammed;
      this.normalCurrent = normalCurrent;
    }

  }

  /** Configuration for the intake rollers */
  public static final class IntakeRollerConfig extends RollerConfigBase {

    public static final ControlConfigBuilder CONTROL_CONFIG = new ControlConfigBuilder().kP(0.01, 0.5).kS(0.35, 0)
        .kV(0.05988, 12.0 / 201.575);

    public static final int[] canIds = RobotConfig.CAN.INTAKE_ROLLER_MOTOR_IDS;
    public static final MotorConfig[] motorConfigs = new MotorConfig[] { new MotorConfig(canIds[0], false) };

    public IntakeRollerConfig() {
      super(
          motorConfigs,
          0.04,
          3,
          0.0,
          CONTROL_CONFIG,
          IdleMode.kCoast,
          RobotConfig.Accuracy.Intake.ROLLER_VELOCITY_TOLERANCE,
          new Constraints(
              1000,
              1000));
    }
  }

  /** Configuration for the hopper rollers */
  public static final class HopperRollerConfig extends RollerConfigBase {

    public static final ControlConfigBuilder CONTROL_CONFIG = new ControlConfigBuilder()
        .kP(0, 0.5)
        .kI(0)
        .kD(0)
        .kS(0.43, 0)
        .kV(12.0 / 174.4, 12.0 / 201.575);

    public static final int[] canIds = RobotConfig.CAN.HOPPER_ROLLER_MOTOR_IDS;
    public static final MotorConfig[] motorConfigs = new MotorConfig[] {
        new MotorConfig(canIds[0], false),
    };

    public HopperRollerConfig() {
      super(
          motorConfigs,
          0.04,
          3,
          0.0,
          CONTROL_CONFIG,
          IdleMode.kBrake,
          RobotConfig.Accuracy.Hopper.ROLLER_VELOCITY_TOLERANCE,
          true,
          () -> {
            new StartEndCommand(
                () -> Robot.hopperRollers.setState(RollerStates.REVERSE_HOPPER),
                () -> Robot.hopperRollers.setState(RollerStates.RUN_HOPPER),
                Robot.hopperRollers
            ).withTimeout(1.5);
          },
          
          // vv  TODO: BELOW VALUE NEEDS TO BE TESTED FOR  vv (basically just nominal amps of hopper at running speed)
          Amps.of(10));
    }
  }

  public static final class IndexerRollerConfig extends RollerConfigBase {

    public static final ControlConfigBuilder CONTROL_CONFIG =
        new ControlConfigBuilder()
            .kP(0.01, 0.5)
            .kI(0)
            .kD(0)
            .kS(0.11, 0)
            .kV((12.0 - 0.11) / 598.3, 12.0 / 201.575)
            .kA(0);

    private static int[] canIds = RobotConfig.CAN.INDEXER_ROLLER_MOTOR_IDS;

    private static MotorConfig[] motorConfigs = { new MotorConfig(canIds[0], true) };

    public IndexerRollerConfig() {
      super(
          motorConfigs,
          0.04,
          1,
          0.0,
          CONTROL_CONFIG,
          IdleMode.kBrake,
          RobotConfig.Accuracy.Hopper.ROLLER_VELOCITY_TOLERANCE, new Constraints(
              1000,
              1000));
    }
  }

  /** Configuration for the shooter rollers */
  public static final class ShooterRollerConfig extends RollerConfigBase {

    /** Radius of the shooter flywheel used to convert angular → linear velocity. */
    public static final double FLYWHEEL_RADIUS_M = Inches.of(2).in(Meters);

    /**
     * Pre-computed output (ball-exit) velocities for the three shooter speed tiers.
     */
    public static final LinearVelocity HIGH = MetersPerSecond.of(
        RollerStates.HIGH_SHOOTER_SPEED.rollerVelocity.in(RadiansPerSecond)
            * FLYWHEEL_RADIUS_M);

    public static final LinearVelocity MED = MetersPerSecond.of(
        RollerStates.MEDIUM_SHOOTER_SPEED.rollerVelocity.in(RadiansPerSecond)
            * FLYWHEEL_RADIUS_M);
    public static final LinearVelocity LOW = MetersPerSecond.of(
        RollerStates.LOW_SHOOTER_SPEED.rollerVelocity.in(RadiansPerSecond) * FLYWHEEL_RADIUS_M);

    public static final ControlConfigBuilder CONTROL_CONFIG =
        new ControlConfigBuilder().kP(0., 0.5).kI(0).kD(0).kS(0.21, 0).kV((12.0-0.21)/560.9, 0).kA(0);
    // .kP(0.15, 0.5)
    // .kI(0)
    // .kD(0)
    // .kS(.25, 0)
    // .kV(12.0 / 190, 12.0 / 201.575)
    // .kA(0);

    private static int[] canIds = RobotConfig.CAN.SHOOTER_ROLLER_MOTOR_IDS;

    /**
    private static MotorConfig[] motorConfigs = {
      new MotorConfig(canIds[0], false), // 24
      new MotorConfig(canIds[1], true), // 25
      new MotorConfig(canIds[2], false),  //26
      new MotorConfig(canIds[3], true) // 27
    };
     */
    private static MotorConfig[] motorConfigs = {
      new MotorConfig(canIds[0], true), // 25
      new MotorConfig(canIds[1], false) // 27
    };


    public ShooterRollerConfig() {
      super(
          motorConfigs,
          0.04,
          1,
          0.0,
          CONTROL_CONFIG,
          IdleMode.kCoast,
          RobotConfig.Accuracy.Shooter.ROLLER_VELOCITY_TOLERANCE, new Constraints(
              225,
              1000));
    }
  }

  /** Enum for different roller implementations */
  public enum RollerImplementations {
    INTAKE(new IntakeRollerConfig()),
    HOPPER(new HopperRollerConfig()),
    SHOOTER(new ShooterRollerConfig()),
    INDEXER(new IndexerRollerConfig());

    public final RollerConfigBase config;

    private RollerImplementations(RollerConfigBase config) {
      this.config = config;
    }
  }

  /**
   * A record representing the configuration for a single roller motor Stores the
   * CAN ID and whether
   * the motor is inverted or not
   */
  public record MotorConfig(int canId, boolean inverted) {
  };
}
