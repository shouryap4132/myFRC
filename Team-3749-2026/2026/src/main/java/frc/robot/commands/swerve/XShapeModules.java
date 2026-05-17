package frc.robot.commands.swerve;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RobotConfig.Accuracy;
import frc.robot.config.RobotConfig.Accuracy.Swerve;
import frc.robot.utils.MiscUtils;

public class XShapeModules extends Command {

  @Override
  public void initialize() {
    addRequirements(Robot.swerve);
  }

  @Override
  public void execute() {
    Robot.swerve.lockModules();
  }

  @Override
  public boolean isFinished() {

    return false;
  }

  @Override
  public void end(boolean interrupted) {
    Robot.swerve.stopModules();
  }
}
