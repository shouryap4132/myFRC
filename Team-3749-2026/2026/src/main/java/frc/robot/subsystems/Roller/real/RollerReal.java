package frc.robot.subsystems.Roller.real;

import static edu.wpi.first.units.Units.*;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.units.measure.*;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.config.RollerConfig.MotorConfig;
import frc.robot.config.RollerConfig.RollerConfigBase;
import frc.robot.config.RollerConfig.RollerImplementations;
import frc.robot.subsystems.Roller.RollerDataAutoLogged;
import frc.robot.subsystems.Roller.RollerIO;
import frc.robot.utils.MiscUtils;
import frc.robot.utils.OptixSpark;
import java.util.ArrayList;
import java.util.List;
import org.littletonrobotics.junction.Logger;

/**
 * Implementation of RollerIO for multiple SparkMax motors
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class RollerReal implements RollerIO {
  private RollerDataAutoLogged data;
  private RollerImplementations implementation;

  private List<OptixSpark> motors = new ArrayList<>();

  private double prevUpdateS = 0;

  /**
   * Constructor to make a new RollerReal object
   *
   * @param implementation The implementation of the roller to construct
   */
  public RollerReal(RollerImplementations implementation, RollerDataAutoLogged data) {
    RollerConfigBase config = implementation.config;
    this.implementation = implementation;
    this.data = data;

    data.numMotors = config.motors.length;

    double positionConversion = 2 * Math.PI / config.gearRatio;
    double velocityConversion = positionConversion / 60.0;

    for (int i = 0; i < data.numMotors; i++) {

      MotorConfig motorConfig = config.motors[i];

      OptixSpark motor = OptixSpark.ofSparkMax(motorConfig.canId());

      motor.setPositionConversionFactor(positionConversion);
      motor.setVelocityConversionFactor(velocityConversion);

      if (i == 0) {
        motor.setInverted(motorConfig.inverted());
      }

      // Follow the first motor in the list if it exists
      if (i > 0) {
        motor.follow(motors.get(0), motorConfig.inverted());
      }

      motor.apply();
      motors.add(motor);
    }

    this.data.appliedVolts = new double[data.numMotors];
    this.data.currentAmps = new double[data.numMotors];
  }

  /**
   * Update the RollerData of the roller motors
   *
   * @param data RollerData object to update
   */
  @Override
  public void updateData() {
    Angle positionAccum = Radians.of(0);
    AngularVelocity velocityAccum = RadiansPerSecond.of(0.0);

    double currentTimeS = Timer.getTimestamp();
    double deltaTimeS = prevUpdateS == 0 ? 0.02 : currentTimeS - prevUpdateS;
    prevUpdateS = currentTimeS;

    for (int i = 0; i < data.numMotors; i++) {
      // Add up the values that need to be averaged across all motors
      positionAccum = positionAccum.plus(Radians.of(motors.get(i).getPosition()));
      velocityAccum = velocityAccum.plus(RadiansPerSecond.of(motors.get(i).getVelocity()));

      data.currentAmps[i] = motors.get(i).getCurrent();
      data.appliedVolts[i] = motors.get(i).getAppliedVolts();
    }

    AngularVelocity prevVelocity = data.velocity.copy();

    // Average the position and velocity across all motors
    data.position = positionAccum.div(data.numMotors);
    data.velocity = velocityAccum.div(data.numMotors);
    data.accel = data.velocity.minus(prevVelocity).div(Seconds.of(deltaTimeS));
  }

  /**
   * Set voltage to all of the motors in the roller group
   *
   * @param volts The amount of volts to send
   */
  @Override
  public void setVoltage(double volts) {
    double clampedVolts = MiscUtils.voltageClamp(volts);

    Logger.recordOutput("Roller/" + implementation.toString() + "/DesiredVolts", clampedVolts);

    motors.get(0).setVoltage(clampedVolts);
  }

  /**
   * Set what the motors do in idle
   *
   * @param idleMode kCoast or kBrake
   */
  @Override
  public void setMotorIdleMode(IdleMode idleMode) {
    for (OptixSpark motor : motors) {
      motor.setIdleMode(idleMode);
      motor.apply();
    }
  }
}
