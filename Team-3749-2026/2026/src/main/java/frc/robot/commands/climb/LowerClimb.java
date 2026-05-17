package frc.robot.commands.climb;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.ClimbConfig.ClimbStates;

/** Command to stow the climb arm(s) */
public class LowerClimb extends Command {

  public LowerClimb() {
    addRequirements(Robot.climb);
  }

  @Override
  public void initialize() {
    Robot.climb.setState(ClimbStates.STOW);
  }

  @Override
  public boolean isFinished() {
    return true;
  }
}
