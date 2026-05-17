package frc.robot.subsystems.Roller.sim;

import static edu.wpi.first.units.Units.*;
import edu.wpi.first.units.measure.*;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.math.numbers.N1;
import edu.wpi.first.math.system.LinearSystem;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.FlywheelSim;
import frc.robot.config.RobotConfig;
import frc.robot.config.RollerConfig.RollerConfigBase;
import frc.robot.config.RollerConfig.RollerImplementations;
import frc.robot.subsystems.Roller.RollerDataAutoLogged;
import frc.robot.subsystems.Roller.RollerIO;
import frc.robot.utils.MiscUtils;
import org.littletonrobotics.junction.Logger;

/**
 * Implementation of RollerIO for a simulated roller. This program only
 * simulates one roller
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class RollerSim implements RollerIO {
  private RollerDataAutoLogged data;
  private RollerImplementations implementation;

  private FlywheelSim rollerMotor;

  /**
   * Constructor to make a new RollerSim object
   *
   * @param implementation The implementation of the roller to construct
   */
  public RollerSim(RollerImplementations implementation, RollerDataAutoLogged data) {
    this.implementation = implementation;
    RollerConfigBase config = implementation.config;
    this.data = data;

    DCMotor motor = DCMotor.getNEO(1);
    LinearSystem<N1, N1, N1> flyWheelSystem = LinearSystemId.createFlywheelSystem(motor, config.momentOfInertia,
        config.gearRatio);
    rollerMotor = new FlywheelSim(flyWheelSystem, motor, config.measurementNoise);

    data.numMotors = config.motors.length;
    this.data.appliedVolts = new double[data.numMotors];
    this.data.currentAmps = new double[data.numMotors];
  }

  /**
   * Update the RollerData of the rollers. Since only one roller is simmed, all
   * motors' data are the
   * same
   *
   * @param data The RollerData object to update
   */
  @Override
  public void updateData() {
    double deltaTimeS = RobotConfig.General.SUBSYSTEM_LOOP_TIME_S;
    rollerMotor.update(deltaTimeS);

    // Average the position and velocity across all motors
    data.velocity = rollerMotor.getAngularVelocity();
    data.position = data.position.plus(data.velocity.times(Seconds.of(deltaTimeS)));
    data.accel = rollerMotor.getAngularAcceleration();
  }

  /**
   * Send voltage to the motors
   *
   * @param rollerVolts The amount of volts to send
   */
  @Override
  public void setVoltage(double rollerVolts) {
    double clampedVolts = MiscUtils.voltageClamp(rollerVolts);

    Logger.recordOutput("Roller/" + implementation.toString() + "/DesiredVolts", clampedVolts);

    rollerMotor.setInputVoltage(clampedVolts);
  }

  /**
   * Set what the motor does in idle. In sim, this has no effect
   *
   * @param idleMode kCoast or kBrake
   */
  @Override
  public void setMotorIdleMode(IdleMode idleMode) {
    // No need to implement for sim
    System.out.printf(
        "[RollerSim (%s)] setMotorIdleMode() called in sim with no effect",
        implementation.toString());
  }
}
