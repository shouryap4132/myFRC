package frc.robot.commands.shooter;

import static edu.wpi.first.units.Units.*;

import com.pathplanner.lib.util.FlippingUtil;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.commands.auto.ChoreoVars;
import frc.robot.config.RobotConfig.Accuracy;
import frc.robot.config.RollerConfig.RollerStates;
import frc.robot.utils.MiscUtils;

public class ShootFromTower extends Command {
    Pose2d towerPoseUnflipped = ChoreoVars.Poses.shootFromTower;
    Pose2d towerPose;

    float rangeOfCommand = 2;

    public ShootFromTower() {
        addRequirements(Robot.swerve, Robot.shooterRoller);
    }

    @Override
    public void initialize() {

        Pose2d base = DriverStation.getAlliance().get() == DriverStation.Alliance.Red
                ? FlippingUtil.flipFieldPose(towerPoseUnflipped)
                : towerPoseUnflipped;

        Pose2d robot = Robot.swerve.getPose();

        double dist = robot.getTranslation().getDistance(base.getTranslation());

        if (dist <= rangeOfCommand) {
            towerPose = base;
        }

        Robot.shooterRoller.setState(RollerStates.SHOOT_TOWER); // whatever the velocity is (something like 300)
    }

    @Override
    public void execute() {
        Pose2d pose = Robot.swerve.getPose();

        if (towerPose != null) {
            if (MiscUtils.withinMargin(
                    Accuracy.Swerve.TRANSLATE_TOLERANCE.in(Meters), towerPose.getX(), pose.getX())
                    && MiscUtils.withinMargin(
                            Accuracy.Swerve.TRANSLATE_TOLERANCE.in(Meters), towerPose.getY(), pose.getY())
                    && MiscUtils.withinMargin(
                            Accuracy.Swerve.ROTATION_TOLERANCE.in(Radians),
                            towerPose.getRotation().getRadians(),
                            pose.getRotation().getRadians())) {

                if (Robot.shooterRoller.isStableState()) {
                    Robot.hopperRollers.setState(RollerStates.RUN_HOPPER);
                    Robot.indexerRoller.setState(RollerStates.INDEX);
                }

                Robot.swerve.stopModules();

            }
            else{
                Robot.swerve.driveToPose(towerPose);
            }
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        Robot.shooterRoller.setState(RollerStates.STOP);
        Robot.hopperRollers.setState(RollerStates.STOP);
        Robot.indexerRoller.setState(RollerStates.STOP);
    }
}
