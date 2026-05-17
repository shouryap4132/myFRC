package frc.robot.commands.shooter;

import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Radians;

import com.pathplanner.lib.util.FlippingUtil;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.commands.auto.ChoreoVars;
import frc.robot.config.FieldConfig;
import frc.robot.config.RobotConfig.Accuracy;
import frc.robot.config.RollerConfig.RollerStates;
import frc.robot.utils.MiscUtils;

public class ShootFromTrench extends Command {
    Pose2d trenchPoseUnflipped = ChoreoVars.Poses.shootFromTrench;
    Pose2d trenchPose;

    float rangeOfCommand = 2;

    public ShootFromTrench() {
        addRequirements(Robot.swerve, Robot.shooterRoller);
    }

    @Override
    public void initialize() {

        trenchPose = null;
        Pose2d base = DriverStation.getAlliance().get() == DriverStation.Alliance.Red
                ? FlippingUtil.flipFieldPose(trenchPoseUnflipped)
                : trenchPoseUnflipped;

        Pose2d mirrored = mirrorY(base);
        Pose2d robot = Robot.swerve.getPose();

        double distToBase = robot.getTranslation().getDistance(base.getTranslation());
        double distToMirrored = robot.getTranslation().getDistance(mirrored.getTranslation());

        if (distToBase <= rangeOfCommand) {
            trenchPose = base;
        } else if (distToMirrored <= rangeOfCommand) {
            trenchPose = mirrored;
        } else {
            return;
        }

        Robot.shooterRoller.setState(RollerStates.SHOOT_TRENCH); // whatever the velocity is
    }

    @Override
    public void execute() {
        Pose2d pose = Robot.swerve.getPose();

        if (trenchPose != null) {
            if (MiscUtils.withinMargin(
                    Accuracy.Swerve.TRANSLATE_TOLERANCE.in(Meters), trenchPose.getX(), pose.getX())
                    && MiscUtils.withinMargin(
                            Accuracy.Swerve.TRANSLATE_TOLERANCE.in(Meters), trenchPose.getY(), pose.getY())
                    && MiscUtils.withinMargin(
                            Accuracy.Swerve.ROTATION_TOLERANCE.in(Radians),
                            trenchPose.getRotation().getRadians(),
                            pose.getRotation().getRadians())) {

                if (Robot.shooterRoller.isStableState()) {
                    Robot.hopperRollers.setState(RollerStates.RUN_HOPPER);
                    Robot.indexerRoller.setState(RollerStates.INDEX);
                }
                Robot.swerve.stopModules();

            } else {
                Robot.swerve.driveToPose(trenchPose);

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

    private Pose2d mirrorY(Pose2d pose) {
        return new Pose2d(
                pose.getX(),
                FlippingUtil.fieldSizeY - pose.getY(),
                new Rotation2d(Math.PI * 2).minus(pose.getRotation()));
    }
}