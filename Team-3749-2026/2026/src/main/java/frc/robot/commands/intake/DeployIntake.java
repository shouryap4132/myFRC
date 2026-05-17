package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;

/**
 * Command to deploy the intake - Moves intake arm to the DEPLOYED position -
 * Sets velocity of the
 * intake roller to INTAKE (defined in RollerConfig)
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public class DeployIntake extends Command {

  public DeployIntake() {
    addRequirements(Robot.intakeArm);
  }

  @Override
  public void initialize() {
    Robot.intakeArm.setState(IntakeArmStates.DEPLOYED);
  }

  @Override
  public void execute() {
  }

  @Override
  public boolean isFinished() {
    return Robot.intakeArm.isStableState();
  }

  @Override
  public void end(boolean interrupted) {
  }
}
