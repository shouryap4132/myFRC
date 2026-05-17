package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;
import frc.robot.config.RollerConfig.RollerStates;

public class ReverseIntake extends Command {

    public ReverseIntake() {
        addRequirements(Robot.intakeRoller);
    }

    @Override
    public void initialize() {
        Robot.intakeRoller.setState(RollerStates.OUTTAKE);

    }

    @Override
    public void execute() {

    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        Robot.intakeRoller.setState(RollerStates.STOP);
    }
}
