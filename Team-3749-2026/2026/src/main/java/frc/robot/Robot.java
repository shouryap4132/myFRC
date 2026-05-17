package frc.robot;

import edu.wpi.first.hal.AllianceStationID;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.PowerDistribution;
import edu.wpi.first.wpilibj.PowerDistribution.ModuleType;
import edu.wpi.first.wpilibj.simulation.DriverStationSim;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.commands.auto.AutoUtils;
import frc.robot.commands.auto.Autos;
import frc.robot.config.*;
import frc.robot.config.RobotConfig.RobotType;
import frc.robot.config.RollerConfig.RollerImplementations;
import frc.robot.subsystems.Climb.Climb;
import frc.robot.subsystems.IntakeArm.IntakeArm;
import frc.robot.subsystems.LED.LED;
import frc.robot.subsystems.LED.LEDBindings;
import frc.robot.subsystems.Roller.Roller;
import frc.robot.subsystems.Swerve.Swerve;
import frc.robot.subsystems.Vision.Vision;
import frc.robot.utils.MiscUtils;
import org.littletonrobotics.junction.LogFileUtil;
import org.littletonrobotics.junction.LoggedPowerDistribution;
import org.littletonrobotics.junction.LoggedRobot;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.networktables.NT4Publisher;
import org.littletonrobotics.junction.wpilog.WPILOGReader;
import org.littletonrobotics.junction.wpilog.WPILOGWriter;
import org.littletonrobotics.urcl.URCL;

public class Robot extends LoggedRobot {
  public static Swerve swerve;
  public static IntakeArm intakeArm;
  public static Roller intakeRoller;
  public static Roller hopperRollers;
  public static Roller indexerRoller;
  public static Roller shooterRoller;
  public static Climb climb;
  public static Vision vision;
  public static LED leds;

  public PowerDistribution pdh = new PowerDistribution(RobotConfig.CAN.PDH_ID, ModuleType.kRev);

  public Robot() {

    Logger.recordMetadata("ProjectName", BuildConstants.MAVEN_NAME);
    Logger.recordMetadata("BuildDate", BuildConstants.BUILD_DATE);
    Logger.recordMetadata("GitSHA", BuildConstants.GIT_SHA);
    Logger.recordMetadata("GitDate", BuildConstants.GIT_DATE);
    Logger.recordMetadata("GitBranch", BuildConstants.GIT_BRANCH);

    switch (BuildConstants.DIRTY) {
      case 0 -> Logger.recordMetadata("GitDirty", "All changes committed");
      case 1 -> Logger.recordMetadata("GitDirty", "Uncomitted changes");
      default -> Logger.recordMetadata("GitDirty", "Unknown");
    }

    RobotType robotType = MiscUtils.getRobotType();
    Logger.recordOutput("Robot Type", robotType);
    Logger.recordOutput("Is Replay Mode?", MiscUtils.isReplay());

    switch (robotType) {
      case REAL -> {
        Logger.addDataReceiver(new NT4Publisher());
        Logger.addDataReceiver(new WPILOGWriter("/home/lvuser/logs/"));
      }
      case SIM -> {
        if (MiscUtils.isReplay()) {
          setUseTiming(false);
          String logPath = LogFileUtil.findReplayLog();
          Logger.setReplaySource(new WPILOGReader(logPath));
          Logger.addDataReceiver(new NT4Publisher());
          Logger.addDataReceiver(new WPILOGWriter(LogFileUtil.addPathSuffix(logPath, "_replay")));
        } else {
          Logger.addDataReceiver(new NT4Publisher());
          Logger.addDataReceiver(new WPILOGWriter());
        }
      }
    }

    LoggedPowerDistribution.getInstance(RobotConfig.CAN.PDH_ID, ModuleType.kRev);

    Logger.registerURCL(URCL.startExternal());
    Logger.start();
  }

  @Override
  public void robotInit() {
    swerve = new Swerve();
    intakeArm = new IntakeArm();
    intakeRoller = new Roller(RollerImplementations.INTAKE);
    hopperRollers = new Roller(RollerImplementations.HOPPER);
    indexerRoller = new Roller(RollerImplementations.INDEXER);
    shooterRoller = new Roller(RollerImplementations.SHOOTER);
    // climb = new Climb();
    vision = new Vision();
    leds = new LED();

    pdh.setSwitchableChannel(true);

    LEDBindings.apply();

    ButtonBindings.apply();
    AutoUtils.initAutoUtils();
    DriverStation.silenceJoystickConnectionWarning(true);
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void disabledInit() {
    leds.setState(LEDConfig.State.RAINBOW, 1);

  }

  @Override
  public void disabledPeriodic() {
  }

  @Override
  public void disabledExit() {
    Robot.swerve.syncEncoderPositions();
  }

  @Override
  public void autonomousInit() {
    AutoUtils.runSelectedCommand();
    // Dont use ^ anymore. See AutoUtils.setupAutoTrigger()

    // In here should be just any special setup needed before auto starts
    // For example, if we do piece detection, maybe we would want to select a
    // different preset
  }

  @Override
  public void autonomousPeriodic() {
  }

  @Override
  public void autonomousExit() {

  }

  @Override
  public void teleopInit() {
    ButtonBindings.apply();
  }

  @Override
  public void teleopPeriodic() {
  }

  @Override
  public void teleopExit() {
  }

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {
  }

  @Override
  public void testExit() {
  }

  @Override
  public void simulationInit() {
    DriverStationSim.setAllianceStationId(AllianceStationID.Red1);
  }
}
