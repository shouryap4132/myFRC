package frc.robot.commands.shooter;

import static edu.wpi.first.units.Units.RadiansPerSecond;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.FieldConfig;
import frc.robot.config.RollerConfig.RollerStates;
import frc.robot.config.RollerConfig.ShooterRollerConfig;
import frc.robot.utils.ShooterCalculator;
import java.util.Optional;
import org.littletonrobotics.junction.Logger;

public class AimPass extends Command {

  private ShooterCalculator.ShooterTarget latestTarget = null;

  public AimPass() {
    addRequirements(Robot.shooterRoller);
  }

  @Override
  public void execute() {
    Pose2d pose = Robot.swerve.getPose();
    Translation2d target = FieldConfig.getCloserPassTarget(pose.getTranslation());

    Optional<ShooterCalculator.ShooterTarget> solution =
        ShooterCalculator.getSolution(pose, target, frc.robot.config.ShooterConfig.ShooterSpecs.SHOOTER_OFFSET.getZ());

    if (solution.isEmpty()) {
      latestTarget = null;
      Robot.shooterRoller.setState(RollerStates.IDLE);
      Logger.recordOutput("Shooter/AimPass/HasSolution", false);
      return;
    }

    latestTarget = solution.get();
    Robot.swerve.lockHeading(latestTarget.driveHeading());

    double targetRadPerSecond =
        latestTarget.velocity().in(edu.wpi.first.units.Units.MetersPerSecond)
            / ShooterRollerConfig.FLYWHEEL_RADIUS_M;
    Robot.shooterRoller.setTargetVelocity(RadiansPerSecond.of(targetRadPerSecond));

    Logger.recordOutput("Shooter/AimPass/HasSolution", true);
    Logger.recordOutput("Shooter/AimPass/DistanceMeters", latestTarget.shotDistanceMeters());
    Logger.recordOutput("Shooter/AimPass/TofSeconds", latestTarget.timeOfFlightSeconds());
    Logger.recordOutput("Shooter/AimPass/HeadingRad", latestTarget.driveHeading().getRadians());
    Logger.recordOutput("Shooter/AimPass/TargetX", target.getX());
    Logger.recordOutput("Shooter/AimPass/TargetY", target.getY());
  }

  @Override
  public boolean isFinished() {
    if (latestTarget == null) {
      return false;
    }

    double headingError =
        Math.abs(
            MathUtil.angleModulus(
                latestTarget.driveHeading().minus(Robot.swerve.getRotation()).getRadians()));

    return headingError <= frc.robot.config.RobotConfig.Accuracy.Swerve.ROTATION_TOLERANCE.in(edu.wpi.first.units.Units.Radians)
        && Robot.shooterRoller.isStableState();
  }

  @Override
  public void end(boolean interrupted) {
    Robot.swerve.unlockHeading();
    if (interrupted) {
      Robot.shooterRoller.setState(RollerStates.IDLE);
    }
    latestTarget = null;
  }
}

