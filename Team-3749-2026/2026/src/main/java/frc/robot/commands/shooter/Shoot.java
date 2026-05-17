package frc.robot.commands.shooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

public class Shoot extends Command {

  public Shoot() {
    addRequirements(Robot.hopperRollers);
  }

  @Override
  public void initialize() {
    Robot.hopperRollers.setState(RollerStates.RUN_HOPPER);
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  @Override
  public void end(boolean interrupted) {
    Robot.hopperRollers.setState(RollerStates.STOP);
  }
}
