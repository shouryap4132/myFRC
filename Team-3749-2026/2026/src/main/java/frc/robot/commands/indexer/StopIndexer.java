package frc.robot.commands.indexer;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

/**
 * Command to stop the indexer flywheel
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class StopIndexer extends Command {

  public StopIndexer() {
    addRequirements(Robot.indexerRoller);
  }

  @Override
  public void initialize() {
    Robot.indexerRoller.setState(RollerStates.STOP);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
