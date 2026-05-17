package frc.robot.commands.intake;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;

/** Shuffle the intake: Moves intake arm up/down */
public class ShuffleIntake extends Command {

  private final Timer timer = new Timer();
  private IntakeArmStates prevArmState;

  public ShuffleIntake() {
    addRequirements(Robot.intakeArm);
    prevArmState = Robot.intakeArm.getState();
  }

  @Override
  public void initialize() {
    timer.reset();
    timer.start();
  }

  @Override
  public void execute() {
    // Rn arm toggle period is 1 sec and roller period is 0.5 secs, this will probably be moved into
    // constants
    IntakeArmStates targetArmState =
        ((int) (timer.get() / 1)) % 2 == 1 ? IntakeArmStates.STOW : IntakeArmStates.DEPLOYED;
    Robot.intakeArm.setState(targetArmState);
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  @Override
  public void end(boolean interrupted) {
    Robot.intakeArm.setState(prevArmState);
  }
}
