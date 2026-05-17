package frc.robot.subsystems.Swerve;

import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.Radians;

import org.littletonrobotics.junction.Logger;

import choreo.trajectory.SwerveSample;
import edu.wpi.first.math.Matrix;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.math.numbers.N1;
import edu.wpi.first.math.numbers.N3;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.config.RobotConfig;
import frc.robot.config.RobotConfig.RobotType;
import frc.robot.config.SwerveConfig;
import frc.robot.config.SwerveConfig.Control;
import frc.robot.config.SwerveConfig.Drivetrain;
import frc.robot.config.SwerveConfig.PoseEstimator;
import frc.robot.subsystems.Swerve.gyro.GyroDataAutoLogged;
import frc.robot.subsystems.Swerve.gyro.GyroIO;
import frc.robot.subsystems.Swerve.gyro.GyroSim;
import frc.robot.subsystems.Swerve.gyro.PigeonGyro;
import frc.robot.utils.LoggedTracer;
import frc.robot.utils.MiscUtils;

/**
 * Subsystem class for swerve drive, used to manage four swerve modules and set
 * their states. Also
 * includes a pose estimator, gyro, and logging information.
 *
 * <p>
 * Rotation standard: everything is relative to blue alliance. 0 is from blue
 * alliance wall,
 * counter-clockwise positive.
 */
public class Swerve extends SubsystemBase {

  private final SwerveModuleState[] moduleDesiredStates = new SwerveModuleState[4];
  private final SwerveModuleState[] moduleRealStates = new SwerveModuleState[4];
  private final SwerveModuleState[] absoluteEncoderStates = new SwerveModuleState[4];

  private final SwerveModule[] modules = new SwerveModule[4];
  private final SwerveModulePosition[] modulePositionsBuffer = new SwerveModulePosition[4];

  private final GyroIO gyro;
  private final GyroDataAutoLogged gyroData = new GyroDataAutoLogged();

  private ChassisSpeeds desiredChassisSpeeds = new ChassisSpeeds();

  private boolean isHeadingLocked = false;
  private Rotation2d lockedHeading = null;

  private final SwerveDrivePoseEstimator swerveDrivePoseEstimator;

  private final ProfiledPIDController autoXController = new ProfiledPIDController(
      SwerveConfig.Control.TRANSLATE_PID[0],
      SwerveConfig.Control.TRANSLATE_PID[1],
      SwerveConfig.Control.TRANSLATE_PID[2],
      Control.TRANSLATE_CONSTRAINTS);
  private final ProfiledPIDController autoYController = new ProfiledPIDController(
      SwerveConfig.Control.TRANSLATE_PID[0],
      SwerveConfig.Control.TRANSLATE_PID[1],
      SwerveConfig.Control.TRANSLATE_PID[2],
      Control.TRANSLATE_CONSTRAINTS);
  private final ProfiledPIDController autoTurnController = new ProfiledPIDController(
      SwerveConfig.Control.ROTATE_PID[0],
      SwerveConfig.Control.ROTATE_PID[1],
      SwerveConfig.Control.ROTATE_PID[2],
      Control.ROTATE_CONSTRAINTS);

  // Track the last requested drive goal so we can reset controllers when the
  // goal changes. Without this, the profiled controllers may continue from
  // their previous internal setpoints and cause the robot to move toward the
  // previous goal before correcting to the new goal.
  private Pose2d lastDriveGoal = null;

  public Swerve() {
    RobotType robotType = MiscUtils.getRobotType();
    Logger.recordOutput("Swerve/RobotType", robotType.name());

    SwerveModuleType moduleType;

    switch (robotType) {
      case SIM:
        moduleType = SwerveModuleType.SIM;
        gyro = new GyroSim(gyroData);
        break;
      case REAL:
      default:
        moduleType = SwerveModuleType.SPARK;
        gyro = new PigeonGyro(gyroData);
        break;
    }

    for (int i = 0; i < modules.length; i++) {
      modules[i] = new SwerveModule(i, moduleType);
    }

    // Initialize pose estimator
    swerveDrivePoseEstimator = new SwerveDrivePoseEstimator(
        Drivetrain.DRIVE_KINEMATICS,
        new Rotation2d(),
        getModulePositions(),
        PoseEstimator.INITIAL_POSE,
        PoseEstimator.STATE_STD_DEVS,
        PoseEstimator.VISION_STD_DEVS);

    // Configure auto PID controllers
    autoXController.reset(PoseEstimator.INITIAL_POSE.getX());
    autoYController.reset(PoseEstimator.INITIAL_POSE.getY());
    autoTurnController.enableContinuousInput(-Math.PI, Math.PI);
    autoTurnController.reset(PoseEstimator.INITIAL_POSE.getRotation().getRadians());

    autoXController.setIntegratorRange(-Control.TRANSLATE_I_RANGE, Control.TRANSLATE_I_RANGE);
    autoYController.setIntegratorRange(-Control.TRANSLATE_I_RANGE, Control.TRANSLATE_I_RANGE);
    autoTurnController.setIntegratorRange(-Control.ROTATE_I_RANGE, Control.ROTATE_I_RANGE);

  }

