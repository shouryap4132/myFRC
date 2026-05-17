package frc.robot.commands.hopper;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Robot;
import frc.robot.config.RollerConfig.RollerStates;

public class ShuffleForwardHopper extends Command {

  private static final double OSCILLATION_FORWARD_PERIOD_SECONDS = 0.8;
  private static final double OSCILLATION_STOP_PERIOD_SECONDS = 0.2;
  private final Timer timer = new Timer();
  private boolean forward = true;

  public ShuffleForwardHopper() {
    addRequirements(Robot.hopperRollers);
  }

  @Override
  public void initialize() {
    timer.restart();
    forward = true;
    Robot.hopperRollers.setState(RollerStates.SHUFFLE_FORWARD);
  }

  @Override
  public void execute() {
    if (forward) {
      if (timer.hasElapsed(OSCILLATION_FORWARD_PERIOD_SECONDS)) {
        forward = !forward;
        Robot.hopperRollers.setState(RollerStates.STOP);
        timer.restart();
      }
    } else if (timer.hasElapsed(OSCILLATION_STOP_PERIOD_SECONDS)) {
      forward = !forward;
      Robot.hopperRollers.setState(RollerStates.SHUFFLE_FORWARD);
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
