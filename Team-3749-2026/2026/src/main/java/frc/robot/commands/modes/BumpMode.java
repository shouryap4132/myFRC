package frc.robot.commands.modes;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;

public class BumpMode extends Command {

  public BumpMode() {
    addRequirements(Robot.intakeArm);
  }

  @Override
  public void initialize() {
    Robot.intakeArm.setState(IntakeArmStates.BUMP);
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  @Override
  public void end(boolean interrupted) {
    Robot.intakeArm.setState(IntakeArmStates.STOW);
  }
}
