package frc.robot.commands.climb;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.ClimbConfig.ClimbStates;

/** Command to extend the climb arms */
public class ExtendClimb extends Command {

  public ExtendClimb() {
    addRequirements(Robot.climb);
  }

  @Override
  public void initialize() {
    Robot.climb.setState(ClimbStates.CLIMB);
  }

  @Override
  public boolean isFinished() {
    return true;
  }
}