  public SwerveDrivePoseEstimator getSwerveDrivePoseEstimator() {
    return swerveDrivePoseEstimator;
  }

  private SwerveModulePosition[] getModulePositions() {
    for (int i = 0; i < modules.length; i++) {
      modulePositionsBuffer[i] = modules[i].getPosition();
    }
    return modulePositionsBuffer;
  }

  /**
   * @return robot-relative chassis speeds
   */
  public ChassisSpeeds getChassisSpeeds() {
    SwerveModuleState[] states = new SwerveModuleState[4];
    for (int i = 0; i < 4; i++) {
      states[i] = modules[i].getState();
    }

    return Drivetrain.DRIVE_KINEMATICS.toChassisSpeeds(states);
  }

  /**
   * @return Current rotation
   */
  public Rotation2d getRotation() {
    return Rotation2d.fromRadians(gyroData.yaw.in(Radians));
  }

  /**
   * @return Current pose on the field
   */
  public Pose2d getPose() {
    return swerveDrivePoseEstimator.getEstimatedPosition();
  }

  /**
   * 
   * @return If rotation matches locked target rotation
   */
  public boolean getIsAimed() {
    if (isHeadingLocked) {
      return MiscUtils.withinMargin(
          RobotConfig.Accuracy.Swerve.ROTATION_TOLERANCE.in(Radians),
          lockedHeading.getRadians(),
          gyroData.yaw.in(Radians));
    } else
      return false;
  }

  public SwerveDrivePoseEstimator getPoseEstimator() {
    return swerveDrivePoseEstimator;
  }

  public boolean getIsStopped() {
    var chassisSpeeds = getChassisSpeeds();

    return MiscUtils.isStopped(chassisSpeeds.vxMetersPerSecond)
        && MiscUtils.isStopped(chassisSpeeds.vyMetersPerSecond)
        && MiscUtils.isStopped(chassisSpeeds.omegaRadiansPerSecond);
  }

  /**
   * Sets individual module states with desaturation.
   *
   * @param desiredStates Array of desired module states
   */
  public void setModuleStates(SwerveModuleState[] desiredStates) {
    SwerveDriveKinematics.desaturateWheelSpeeds(
        desiredStates, Control.MAX_VELOCITY.in(MetersPerSecond));
    for (int i = 0; i < modules.length; i++) {
      modules[i].setDesiredState(desiredStates[i]);
    }
  }

  /**
   * Sets brake mode for all modules.
   *
   * @param enable True to enable brake mode, false for coast
   */
  public void setBrakeMode(boolean enable) {
    for (SwerveModule module : modules) {
      module.setBrakeMode(enable);
    }
  }

  public void setOdometry(Pose2d pose) {
    // reset(pose.getRotation().getMeasure());
    Rotation2d gyroHeading = Rotation2d.fromRadians(gyroData.yaw.in(Radians));
    swerveDrivePoseEstimator.resetPosition(gyroHeading, getModulePositions(), pose);

    resetAutoControllers(pose);
  }

  public void driveFieldRelative(ChassisSpeeds chassisSpeeds) {
    if (isHeadingLocked && lockedHeading != null) {
      autoTurnController.setGoal(lockedHeading.getRadians());
      double omega = autoTurnController.calculate(getRotation().getRadians());
      chassisSpeeds = new ChassisSpeeds(
          chassisSpeeds.vxMetersPerSecond, chassisSpeeds.vyMetersPerSecond, omega);
    }
    desiredChassisSpeeds = chassisSpeeds;
  }

