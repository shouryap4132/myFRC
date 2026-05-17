package frc.robot.commands.indexer;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

/**
 * Command to run the indexer flywheel
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class StartIndexer extends Command {

  public StartIndexer() {
    addRequirements(Robot.indexerRoller);
  }

  @Override
  public void initialize() {
    Robot.indexerRoller.setState(RollerStates.INDEX);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
