package frc.robot.commands.modes;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;
import frc.robot.config.RollerConfig.RollerStates;

public class DefenseMode extends Command {

  public DefenseMode() {
    addRequirements(Robot.intakeArm, Robot.intakeRoller);
  }

  @Override
  public void initialize() {
    Robot.intakeArm.setState(IntakeArmStates.STOW);
    Robot.intakeRoller.setState(RollerStates.STOP);
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  @Override
  public void end(boolean interrupted) {}
}