  public void lockHeading(Rotation2d heading) {
    this.lockedHeading = heading;
    this.isHeadingLocked = true;
    autoTurnController.setGoal(heading.getRadians());
  }

  public void unlockHeading() {
    this.isHeadingLocked = false;
    this.lockedHeading = null;
  }

  public void driveToSample(SwerveSample sample) {
    Pose2d pose = getPose();

    // Build a Pose2d for the requested goal so we can compare it to the last
    // requested goal. If the goal changed, reset the auto controllers so their
    // internal motion-profile setpoints start from the current pose (not from
    // the previous internal setpoint).
    Pose2d goalPose = new Pose2d(sample.x, sample.y, new Rotation2d(sample.heading));

    boolean goalChanged = false;
    if (lastDriveGoal == null) {
      goalChanged = true;
    } else {
      double posDelta = goalPose.getTranslation().getDistance(lastDriveGoal.getTranslation());
      double angDelta = Math.abs(Math.atan2(
          Math.sin(goalPose.getRotation().getRadians() - lastDriveGoal.getRotation().getRadians()),
          Math.cos(goalPose.getRotation().getRadians() - lastDriveGoal.getRotation().getRadians())));
      // thresholds: 2 cm and ~0.02 rad (~1.1 deg). Adjust if you want
      // stricter/looser.
      if (posDelta > 0.02 || angDelta > 0.02) {
        goalChanged = true;
      }
    }

    if (goalChanged) {
      // Reset controllers to current odometry so profiles start from the robot's
      // current pose instead of a stale internal setpoint.
      resetAutoControllers(pose);
    }

    lastDriveGoal = goalPose;

    // now set goals and calculate outputs as before
    autoXController.setGoal(sample.x);
    autoYController.setGoal(sample.y);

    double vx = sample.vx + autoXController.calculate(pose.getX());
    double vy = sample.vy + autoYController.calculate(pose.getY());

    double targetAngle = sample.heading;

    autoTurnController.setGoal(targetAngle);

    double omega = sample.omega + autoTurnController.calculate(pose.getRotation().getRadians());

    ChassisSpeeds speeds = ChassisSpeeds.fromFieldRelativeSpeeds(vx, vy, omega, pose.getRotation());

    Logger.recordOutput("Auto/DesiredSample", sample);
    Logger.recordOutput("Auto/DesiredPose", sample.getPose());
    Logger.recordOutput("Auto/DesiredChassisSpeed", sample.getChassisSpeeds());

    driveFieldRelative(speeds);
  }

  public void driveToSample(SwerveSample sample, boolean isFlipped) {

    double y = isFlipped ? MiscUtils.fieldFlipY(sample.y) : sample.y;
    double vy = isFlipped ? -sample.vy : sample.vy;
    double ay = isFlipped ? -sample.ay : sample.ay;

    Rotation2d heading = isFlipped ? new Rotation2d(sample.heading) : new Rotation2d(-sample.heading);
    Rotation2d omega = isFlipped ? new Rotation2d(sample.omega) : new Rotation2d(-sample.omega);

    SwerveSample newSample = new SwerveSample(
        sample.t,
        sample.x,
        y,
        heading.getRadians(),
        sample.vx,
        vy,
        omega.getRadians(),
        sample.ax,
        ay,
        sample.alpha,
        new double[4],
        new double[4]);

    driveToSample(newSample);
  }

  public void driveToPose(Pose2d pose) {
    SwerveSample sample = new SwerveSample(
        0,
        pose.getX(),
        pose.getY(),
        pose.getRotation().getRadians(),
        0,
        0,
        0,
        0,
        0,
        0,
        new double[4],
        new double[4]);

    driveToSample(sample);
  }

  public void lockModules() {
    Rotation2d[] lockAngles = {
        Rotation2d.fromDegrees(45),
        Rotation2d.fromDegrees(135),
        Rotation2d.fromDegrees(135),
        Rotation2d.fromDegrees(225)
    };
    for (int i = 0; i < modules.length; i++) {
      modules[i].setDesiredState(new SwerveModuleState(0, lockAngles[i]));
    }
  }

  public void stopModules() {
    for (SwerveModule module : modules) {
      module.stop();
    }
    // Clear last drive goal so controllers won't try to continue a previous
    // profile.
    lastDriveGoal = null;
  }

