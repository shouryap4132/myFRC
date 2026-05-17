package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;
import frc.robot.config.RollerConfig.RollerStates;

/**
 * Command to deploy the intake - Moves intake arm to the DEPLOYED position -
 * Sets velocity of the
 * intake roller to INTAKE (defined in RollerConfig)
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class RunIntake extends Command {

  public RunIntake() {
    addRequirements(Robot.intakeArm);
    addRequirements(Robot.intakeRoller);
  }

  @Override
  public void initialize() {
    Robot.intakeArm.setState(IntakeArmStates.DEPLOYED);
    Robot.intakeRoller.setState(RollerStates.INTAKE);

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
