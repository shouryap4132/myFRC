package frc.robot.config;

import edu.wpi.first.wpilibj.Alert;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.XboxController.Axis;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.Robot;
import frc.robot.commands.FullReset;
import frc.robot.commands.NoArmReset;
import frc.robot.commands.hopper.*;
import frc.robot.commands.indexer.Feed;
import frc.robot.commands.intake.RunIntake;
import frc.robot.commands.intake.StowIntake;
import frc.robot.commands.modes.BumpMode;
import frc.robot.commands.shooter.AimAuto;
import frc.robot.commands.shooter.AutoShoot;
import frc.robot.commands.shooter.AimPass;
import frc.robot.commands.shooter.AimTower;
import frc.robot.commands.shooter.ShootFromTower;
import frc.robot.commands.shooter.ShootFromTrench;
import frc.robot.commands.shooter.Shoot;
import frc.robot.commands.swerve.TeleopCommand;
import frc.robot.utils.BindUtils.Bind;
import frc.robot.utils.BindUtils;
import frc.robot.commands.swerve.XShapeModules;
import frc.robot.config.RobotConfig.ControlMode;
import frc.robot.config.RobotConfig.Input;
import java.util.function.Consumer;
import org.littletonrobotics.junction.Logger;

public final class ButtonBindings {
  private static final Trigger hasDualControllers = new Trigger(() -> DriverStation.getJoystickType(1) > 1);

  public static final CommandXboxController pilot = new CommandXboxController(Input.PILOT_PORT);
  public static final CommandXboxController operator = new CommandXboxController(Input.OPERATOR_PORT);

  public static final Alert controllerAlert = new Alert("No controllers connected!", Alert.AlertType.kError);

  private static boolean pilotManualControllerMode = false;
  private static boolean operatorManualControllerMode = false;

  public enum ButtonModes {
    PILOT_DEFAULT(
        (CommandXboxController ctl) -> {
          Command runIntakeHold = new RunIntake().andThen(Commands.none());
          Command runIntakeToggle = new RunIntake().andThen(Commands.none());
          Command scoreTower = new AimTower().andThen(new Shoot());
          Command toggleBumpMode = new BumpMode().andThen(Commands.none());
          Command manualFeed = new Feed().andThen(Commands.none());
          Command shuffle = new ShuffleHopper().andThen(Commands.none());
          Command shuffleForward = new ShuffleForwardHopper().andThen(Commands.none());
          Command shuffleReverse = new ShuffleReverseHopper().andThen(Commands.none());
          Command fullReset = new FullReset().andThen(Commands.none());
          Command noArmReset = new NoArmReset().andThen(Commands.none());

          Bind.button(ctl.leftTrigger()).onTrue(runIntakeHold);
          Bind.button(ctl.leftBumper()).toggleOnTrue(runIntakeToggle);
          Bind.button(ctl.rightTrigger()).whileHeld(scoreTower);
          Bind.button(ctl.y()).toggleOnTrue(toggleBumpMode);
          Bind.button(ctl.b()).whileHeld(manualFeed);
          Bind.button(ctl.a()).whileHeld(shuffle);
          Bind.button(ctl.povLeft()).whileHeld(shuffleForward);
          Bind.button(ctl.povRight()).whileHeld(shuffleReverse);
          Bind.button(ctl.povDown()).toggleOnTrue(fullReset);
          Bind.button(ctl.povUp()).onTrue(noArmReset);
        }),

    PILOT_MANUAL(
        (CommandXboxController ctl) -> {
          Command runIntakeHold = new RunIntake().andThen(Commands.none());
          Command runIntakeToggle = new RunIntake().andThen(Commands.none());
          Command scoreTower = new AimTower().andThen(new Shoot());
          Command toggleBumpMode = new BumpMode().andThen(Commands.none());
          Command manualFeed = new Feed().andThen(Commands.none());
          Command shuffle = new ShuffleHopper().andThen(Commands.none());
          Command shuffleForward = new ShuffleForwardHopper().andThen(Commands.none());
          Command shuffleReverse = new ShuffleReverseHopper().andThen(Commands.none());
          Command fullReset = new FullReset().andThen(Commands.none());
          Command noArmReset = new NoArmReset().andThen(Commands.none());

          Bind.button(ctl.leftTrigger()).onTrue(runIntakeHold);
          Bind.button(ctl.leftBumper()).toggleOnTrue(runIntakeToggle);
          Bind.button(ctl.rightTrigger()).whileHeld(scoreTower);
          Bind.button(ctl.y()).toggleOnTrue(toggleBumpMode);
          Bind.button(ctl.b()).whileHeld(manualFeed);
          Bind.button(ctl.a()).whileHeld(shuffle);
          Bind.button(ctl.povLeft()).whileHeld(shuffleForward);
          Bind.button(ctl.povRight()).whileHeld(shuffleReverse);
          Bind.button(ctl.povDown()).toggleOnTrue(fullReset);
          Bind.button(ctl.povUp()).onTrue(noArmReset);

        }),

