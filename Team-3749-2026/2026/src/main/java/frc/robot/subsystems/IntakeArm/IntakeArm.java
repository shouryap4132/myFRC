package frc.robot.subsystems.IntakeArm;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;

import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.math.trajectory.TrapezoidProfile.State;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Robot;
import frc.robot.config.FieldConfig;
import frc.robot.config.IntakeArmConfig.IntakeArmControl;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;
import frc.robot.config.RobotConfig;
import frc.robot.config.RobotConfig.RobotType;
import frc.robot.subsystems.IntakeArm.IntakeArmIO.IntakeArmData;
import frc.robot.subsystems.IntakeArm.real.IntakeArmReal;
import frc.robot.subsystems.IntakeArm.sim.IntakeArmSim;
import frc.robot.utils.LoggedTracer;
import frc.robot.utils.MiscUtils;
import frc.robot.utils.MiscUtils.ControlConfig;
import frc.robot.utils.TunableInput;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.mechanism.LoggedMechanism2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismLigament2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismRoot2d;

/**
 * Single jointed arm to intake fuel from the ground. This subsystem does NOT
 * control the roller for
 * the intake, that is handled by the Roller subsystem.
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class IntakeArm extends SubsystemBase {
  private final IntakeArmIO io;
  private final IntakeArmDataAutoLogged data = new IntakeArmDataAutoLogged();

  private static final ControlConfig config = IntakeArmControl.CONTROL_CONFIG.get();
  private final ProfiledPIDController profile = new ProfiledPIDController(
      config.kP,
      config.kI,
      config.kD,
      new Constraints(
          IntakeArmControl.MAX_VELOCITY.in(RadiansPerSecond),
          IntakeArmControl.MAX_ACCEL.in(RadiansPerSecondPerSecond)));
  private final ArmFeedforward feedforward = new ArmFeedforward(config.kS, config.kG, config.kV, config.kA);

  private IntakeArmStates state = IntakeArmStates.STOW;
  private boolean isAutoStowed = false;
  private IntakeArmStates preBumpIntakeArmState;

  private final LoggedMechanism2d mech = new LoggedMechanism2d(4, 4);
  public LoggedMechanismRoot2d root = mech.getRoot("IntakeRoot", 2.0, 1.5);
  private final LoggedMechanismLigament2d intakeLigament = root
      .append(new LoggedMechanismLigament2d("Intake", 1.5, state.angle.in(Degrees)));

  // Tunables
  public static TunableInput<Double> kG = TunableInput.number("IntakeArm/kG", config.kG);
  public static TunableInput<Double> kP = TunableInput.number("IntakeArm/kP", config.kP);
  public static TunableInput<Double> kI = TunableInput.number("IntakeArm/kI", config.kI);
  public static TunableInput<Double> kD = TunableInput.number("IntakeArm/kD", config.kD);
  public static TunableInput<Double> kS = TunableInput.number("IntakeArm/kS", config.kS);
  public static TunableInput<Double> kV = TunableInput.number("IntakeArm/kV", config.kV);
  public static TunableInput<Double> kA = TunableInput.number("IntakeArm/kA", config.kA); // 1.72
  public static TunableInput<Double> maxVelocity = TunableInput.number(
      "IntakeArm/Max Velocity", IntakeArmControl.MAX_VELOCITY.in(RadiansPerSecond));
  public static TunableInput<Double> maxAcceleration = TunableInput.number(
      "IntakeArm/Max Acceleration", IntakeArmControl.MAX_ACCEL.in(RadiansPerSecondPerSecond));
  public static TunableInput<Boolean> useTunableVoltage = TunableInput.bool("IntakeArm/Use Tunable Voltage", false);
  public static TunableInput<Double> tunableVoltage = TunableInput.number("IntakeArm/Tunable Voltage", 0);

  public IntakeArm() {
    if (MiscUtils.getRobotType() == RobotType.REAL) {
      io = new IntakeArmReal(data);
    } else {
      io = new IntakeArmSim(data);
    }

    profile.setGoal(state.angle.in(Radians));
  }

  // Getters ///////////////////////////////////////////////////////////

  /**
   * Get the current data of the intake
   *
   * @return An IntakeData object, with angle, velocity, accel, appliedVolts,
   *         currentAmps
   */
  public IntakeArmData getData() {
    return data;
  }

  /**
   * Get the current angle of the intake
   *
   * @return The angle of the intake
   */
  public Angle getAngle() {
    return data.angle;
  }

  /**
   * Get the current velocity of the intake
   *
   * @return The velocity of the intake
   */
  public AngularVelocity getVelocity() {
    return data.velocity;
  }

  /**
   * Get the current state of the intake
   *
   * @return An IntakeState obj
   */
  public IntakeArmStates getState() {
    return state;
  }

  // Setters ///////////////////////////////////////////////////////////

  /**
   * Set the desired state of the intake.
   *
   * @param state An IntakeState representing the desired state
   */
  public void setState(IntakeArmStates state) {
    this.state = state;

    profile.reset(getAngle().in(Radians), getVelocity().in(RadiansPerSecond));

    profile.setGoal(new State(state.angle.in(Radians), 0));
  }

  // Misc //////////////////////////////////////////////////////////////

  /**
   * Check if the intake is stopped (not moving)
   *
   * @return Whether or not the intake is stopped
   */
  public boolean isStopped() {
    return MiscUtils.isStopped(
        getVelocity().in(RadiansPerSecond),
        RobotConfig.Accuracy.Intake.ARM_VELOCITY_TOLERANCE.in(RadiansPerSecond));
  }

  /** Check if the intake is in a stable state (at setpoint and not moving) */
  public boolean isStableState() {
    double goalPos = state.angle.in(Radians);
    boolean withinTolerance = MiscUtils.withinMargin(
        RobotConfig.Accuracy.Intake.ARM_ANGLE_TOLERANCE.in(Radians),
        goalPos,
        getAngle().in(Radians));

    return withinTolerance && isStopped();
  }

  /** Calculate and apply voltage to move the intake to the goal angle */
  public void moveToGoal() {
    double voltageOutput = 0;

    double pidOutput = profile.calculate(getAngle().in(Radians));
    State setpoint = profile.getSetpoint();
    double feedforwardOutput = feedforward.calculate(setpoint.position, setpoint.velocity);

    Logger.recordOutput("IntakeArm/PIDVolts", pidOutput);
    Logger.recordOutput("IntakeArm/FFVolts", feedforwardOutput);

    voltageOutput = MiscUtils.voltageClamp(pidOutput + feedforwardOutput);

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

  /** Log intake arm data to AdvantageKit */
  public void logData() {
    Logger.processInputs("IntakeArm", data);

    Logger.recordOutput("IntakeArm/State", state.toString());
    Logger.recordOutput("IntakeArm/Autostowed", isAutoStowed);

    Logger.recordOutput("IntakeArm/PIDGoal", profile.getGoal());
    Logger.recordOutput("IntakeArm/PIDSetpoint", profile.getSetpoint());

    Logger.recordOutput("IntakeArm/TargetAngle", state.angle.in(Radians));
    Logger.recordOutput("IntakeArm/Angle", getAngle().in(Radians));
    Logger.recordOutput("IntakeArm/Velocity", data.velocity);
    Logger.recordOutput("IntakeArm/Acceleration", data.accel);

    Logger.recordOutput("IntakeArm/AppliedVolts", data.appliedVolts);
    Logger.recordOutput("IntakeArm/CurrentAmps", data.currentAmps);

    Logger.recordOutput("IntakeArm/IsStableState", isStableState());

    Logger.recordOutput(
        "IntakeArm/currentCommand",
        this.getCurrentCommand() == null ? "None" : this.getCurrentCommand().getName());
  }

  /** Update the logged mech 2d visualization to the current intake angle */
  public void updateMechanism() {
    intakeLigament.setAngle(getAngle());
    Logger.recordOutput("IntakeArm/Mechanism", mech);
  }

  public void handleAutostow() {
    Translation2d robotTranslation = Robot.swerve.getPose().getTranslation();
    IntakeArmStates currentArmState = state;

    boolean shouldStow = FieldConfig.isInsideAnyZone(robotTranslation, FieldConfig.Bumps.ALL_BUMPS);

    if (getState() == IntakeArmStates.DEPLOYED && shouldStow && !isAutoStowed) {
      preBumpIntakeArmState = currentArmState;
      setState(IntakeArmStates.BUMP);
      isAutoStowed = true;
    } else if (isAutoStowed && !shouldStow) {
      setState(preBumpIntakeArmState);
      isAutoStowed = false;
    }
  }

  /** periodic!! */
  @Override
  public void periodic() {
    // refreshTunables();

    // always get latest data first
    io.updateData();

    // log data and update visualizations
    logData();
    updateMechanism();
    handleAutostow();

    // then do control
    if (useTunableVoltage.get()) {
      Logger.recordOutput("IntakeArm/DesiredVolts", tunableVoltage.get());
      io.setVoltage(MiscUtils.voltageClamp(tunableVoltage.get()));
    } else {
      moveToGoal();
    }

    LoggedTracer.record("IntakeArm");
  }
}
