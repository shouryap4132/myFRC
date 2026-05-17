package frc.robot.commands.shooter;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;


/**
 * Command to auto aim and fire when ready
 */
public class AutoShoot extends AimAuto {
    public AutoShoot() {
        addRequirements(Robot.shooterRoller, Robot.indexerRoller, Robot.hopperRollers);
    }

    /* 
    @Override
    public void initialize() {
        super.initialize();
    }*/

    @Override
    public void execute() {
    super.execute();

        if (Robot.swerve.getIsAimed() && Robot.shooterRoller.isStableState()) {
            Robot.hopperRollers.setState(RollerStates.RUN_HOPPER);
            Robot.indexerRoller.setState(RollerStates.INDEX);
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        super.end(interrupted);
        Robot.hopperRollers.setState(RollerStates.STOP);
        Robot.indexerRoller.setState(RollerStates.STOP);
    }
}
