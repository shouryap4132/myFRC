package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;
import frc.robot.config.RollerConfig.RollerStates;

public class FullReset extends Command {

  public FullReset() {
    addRequirements(
        Robot.hopperRollers, Robot.indexerRoller, Robot.shooterRoller, Robot.intakeRoller);
    // addRequirements(Robot.climbLeft);
    addRequirements(Robot.intakeArm);
  }

  @Override
  public void initialize() {
    Robot.hopperRollers.setState(RollerStates.STOP);
    Robot.indexerRoller.setState(RollerStates.STOP);
    Robot.shooterRoller.setState(RollerStates.IDLE);
    Robot.intakeRoller.setState(RollerStates.STOP);
    Robot.intakeArm.setState(IntakeArmStates.STOW);
  }

  @Override
  public void execute() {}

  @Override
  public boolean isFinished() {
    return false;
  }
}
