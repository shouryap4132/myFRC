package frc.robot.commands.indexer;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

public class Feed extends Command {

  public Feed() {
    addRequirements(Robot.indexerRoller, Robot.hopperRollers);
  }

  @Override
  public void initialize() {
    Robot.indexerRoller.setState(RollerStates.INDEX);
    Robot.hopperRollers.setState(RollerStates.RUN_HOPPER);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
