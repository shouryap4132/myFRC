// package frc.robot.commands.climb;

// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.subsystems.Climb.Climb;

// public class AutoTune extends Command {

// private final Climb climb;

// public AutoTune(Climb climb) {
// this.climb = climb;
// addRequirements(climb);
// }

// @Override
// public void initialize() {
// climb.startFeedforwardTuning();
// }

// @Override
// public void execute() {
// climb.updateFeedforwardTuning();
// }

// @Override
// public boolean isFinished() {
// return climb.isFeedforwardTuningFinished();
// }

// @Override
// public void end(boolean interrupted) {
// climb.stopFeedforwardTuning();
// }
// }
