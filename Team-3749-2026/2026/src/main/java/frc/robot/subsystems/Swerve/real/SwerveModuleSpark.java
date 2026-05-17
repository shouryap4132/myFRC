package frc.robot.subsystems.Swerve.real;

import static edu.wpi.first.units.Units.*;

import com.ctre.phoenix6.hardware.CANcoder;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.units.measure.*;
import frc.robot.config.RobotConfig;
import frc.robot.config.RobotConfig.CAN;
import frc.robot.config.SwerveConfig.Drivetrain;
import frc.robot.config.SwerveConfig.Motor;
import frc.robot.subsystems.Swerve.SwerveModuleDataAutoLogged;
import frc.robot.subsystems.Swerve.SwerveModuleIO;
import frc.robot.utils.MiscUtils;
import frc.robot.utils.OptixSpark;

public class SwerveModuleSpark implements SwerveModuleIO {
  private final SwerveModuleDataAutoLogged data;

  private final OptixSpark drive;
  private final OptixSpark turn;

  private final CANcoder absoluteEncoder;
  private final Angle absoluteEncoderOffset;

  public SwerveModuleSpark(int index, SwerveModuleDataAutoLogged moduleData) {
    data = moduleData;

    data.index = index;

    drive = OptixSpark.ofSparkMax(CAN.DRIVE_MOTOR_IDS[index]);
    turn = OptixSpark.ofSparkMax(CAN.TURN_MOTOR_IDS[index]);

    double drivePositionConversionFactor = (Math.PI * Drivetrain.WHEEL_DIAMETER.in(Meters)) / Motor.DRIVE_GEARING;
    double driveVelocityConversionFactor = drivePositionConversionFactor / 60.0;

    double turnPositionConversionFactor = (2.0 * Math.PI) / Motor.TURN_GEARING;
    double turnVelocityConversionFactor = turnPositionConversionFactor / 60.0;

    drive
        .setPositionConversionFactor(drivePositionConversionFactor)
        .setVelocityConversionFactor(driveVelocityConversionFactor)
        .setSmartCurrentLimit(
            RobotConfig.CurrentLimits.DRIVE_STALL_CURRENT,
            RobotConfig.CurrentLimits.DRIVE_FREE_CURRENT)
        .setIdleMode(IdleMode.kBrake);
    turn.setPositionConversionFactor(turnPositionConversionFactor)
        .setVelocityConversionFactor(turnVelocityConversionFactor)
        .setSmartCurrentLimit(
            RobotConfig.CurrentLimits.TURN_STALL_CURRENT,
            RobotConfig.CurrentLimits.TURN_FREE_CURRENT)
        .setIdleMode(IdleMode.kBrake)
        .setPositionWrapping(-Math.PI, Math.PI);

    boolean turnInverted = Motor.TURN_INVERTED[index];
    boolean driveInverted = Motor.DRIVE_INVERTED[index];

    turn.setInverted(turnInverted);
    drive.setInverted(driveInverted);

    drive.apply();
    turn.apply();

    absoluteEncoder = new CANcoder(CAN.CANCODER_IDS[index]);
    absoluteEncoderOffset = Motor.CANCODER_OFFSET[index];

    Angle absEncoderAngle = absoluteEncoder.getPosition().getValue().minus(absoluteEncoderOffset);
    turn.setPosition(absEncoderAngle.in(Radians));

    absoluteEncoder.optimizeBusUtilization();
    absoluteEncoder
        .getAbsolutePosition()
        .setUpdateFrequency(RobotConfig.Optimizations.NON_ESSENTIAL_CAN_REFRESH_HZ);
  }

  @Override
  public void setDriveVoltage(double volts) {
    double clamped = MiscUtils.voltageClamp(volts);
    data.driveDesiredVolts = clamped;
    drive.setVoltage(clamped);
  }

  @Override
  public void setTurnVoltage(double volts) {
    double clamped = MiscUtils.voltageClamp(volts);
    data.turnDesiredVolts = clamped;
    turn.setVoltage(clamped);
  }

  @Override
  public void setDriveBrakeMode(boolean enable) {
    drive.setIdleMode(enable ? IdleMode.kBrake : IdleMode.kCoast);
  }

  @Override
  public void setTurningBrakeMode(boolean enable) {
    turn.setIdleMode(enable ? IdleMode.kBrake : IdleMode.kCoast);
  }

  @Override
  public void requestDriveVelocity(double setpoint) {
    drive.requestVelocity(setpoint);
  }

  @Override
  public void requestTurnPosition(Angle setpoint) {
    turn.requestPosition(setpoint.in(Radians));
  }

  @Override
  public void syncEncoderPosition(Angle position) {
    turn.setPosition(position.in(Radians));
    data.turnPosition = position;
  }

  @Override
  public void updateData() {
    data.drivePosition = Meters.of(drive.getPosition());
    data.driveVelocity = MetersPerSecond.of(drive.getVelocity());
    data.driveAppliedVolts = drive.getAppliedVolts();
    data.driveCurrentAmps = drive.getCurrent();
    data.driveTempCelcius = drive.getTemperature();

    data.absoluteEncoderPosition = Rotations.of(absoluteEncoder.getPosition().getValueAsDouble())
        .minus(absoluteEncoderOffset);
    data.turnPosition = Radians.of(turn.getPosition());
    data.turnVelocityRadPerSec = RadiansPerSecond.of(turn.getVelocity());
    data.turnAppliedVolts = turn.getAppliedVolts();
    data.turnCurrentAmps = turn.getCurrent();
    data.turnTempCelcius = turn.getTemperature();
  };
}
