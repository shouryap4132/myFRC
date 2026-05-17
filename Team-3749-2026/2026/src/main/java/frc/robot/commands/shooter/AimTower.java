package frc.robot.commands.shooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

public class AimTower extends Command {

  public AimTower() {
    addRequirements(Robot.shooterRoller);
  }

  @Override
  public void initialize() {
    Robot.shooterRoller.setState(RollerStates.SHOOT_TOWER);
  }

  @Override
  public boolean isFinished() {
    return Robot.shooterRoller.isStableState();
  }

  @Override
  public void end(boolean interrupted) {
    if (interrupted) {
      Robot.shooterRoller.setState(RollerStates.IDLE);
    }
  }
}