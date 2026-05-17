package frc.robot.config;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.units.measure.*;

public final class RobotConfig {
  public static boolean REPLAY_MODE = false;

  public enum RobotType {
    REAL,
    SIM
  }

  public enum ControlMode {
    BOTH,
    PILOT_ONLY,
    OPERATOR_ONLY,
    SIM,
    NONE
  }

  public static final class General {
    public static final double SUBSYSTEM_LOOP_TIME_S = 0.02;

    public static final double HIGH_FREQ_ODOMETRY_LOOP_TIME_S = 0.01;
    public static final double VISION_LOOP_TIME_S = 0.02;

    public static final double NOMINAL_BUS_VOLTAGE = 12.0;
  }

  public static final class CurrentLimits {
    public static final int DEFAULT_HIGH = 60;
    public static final int DEFAULT_MED = 40;
    public static final int DEFAULT_LOW = 20;

    public static final int DRIVE_STALL_CURRENT = 40;
    public static final int DRIVE_FREE_CURRENT = 40;

    public static final int TURN_STALL_CURRENT = 30;
    public static final int TURN_FREE_CURRENT = 30;

    public static final int CLIMB_CURRENT = DEFAULT_HIGH;
    public static final int ARM_CURRENT = DEFAULT_MED;
    public static final int SHOOTER_HOOD_CURRENT = DEFAULT_MED;
    public static final int INTAKE_ARM_CURRENT = DEFAULT_MED;
  }

  public static final class CAN {
    public static final int TIMEOUT_MS = 250;
    public static final int LONG_TIMEOUT_MS = 1000;
    public static final int CONFIG_TIMEOUT_MS = 5000;

    public static final int PDH_ID = 1;
    public static final int PIGEON_ID = 41;

    /** Module Settings: order is FL, FR, BL, BR */
    public static final int[] DRIVE_MOTOR_IDS = { 2, 4, 6, 8 };

    public static final int[] TURN_MOTOR_IDS = { 3, 5, 7, 9 };
    public static final int[] CANCODER_IDS = { 11, 12, 13, 14 };

    public static final int CLIMB_LEFT_ID = 17;
    public static final int CLIMB_RIGHT_ID = 18;

    public static final int INTAKE_ARM_MOTOR_ID = 20;
    public static final int[] INTAKE_ROLLER_MOTOR_IDS = { 22 };
    public static final int[] HOPPER_ROLLER_MOTOR_IDS = { 21 };
    public static final int[] INDEXER_ROLLER_MOTOR_IDS = { 23 };
    // public static final int[] SHOOTER_ROLLER_MOTOR_IDS = {24, 25, 26, 27};
    public static final int[] SHOOTER_ROLLER_MOTOR_IDS = { 25, 27 };

  }

  /** Configuration for driver/operator controllers. */
  public static final class Input {
    public static final int PILOT_PORT = 0;
    public static final int OPERATOR_PORT = 1;

    public static final double DEADBAND = 0.1;

    public static final double TRANSLATE_EXPO = 1.2;
    public static final double ROTATE_EXPO = 1.2;
  }

  /** Feature toggles and refresh rates that affect robot performance */
  public static final class Optimizations {
    public static final boolean USE_VISION = true;
    public static final int NON_ESSENTIAL_CAN_REFRESH_HZ = 50;
    public static final int ESSENTIAL_CAN_REFRESH_HZ = 120;
  }

  /** Acceptable tolerances for various robot actions */
  public static final class Accuracy {
    // default 3 mm/s tolerance for any subsystem movement
    public static final LinearVelocity DEFAULT_MOVEMENT_TOLERANCE = InchesPerSecond.of(0.1);

    public static final class Swerve {
      public static final Distance TRANSLATE_TOLERANCE = Inches.of(3);
      public static final Angle ROTATION_TOLERANCE = Degrees.of(3.5);
      public static final Angle MODULE_ROTATION_TOLERANCE = Degrees.of(.75);
    }

    public static final class Shooter {
      public static final Angle HOOD_ANGLE_TOLERANCE = Degrees.of(0.75);
      public static final AngularVelocity HOOD_VELOCITY_TOLERANCE = RadiansPerSecond.of(0.1);
      public static final AngularVelocity ROLLER_VELOCITY_TOLERANCE = RadiansPerSecond.of(10);
    }

    public static final class Intake {
      public static final Angle ARM_ANGLE_TOLERANCE = Radians.of(0.1);
      public static final AngularVelocity ARM_VELOCITY_TOLERANCE = DegreesPerSecond.of(0.5);
      public static final AngularVelocity ROLLER_VELOCITY_TOLERANCE = RadiansPerSecond.of(0.1);
    }

    public static final class Climb {
      public static final Distance CLIMB_HEIGHT_TOLERANCE = Inches.of(0.5);
      public static final LinearVelocity CLIMB_VELOCITY_TOLERANCE = InchesPerSecond.of(0.1);
    }

    public static final class Hopper {
      public static final AngularVelocity ROLLER_VELOCITY_TOLERANCE = RadiansPerSecond.of(0.1);
    }
  }
}
