package frc.robot.commands.hopper;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

public class ShuffleReverseHopper extends Command {

  private static final double OSCILLATION_PERIOD_SECONDS = 0.2;
  private final Timer timer = new Timer();
  private boolean forward = true;

  public ShuffleReverseHopper() {
    addRequirements(Robot.hopperRollers);
  }

  @Override
  public void initialize() {
    timer.restart();
    forward = true;
    Robot.hopperRollers.setState(RollerStates.SHUFFLE_REVERSE);
  }

  @Override
  public void execute() {
    if (timer.hasElapsed(OSCILLATION_PERIOD_SECONDS)) {
      forward = !forward;
      Robot.hopperRollers.setState(forward ? RollerStates.SHUFFLE_REVERSE : RollerStates.STOP);
      timer.restart();
    }
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  @Override
  public void end(boolean interrupted) {
    timer.stop();
    Robot.hopperRollers.setState(RollerStates.STOP);
  }
}
