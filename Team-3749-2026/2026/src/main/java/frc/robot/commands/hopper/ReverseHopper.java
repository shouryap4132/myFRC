package frc.robot.commands.hopper;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

/**
 * Command to run the hopper motors
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class ReverseHopper extends Command {

  public ReverseHopper() {
    addRequirements(Robot.hopperRollers);
  }

  @Override
  public void initialize() {
    Robot.hopperRollers.setState(RollerStates.REVERSE_HOPPER);
  }

  @Override
  public boolean isFinished() {
    return true;
  }

  @Override
  public void end(boolean interrupted) {
    Robot.hopperRollers.setState(RollerStates.STOP);
  }

}