    OPERATOR_DEFAULT(
        (CommandXboxController ctl) -> {
          Command scoreTower = new AimTower().andThen(new Shoot());
          Command runIntakeHold = new RunIntake().andThen(Commands.none());
          Command scoreAuto = new AimAuto().andThen(new Shoot());
          Command runIntakeToggle = new RunIntake().andThen(Commands.none());
          Command scorePass = new AimPass().andThen(new Shoot());
          Command manualFeed = new Feed().andThen(Commands.none());
          Command shuffle = new ShuffleHopper().andThen(Commands.none());
          Command shuffleForward = new ShuffleForwardHopper().andThen(Commands.none());
          Command shuffleReverse = new ShuffleReverseHopper().andThen(Commands.none());
          Command fullReset = new FullReset().andThen(Commands.none());
          Command noArmReset = new NoArmReset().andThen(Commands.none());

          Bind.button(ctl.leftTrigger()).whileHeld(scoreTower);
          Bind.button(ctl.leftBumper()).onTrue(runIntakeHold);
          Bind.button(ctl.rightTrigger()).whileHeld(scoreAuto);
          Bind.button(ctl.rightBumper()).toggleOnTrue(runIntakeToggle);
          Bind.button(ctl.y()).whileHeld(scorePass);
          Bind.button(ctl.b()).whileHeld(manualFeed);
          Bind.button(ctl.a()).whileHeld(shuffle);
          Bind.button(ctl.povLeft()).whileHeld(shuffleForward);
          Bind.button(ctl.povRight()).whileHeld(shuffleReverse);
          Bind.button(ctl.povDown()).onTrue(fullReset);
          Bind.button(ctl.povUp()).onTrue(noArmReset);
        }),

    OPERATOR_MANUAL(
        (CommandXboxController ctl) -> {
          Command scoreTower = new AimTower().andThen(new Shoot());
          Command runIntakeHold = new RunIntake().andThen(Commands.none());
          Command scoreAuto = new AimAuto().andThen(new Shoot());
          Command runIntakeToggle = new RunIntake().andThen(Commands.none());
          Command scorePass = new AimPass().andThen(new Shoot());
          Command manualFeed = new Feed().andThen(Commands.none());
          Command shuffle = new ShuffleHopper().andThen(Commands.none());
          Command shuffleForward = new ShuffleForwardHopper().andThen(Commands.none());
          Command shuffleReverse = new ShuffleReverseHopper().andThen(Commands.none());
          Command fullReset = new FullReset().andThen(Commands.none());
          Command noArmReset = new NoArmReset().andThen(Commands.none());

          Bind.button(ctl.leftTrigger()).whileHeld(scoreTower);
          Bind.button(ctl.leftBumper()).onTrue(runIntakeHold);
          Bind.button(ctl.rightTrigger()).whileHeld(scoreAuto);
          Bind.button(ctl.rightBumper()).toggleOnTrue(runIntakeToggle);
          Bind.button(ctl.y()).whileHeld(scorePass);
          Bind.button(ctl.b()).whileHeld(manualFeed);
          Bind.button(ctl.a()).whileHeld(shuffle);
          Bind.button(ctl.povLeft()).whileHeld(shuffleForward);
          Bind.button(ctl.povRight()).whileHeld(shuffleReverse);
          Bind.button(ctl.povDown()).onTrue(fullReset);
          Bind.button(ctl.povUp()).onTrue(noArmReset);
        });

    public final Consumer<CommandXboxController> bindings;

    private ButtonModes(Consumer<CommandXboxController> bindings) {
      this.bindings = bindings;
    }

    public void apply(CommandXboxController ctl) {
      bindings.accept(ctl);
    }
  }

