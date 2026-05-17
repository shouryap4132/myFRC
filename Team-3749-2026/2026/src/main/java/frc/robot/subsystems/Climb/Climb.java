package frc.robot.subsystems.Climb;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.math.trajectory.TrapezoidProfile.State;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.LinearVelocity;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.config.ClimbConfig.*;
import frc.robot.config.RobotConfig;
import frc.robot.config.RobotConfig.RobotType;
import frc.robot.subsystems.Climb.ClimbIO.ClimbData;
import frc.robot.subsystems.Climb.real.ClimbReal;
import frc.robot.subsystems.Climb.sim.ClimbSimulation;
import frc.robot.utils.LoggedTracer;
import frc.robot.utils.MiscUtils;
import frc.robot.utils.TunableInput;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.mechanism.LoggedMechanism2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismLigament2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismRoot2d;

/**
 * Subsystem for controlling the Robot Climb mechanism. Uses AdvantageKit for
 * logging and
 * simulation-ready IO abstraction.
 */
public class Climb extends SubsystemBase {

  private final ClimbIO io;
  private final ClimbDataAutoLogged data = new ClimbDataAutoLogged();

  // Feedforward Auto Tuner
  // private final FeedForwardAutoTuner ffTuner = new FeedForwardAutoTuner(this);
  private boolean tuningFF = false;

  // Control Constants from Config
  private static final MiscUtils.ControlConfig config = ClimbControl.CONTROL_CONFIG.get();

  private final ProfiledPIDController profile = new ProfiledPIDController(
      config.kP,
      config.kI,
      config.kD,
      new Constraints(
          ClimbControl.MAX_VELOCITY.in(MetersPerSecond),
          ClimbControl.MAX_ACCEL.in(MetersPerSecondPerSecond)));

  private final ElevatorFeedforward feedforward = new ElevatorFeedforward(config.kS, config.kG, config.kV, config.kA);

  // Subsystem State
  private ClimbStates state = ClimbStates.STOW;

  // AdvantageKit Mechanism2d Visualization
  private final LoggedMechanism2d mech = new LoggedMechanism2d(3, 3);
  private final LoggedMechanismRoot2d root = mech.getRoot("ClimbRoot", 1, 0);
  private final LoggedMechanismLigament2d ligament = root.append(
      new LoggedMechanismLigament2d("Climb", ClimbSpecs.STARTING_HEIGHT.in(Meters), 90));

  // Tunables
  public static TunableInput<Double> kG = TunableInput.number("Climb/kG", config.kG);
  public static TunableInput<Double> kP = TunableInput.number("Climb/kP", config.kP);
  public static TunableInput<Double> kI = TunableInput.number("Climb/kI", config.kI);
  public static TunableInput<Double> kD = TunableInput.number("Climb/kD", config.kD);
  public static TunableInput<Double> kS = TunableInput.number("Climb/kS", config.kS);
  public static TunableInput<Double> kV = TunableInput.number("Climb/kV", config.kV);
  public static TunableInput<Double> kA = TunableInput.number("Climb/kA", config.kA);
  public static TunableInput<Double> maxVelocity = TunableInput.number("Climb/Max Velocity",
      ClimbControl.MAX_VELOCITY.in(MetersPerSecond));
  public static TunableInput<Double> maxAcceleration = TunableInput.number(
      "Climb/Max Acceleration", ClimbControl.MAX_ACCEL.in(MetersPerSecondPerSecond));
  public static TunableInput<Boolean> useTunableVoltage = TunableInput.bool("Climb/Use Tunable Voltage", false);
  public static TunableInput<Double> tunableVoltage = TunableInput.number("Climb/Tunable Voltage", 0);

  public Climb() {
    if (MiscUtils.getRobotType() == RobotType.REAL) {
      io = new ClimbReal(data);
    } else {
      io = new ClimbSimulation(data);
    }
  }

  // Getters ///////////////////////////////////////////////////////////

  public ClimbData getData() {
    return data;
  }

  /** Gets the current height of the climber. */
  public Distance getHeight() {
    return data.height;
  }

  public LinearVelocity getVelocity() {
    return data.velocity;
  }

  /** Gets the current height in meters (used by FeedForwardAutoTuner). */
  public double getPosition() {
    return data.height.in(Meters);
  }

  /** Gets the current velocity in m/s (used by FeedForwardAutoTuner). */
  public double getVelocityMetersPerSecond() {
    return data.velocity.in(MetersPerSecond);
  }

