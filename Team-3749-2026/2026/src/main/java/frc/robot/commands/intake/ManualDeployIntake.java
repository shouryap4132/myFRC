package frc.robot.commands.intake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;
import frc.robot.config.RollerConfig.RollerStates;

public class ManualDeployIntake extends Command {

  private IntakeArmStates previousArmState;

  public ManualDeployIntake() {
    addRequirements(Robot.intakeArm, Robot.intakeRoller);
  }

  @Override
  public void initialize() {
    previousArmState = Robot.intakeArm.getState();
    Robot.intakeArm.setState(IntakeArmStates.DEPLOYED);
  }

  @Override
  public void execute() {
    if (Robot.intakeArm.isStableState()) {
      Robot.intakeRoller.setState(RollerStates.INTAKE);
    }
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  @Override
  public void end(boolean interrupted) {
    Robot.intakeRoller.setState(RollerStates.STOP);
    Robot.intakeArm.setState(previousArmState != null ? previousArmState : IntakeArmStates.STOW);
  }
}
