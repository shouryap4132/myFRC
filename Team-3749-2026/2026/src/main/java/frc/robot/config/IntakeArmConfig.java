package frc.robot.config;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.units.measure.*;
import frc.robot.utils.MiscUtils;

public class IntakeArmConfig {
  public static class IntakeArmSpecs {
    public static final double GEARING = 48.0; // (64.0/24.0) * (45.0/40.0) * 16.0;
    public static final double ABSOLUTE_ENCODER_GEARING = 64.0 / 24.0;

    public static final Distance INTAKE_ARM_LENGTH = Centimeters.of(38.7);
    public static final Mass INTAKE_ARM_MASS = Pounds.of(6.847);

    public static final double INTAKE_ARM_MOI =
        INTAKE_ARM_MASS.in(Kilograms) * INTAKE_ARM_LENGTH.in(Meters) * INTAKE_ARM_LENGTH.in(Meters);

    public static final Angle ABSOLUTE_ENCODER_OFFSET = Radians.of(0.321);

    // from the horizontal, with the intake arm fully extended outwards.
    public static final Angle MIN_ANGLE = Radians.of(0);
    public static final Angle MAX_ANGLE = Radians.of(1.77);
    // note: ^ values have been updated according to CAD :)

    public static final boolean SIMULATE_GRAVITY = false;
    public static final boolean IS_INVERTED = true;
  }

  public static class IntakeArmControl {

    public static final AngularVelocity MAX_VELOCITY = RadiansPerSecond.of(20);
    public static final AngularAcceleration MAX_ACCEL = RadiansPerSecondPerSecond.of(10);

    public static final MiscUtils.ControlConfigBuilder CONTROL_CONFIG =
        new MiscUtils.ControlConfigBuilder()
            .kG(0.985)
            .kP(4.2, 8)
            .kI(0)
            .kD(0, 0.21)
            .kS(0.17)
            .kV((12.0 - 0.23) / MAX_VELOCITY.in(RadiansPerSecond), 1.02);
    // .kA(
    // (12.0 - 0.23) / MAX_ACCEL.in(RadiansPerSecondPerSecond),
    // 12.0 / MAX_ACCEL.in(RadiansPerSecondPerSecond));
  }

  public enum IntakeArmStates {
    STOW(IntakeArmSpecs.MAX_ANGLE.minus(Degrees.of(4))),
    DEPLOYED(IntakeArmSpecs.MIN_ANGLE.plus(Degrees.of(-1))),
    BUMP(IntakeArmSpecs.MIN_ANGLE.plus(Degrees.of(30))),
    STOPPED(IntakeArmSpecs.MIN_ANGLE);

    public final Angle angle;

    private IntakeArmStates(Angle s_angle) {
      this.angle = s_angle;
    }
  }
}