  public ClimbStates getState() {
    return state;
  }

  // Setters ///////////////////////////////////////////////////////////

  public void setState(ClimbStates newState) {
    state = newState;

    profile.reset(getHeight().in(Meters), getVelocity().in(MetersPerSecond));

    profile.setGoal(new State(state.height.in(Meters), 0));
  }

  /** Sets voltage directly on the IO (used by FeedForwardAutoTuner). */
  public void setVoltage(double volts) {
    io.setVoltage(volts);
  }

  // // Feedforward Auto Tuner ////////////////////////////////////////////

  // public void startFeedforwardTuning() {
  // tuningFF = true;
  // ffTuner.setStartingHeight();
  // ffTuner.start();
  // }

  // public void updateFeedforwardTuning() {
  // ffTuner.update();
  // }

  // public boolean isFeedforwardTuningFinished() {
  // return ffTuner.isFinished();
  // }

  public void stopFeedforwardTuning() {
    tuningFF = false;
    io.setVoltage(0);
  }

  // Misc //////////////////////////////////////////////////////////////

  public boolean isStopped() {
    return MiscUtils.isStopped(
        getVelocity().in(MetersPerSecond),
        RobotConfig.Accuracy.Climb.CLIMB_VELOCITY_TOLERANCE.in(MetersPerSecond));
  }

  public boolean isStableState() {
    double goalPos = profile.getGoal().position;
    boolean withinTolerance = MiscUtils.withinMargin(
        RobotConfig.Accuracy.Climb.CLIMB_HEIGHT_TOLERANCE.in(Meters),
        goalPos,
        getHeight().in(Meters));

    return withinTolerance && isStopped();
  }

  public void moveToGoal() {
    double voltageOutput = 0;

    if (!isStableState()) {
      double pidOutput = profile.calculate(getHeight().in(Meters));
      State setpoint = profile.getSetpoint();
      double feedforwardOutput = feedforward.calculate(setpoint.velocity);

      voltageOutput = pidOutput + feedforwardOutput;
    }

    voltageOutput = MiscUtils.voltageClamp(voltageOutput);

    Logger.recordOutput("Climb/DesiredVolts", voltageOutput);
    io.setVoltage(voltageOutput);
  }

  public void refreshTunables() {
    profile.setP(kP.get());
    profile.setI(kI.get());
    profile.setD(kD.get());

    feedforward.setKa(kA.get());
    feedforward.setKg(kG.get());
    feedforward.setKs(kS.get());
    feedforward.setKv(kV.get());

    profile.setConstraints(new Constraints(maxVelocity.get(), maxAcceleration.get()));
  }

  public void logData() {
    Logger.processInputs("Climb", data);

    Logger.recordOutput("Climb/State", state.toString());

    Logger.recordOutput("Climb/PIDGoal", profile.getGoal());
    Logger.recordOutput("Climb/PIDSetpoint", profile.getSetpoint());

    Logger.recordOutput("Climb/StateTargetHeight", state.height.in(Meters));
    Logger.recordOutput("Climb/Height", getHeight().in(Meters));
    Logger.recordOutput("Climb/Velocity", data.velocity.baseUnitMagnitude());
    Logger.recordOutput("Climb/Acceleration", data.accel.baseUnitMagnitude());

    Logger.recordOutput("Climb/LeftAppliedVolts", data.leftAppliedVolts);
    Logger.recordOutput("Climb/RightAppliedVolts", data.rightAppliedVolts);
    Logger.recordOutput("Climb/LeftCurrentAmps", data.leftCurrentAmps);
    Logger.recordOutput("Climb/RightCurrentAmps", data.rightCurrentAmps);

    Logger.recordOutput(
        "Climb/currentCommand",
        this.getCurrentCommand() == null ? "None" : this.getCurrentCommand().getName());
  }

  /** Updates the 2D visual representation of the climber. */
  public void updateMechanism() {
    ligament.setLength(getHeight().in(Meters));
    Logger.recordOutput("Climb/Mechanism", mech);
  }

  @Override
  public void periodic() {
    refreshTunables();

    // always get latest data first
    io.updateData();

    // log data and update visualizations
    logData();
    updateMechanism();

    // run feedforward tuning or normal control
    if (useTunableVoltage.get()) {
      io.setVoltage(MiscUtils.voltageClamp(tunableVoltage.get()));
    } else if (false) {
      // ffTuner.update();
    } else {
      moveToGoal();
    }
    LoggedTracer.record("Climb");
  }
}
