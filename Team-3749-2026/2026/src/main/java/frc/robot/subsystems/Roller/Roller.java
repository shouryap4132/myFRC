package frc.robot.subsystems.Roller;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;

import java.util.Arrays;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.controller.SimpleMotorFeedforward;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.config.RobotConfig.RobotType;
import frc.robot.config.RollerConfig.RollerImplementations;
import frc.robot.config.RollerConfig.RollerStates;
import frc.robot.subsystems.Roller.RollerDataAutoLogged;
import frc.robot.subsystems.Roller.RollerIO.RollerData;
import frc.robot.subsystems.Roller.real.RollerReal;
import frc.robot.subsystems.Roller.sim.RollerSim;
import frc.robot.utils.LoggedTracer;
import frc.robot.utils.MiscUtils;
import frc.robot.utils.MiscUtils.ControlConfig;
import frc.robot.utils.TunableInput;

/**
 * Roller subsystem to control rollers for intaking and moving fuel.
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class Roller extends SubsystemBase {

  private final RollerIO io;
  private final RollerDataAutoLogged data = new RollerDataAutoLogged();

  private final RollerImplementations implementation;
  private final SimpleMotorFeedforward feedforward;
  private final PIDController pidController;

  private RollerStates state = RollerStates.STOP;
  private double timeJammed = 0;
  private boolean jammed = false;

  private AngularVelocity targetVelocity = RadiansPerSecond.of(0);

  private final TunableInput<Double> kP;
  private final TunableInput<Double> kI;
  private final TunableInput<Double> kD;
  private final TunableInput<Double> kS;
  private final TunableInput<Double> kV;
  private final TunableInput<Double> kA;
  private final TunableInput<Boolean> useTunableVoltage;
  private final TunableInput<Double> tunableVoltage;
  private final TunableInput<Boolean> useTunableVelocity;
  private final TunableInput<Double> tunableVelocity;

  public Roller(RollerImplementations implementation) {
    this.implementation = implementation;

    if (MiscUtils.getRobotType() == RobotType.REAL) {
      io = new RollerReal(implementation, data);
    } else {
      io = new RollerSim(implementation, data);
    }

    io.setMotorIdleMode(implementation.config.idleMode);

    ControlConfig controlConfig = implementation.config.CONTROL_CONFIG.get();

    String prefix = "Roller/" + implementation.toString() + "/";
    kP = TunableInput.number(prefix + "kP", controlConfig.kP);
    kI = TunableInput.number(prefix + "kI", controlConfig.kI);
    kD = TunableInput.number(prefix + "kD", controlConfig.kD);
    kS = TunableInput.number(prefix + "kS", controlConfig.kS);
    kV = TunableInput.number(prefix + "kV", controlConfig.kV);
    kA = TunableInput.number(prefix + "kA", controlConfig.kA);
    useTunableVoltage = TunableInput.bool(prefix + "Use Tunable Voltage", false);
    tunableVoltage = TunableInput.number(prefix + "Tunable Voltage", 0);
    useTunableVelocity = TunableInput.bool(prefix + "Use Tunable Velocity", false);
    tunableVelocity = TunableInput.number(prefix + "Tunable Velocity", 0);

    this.feedforward = new SimpleMotorFeedforward(kS.get(), kV.get(), kA.get());

    this.pidController = new PIDController(kP.get(), kI.get(), kD.get());
  }

  // Getters ///////////////////////////////////////////////////////////

  /**
   * Gets the current state of the roller
   *
   * @return Current roller state
   */
  public RollerStates getState() {
    return state;
  }

  /**
   * Get the current data of the roller
   *
   * @return A RollerData object
   */
  public RollerData getData() {
    return data;
  }

  public boolean getJammed() {
    return this.implementation.config.doUnjamDetection && this.jammed;
  }

  /**
   * Gets the current velocity of the roller
   *
   * @return Current roller velocity
   */
  public AngularVelocity getVelocity() {
    return data.velocity;
  }

  // Setters ///////////////////////////////////////////////////////////

  /**
   * Sets the current state of the roller
   *
   * @param rollerState Target RollerStates object
   */
  public void setState(RollerStates rollerState) {
    if (rollerState == null) {
      Logger.recordOutput(
          "Errors/Roller/" + implementation.toString(), "Attempted to set roller state to null");
      return;
    }

    this.state = rollerState;
  }

  public void setTargetVelocity(AngularVelocity velocity) {
    if (velocity == null) {
      Logger.recordOutput(
          "Errors/Roller/" + implementation.toString(), "Attempted to set target velocity to null");
      return;
    }

    this.targetVelocity = velocity;
    this.state = RollerStates.VELOCITY_TARGET;
  }

  public AngularVelocity getTargetVelocity() {
    if (useTunableVelocity.get()) {
      return RadiansPerSecond.of(tunableVelocity.get());
    }

    if (state == RollerStates.VELOCITY_TARGET) {
      return targetVelocity;
    }

    return state.rollerVelocity;
  }

  // Misc //////////////////////////////////////////////////////////////

  public void handleUnjam(Runnable onJam){

    double[] currentDrawn = data.currentAmps;
    double maxCurrentAmps = 0;
    for (int i=0; i<currentDrawn.length; i++){
      if (currentDrawn[i] > maxCurrentAmps){
        maxCurrentAmps = currentDrawn[i];
      }
    }

    if ((maxCurrentAmps >= this.implementation.config.normalCurrent.in(Amps) * 1.5) &&
      (getState().rollerVelocity.in(RadiansPerSecond) != 0) && 
      (getVelocity().in(RadiansPerSecond) < 0.25 * getState().rollerVelocity.in(RadiansPerSecond)) ){
      timeJammed += 0.02; // loop time may not always be exactly 0.02s but it's accurate enough for jam detection
      Logger.recordOutput("Roller/" + implementation.toString() + "/JamTime", timeJammed);
      Logger.recordOutput("Roller/" + implementation.toString() + "/IsJammed", true);
    } else {
      Logger.recordOutput("Roller/" + implementation.toString() + "/JamTime", timeJammed);
      Logger.recordOutput("Roller/" + implementation.toString() + "/IsJammed", false);
    }

    if (timeJammed > 0.2){
      onJam.run();
      jammed = true;
    } else {
      jammed = false;
    }
  }

  public boolean isStopped() {
    return MiscUtils.isStopped(
        getVelocity().in(RadiansPerSecond),
        implementation.config.velocityTolerance.in(RadiansPerSecond));
  }

  public boolean isStableState() {
    boolean withinTolerance = MiscUtils.withinMargin(
        implementation.config.velocityTolerance.in(RadiansPerSecond),
        getTargetVelocity().in(RadiansPerSecond),
        getVelocity().in(RadiansPerSecond));

    return withinTolerance;
  }

  public void refreshTunables() {
    pidController.setPID(kP.get(), kI.get(), kD.get());
    feedforward.setKs(kS.get());
    feedforward.setKv(kV.get());
    feedforward.setKa(kA.get());
  }

  public void runState() {
    AngularVelocity desiredVelocity = getTargetVelocity();
    double targetRadPerSec = desiredVelocity.in(RadiansPerSecond);
    double currentRadPerSec = getVelocity().in(RadiansPerSecond);

    double voltageOutput = 0;

    if (this.state != RollerStates.IDLE) {
      double pidOutput = pidController.calculate(currentRadPerSec, targetRadPerSec);
      double ffOutput = feedforward.calculate(targetRadPerSec);

      voltageOutput = MiscUtils.voltageClamp(pidOutput + ffOutput);
    }

    io.setVoltage(voltageOutput);
  }

  /** Log the data from each of the motors */
  public void logData() {
    String basePrefix = "Roller/" + implementation.toString();

    Logger.processInputs(basePrefix, data);

    Logger.recordOutput(basePrefix + "/State", state.toString());

    Logger.recordOutput(basePrefix + "/TargetVelocity", getTargetVelocity());
    Logger.recordOutput(basePrefix + "/Velocity", getVelocity());
    Logger.recordOutput(basePrefix + "/Acceleration", data.accel);

    Logger.recordOutput(basePrefix + "/AppliedVolts", data.appliedVolts);
    Logger.recordOutput(basePrefix + "/CurrentAmps", data.currentAmps);

    Logger.recordOutput(basePrefix + "/IsStableState", isStableState());

    Logger.recordOutput(
        basePrefix + "/currentCommand",
        this.getCurrentCommand() == null ? "None" : this.getCurrentCommand().getName());
  }

  /** Periodic function to update data, sim, log, and run the rollers */
  @Override
  public void periodic() {
    refreshTunables();

    io.updateData();

    logData();

    if (this.implementation.config.doUnjamDetection) {
      handleUnjam(this.implementation.config.onJammed);
    }

    if (useTunableVoltage.get()) {
      io.setVoltage(MiscUtils.voltageClamp(tunableVoltage.get()));
    } else {
      runState();
    }

    LoggedTracer.record("Roller/" + implementation.toString());
  }
}