  public static void twoControllerBindings(CommandXboxController piCtl, CommandXboxController opCtl) {
    /////////////////////////////////// PILOT ///////////////////////////////////
    Bind.button(piCtl.start()).onTrue(Robot.swerve::reset);

    Bind.button(piCtl.back()).onTrue(Commands.runOnce(() -> {
      pilotManualControllerMode = !pilotManualControllerMode;
      if (pilotManualControllerMode) {
        ButtonModes.PILOT_MANUAL.apply(piCtl);
        CommandScheduler.getInstance().schedule(BindUtils.rumble(piCtl, 2));
      } else {
        ButtonModes.PILOT_DEFAULT.apply(piCtl);
        CommandScheduler.getInstance().schedule(BindUtils.rumble(piCtl, 1));
      }

      Logger.recordOutput("Controllers/pilotAlt", pilotManualControllerMode);
    }));

    ButtonModes.PILOT_DEFAULT.apply(piCtl);

    /////////////////////////////////// OPERATOR ///////////////////////////////////

    Bind.button(opCtl.back()).onTrue(Commands.runOnce(() -> {
      operatorManualControllerMode = !operatorManualControllerMode;
      if (operatorManualControllerMode) {
        ButtonModes.OPERATOR_MANUAL.apply(opCtl);
        CommandScheduler.getInstance().schedule(BindUtils.rumble(opCtl, 2));
      } else {
        ButtonModes.OPERATOR_DEFAULT.apply(opCtl);
        CommandScheduler.getInstance().schedule(BindUtils.rumble(opCtl, 2));
      }

      Logger.recordOutput("Controllers/operatorAlt", operatorManualControllerMode);
    }));

    ButtonModes.OPERATOR_DEFAULT.apply(opCtl);
  }

  public static void oneControllerBindings(CommandXboxController ctl) {
    // PILOT ONLY bindings when only one controller in connected
    ButtonModes.PILOT_DEFAULT.apply(ctl);

    Bind.button(ctl.back()).onTrue(Commands.runOnce(() -> {
      pilotManualControllerMode = !pilotManualControllerMode;
      if (operatorManualControllerMode) {
        ButtonModes.OPERATOR_MANUAL.apply(ctl);
        CommandScheduler.getInstance().schedule(BindUtils.rumble(ctl, 2));
      } else {
        ButtonModes.OPERATOR_DEFAULT.apply(ctl);
        CommandScheduler.getInstance().schedule(BindUtils.rumble(ctl, 1));
      }

      Logger.recordOutput("Controllers/pilotAlt", pilotManualControllerMode);
    }));
  }

  public static void simBindings(CommandXboxController piCtl, CommandXboxController opCtl) {
    // Bind.button(piCtl.start()).onTrue(Robot.swerve::reset);
    // Bind.button(piCtl.a()).whileHeld(new AutoAim());

    // Bind.button(piCtl.x()).onTrue(new RunIntake());
    // Bind.button(piCtl.y()).toggleOnTrue(new StowIntake());

    Command runIntake = new RunIntake().andThen(Commands.none());
    Command stowIntake = new StowIntake().andThen(Commands.none());

    Bind.button(piCtl.x()).onTrue(runIntake);
    Bind.button(piCtl.y()).toggleOnTrue(stowIntake);
  }

  public static void setDefaultCommands() {
    ControlMode mode = BindUtils.getControlMode();

    switch (mode) {
      // case BOTH, PILOT_ONLY, SIM -> {}
      default -> {
        Robot.swerve.setDefaultCommand(
            new TeleopCommand(
                () -> BindUtils.getAxis(pilot, Axis.kLeftX),
                () -> BindUtils.getAxis(pilot, Axis.kLeftY),
                () -> BindUtils.getAxis(pilot, Axis.kRightX)));
      }
    }
  }

  public static void apply() {
    hasDualControllers.onChange(Commands.runOnce(ButtonBindings::apply));

    ControlMode mode = BindUtils.getControlMode();
    setDefaultCommands();

    switch (mode) {
      case BOTH -> twoControllerBindings(pilot, operator);
      case PILOT_ONLY -> oneControllerBindings(pilot);
      case OPERATOR_ONLY -> oneControllerBindings(operator);
      case SIM -> simBindings(pilot, operator);
      case NONE -> {
      }
    }

    controllerAlert.set(mode == ControlMode.NONE);
    Logger.recordOutput("Controllers/ControlMode", mode);
  }

}