  public void updateOdometry() {
    for (SwerveModule module : modules) {
      module.updateInputs();
    }
    gyro.updateData();

    // swerveDrivePoseEstimator.updateWithTime(
    // Timer.getTimestamp(),
    // Rotation2d.fromRadians(gyroData.orientation.getZ()),
    // getModulePositions());

    swerveDrivePoseEstimator.update(getRotation(), getModulePositions());
  }

  public void addVisionMeasurement(Pose2d pose, double timestamp) {
    if (RobotConfig.Optimizations.USE_VISION) {
      swerveDrivePoseEstimator.addVisionMeasurement(pose, timestamp);
    }
  }

  public void addVisionMeasurement(Pose2d pose, double timestamp, Matrix<N3, N1> stdDevs) {
    if (RobotConfig.Optimizations.USE_VISION) {
      swerveDrivePoseEstimator.addVisionMeasurement(pose, timestamp, stdDevs);
    }
  }

  public void syncEncoderPositions() {
    for (SwerveModule module : modules) {
      module.syncEncoderPosition();
    }
  }

  public void reset() {
    Rotation2d targetRotation = MiscUtils.isBlueAlliance() ? Rotation2d.fromDegrees(0) : Rotation2d.fromDegrees(180);
    gyro.reset(targetRotation.getMeasure());

    swerveDrivePoseEstimator.resetPosition(
        targetRotation,
        getModulePositions(),
        new Pose2d(swerveDrivePoseEstimator.getEstimatedPosition().getTranslation(), targetRotation));

    syncEncoderPositions();
    resetAutoControllers(swerveDrivePoseEstimator.getEstimatedPosition());

    System.out.println("Reset Gyro");
  }

  public void reset(Angle gyroAngle) {
    gyro.reset(gyroAngle);

    Rotation2d targetRotation = Rotation2d.fromRadians(gyroAngle.in(Radians));

    swerveDrivePoseEstimator.resetPosition(
        targetRotation,
        getModulePositions(),
        new Pose2d(swerveDrivePoseEstimator.getEstimatedPosition().getTranslation(), targetRotation));

    syncEncoderPositions();
    resetAutoControllers(swerveDrivePoseEstimator.getEstimatedPosition());

    System.out.println("Reset Gyro");
  }

  private void resetAutoControllers(Pose2d pose) {
    autoXController.reset(pose.getX());
    autoYController.reset(pose.getY());
    autoTurnController.reset(pose.getRotation().getRadians());
  }

  /** Logs all swerve output telemetry data (non-input data). */
  private void logData() {
    Logger.processInputs("Swerve/GyroData", gyroData);

    for (int i = 0; i < modules.length; i++) {
      moduleDesiredStates[i] = modules[i].getDesiredState();
      moduleRealStates[i] = modules[i].getState();

      absoluteEncoderStates[i] = new SwerveModuleState(
          0, new Rotation2d(modules[i].getModuleData().absoluteEncoderPosition));
    }

    Logger.recordOutput("Swerve/RealStates", moduleRealStates);
    Logger.recordOutput("Swerve/DesiredStates", moduleDesiredStates);
    Logger.recordOutput("Swerve/AbsoluteEncoderStates", absoluteEncoderStates);

    Logger.recordOutput("Swerve/Pose", getPose());
    Logger.recordOutput("Swerve/ActualPosition/x", getPose().getX());
    Logger.recordOutput("Swerve/ActualPosition/y", getPose().getY());

    Logger.recordOutput("Swerve/RealChassisSpeeds", getChassisSpeeds());
    Logger.recordOutput("Swerve/DesiredChassisSpeeds", desiredChassisSpeeds);

    String currentCommand = this.getCurrentCommand() == null ? "None" : this.getCurrentCommand().getName();
    Logger.recordOutput("Swerve/CurrentCommand", currentCommand);
  }

  @Override
  public void periodic() {
    for (SwerveModule module : modules) {
      module.periodic();
    }

    updateOdometry();
    logData();

    SwerveModuleState[] desiredStates = Drivetrain.DRIVE_KINEMATICS.toSwerveModuleStates(desiredChassisSpeeds);
    setModuleStates(desiredStates);

    LoggedTracer.record("Swerve");
  }
}
