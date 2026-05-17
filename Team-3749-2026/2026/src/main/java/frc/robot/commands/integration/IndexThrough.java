package frc.robot.commands.integration;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

/**
 * Command to stow the intake - Moves intake arm to the STOW position - Sets velocity of the intake
 * roller to STOP (zero)
 */
public class IndexThrough extends Command {

  public IndexThrough() {
    addRequirements(Robot.hopperRollers);
    addRequirements(Robot.indexerRoller);
  }

  @Override
  public void initialize() {
    Robot.hopperRollers.setState(RollerStates.RUN_HOPPER);
    Robot.indexerRoller.setState(RollerStates.INDEX);
    Robot.intakeRoller.setState(RollerStates.INTAKE);
  }

  @Override
  public boolean isFinished() {

    return (Robot.hopperRollers.isStableState()
        && Robot.indexerRoller.isStableState()
        && Robot.intakeRoller.isStableState());
  }
}
