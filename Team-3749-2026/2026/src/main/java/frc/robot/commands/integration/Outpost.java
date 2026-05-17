package frc.robot.commands.integration;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

/**
 * Command to stow the intake - Moves intake arm to the STOW position - Sets velocity of the intake
 * roller to STOP (zero)
 */
public class Outpost extends Command {

  public Outpost() {
    addRequirements(Robot.hopperRollers);
  }

  @Override
  public void initialize() {
    Robot.hopperRollers.setState(RollerStates.RUN_HOPPER);
  }

  @Override
  public boolean isFinished() {

    return (Robot.hopperRollers.isStableState());
  }
}
