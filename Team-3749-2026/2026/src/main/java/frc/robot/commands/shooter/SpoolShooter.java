package frc.robot.commands.shooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

public class SpoolShooter extends Command {

  public SpoolShooter() {
    addRequirements(Robot.shooterRoller);
  }

  @Override
  public void initialize() {
    Robot.shooterRoller.setState(RollerStates.HIGH_SHOOTER_SPEED);
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  @Override
  public void end(boolean interrupted) {
    Robot.shooterRoller.setState(RollerStates.IDLE);
  }
}
