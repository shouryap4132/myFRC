package frc.robot;

import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.commands.FullReset;
import frc.robot.commands.NoArmReset;
import frc.robot.commands.hopper.ShuffleHopper;
import frc.robot.commands.intake.ShuffleIntake;
import frc.robot.commands.modes.DefenseMode;
import frc.robot.config.IntakeArmConfig.IntakeArmStates;
import frc.robot.config.RollerConfig.RollerStates;

public class RobotTriggers {
    
    // shooter (flywheel, hood, autoaum)
    // public static Trigger shooterReady = new Trigger(() -> Robot.shooterHood.isStableState() && Robot.shooterRoller.isStableState());
    // public static Trigger towerAim = new Trigger(() -> Robot.shooterHood.getState() == ShooterHoodStates.TOWER);
    // public static Trigger towerReady = towerAim.and(shooterReady);
    // public static Trigger autoAim = new Trigger(() -> Robot.shooterHood.getState() == ShooterHoodStates.AIM_TARGET);
    // public static Trigger autoAimReady = autoAim.and(shooterReady);

    // intake
    public static Trigger shufflingIntake = new Trigger(() -> CommandScheduler.getInstance().isScheduled(new ShuffleIntake()));
    public static Trigger intakeRunning = new Trigger(() -> Robot.intakeRoller.getState() == RollerStates.INTAKE);
    public static Trigger intakeArmDown = new Trigger(() -> Robot.intakeArm.getState() == IntakeArmStates.DEPLOYED);
    public static Trigger bumpMode = new Trigger(() -> Robot.intakeArm.getState() == IntakeArmStates.BUMP);

    // hopper
    public static Trigger hopperRunning = new Trigger(() -> Robot.hopperRollers.getState() == RollerStates.RUN_HOPPER);
    public static Trigger hopperReversing = new Trigger(() -> Robot.hopperRollers.getState() == RollerStates.REVERSE_HOPPER);
    public static Trigger shufflingHopper = new Trigger(() -> CommandScheduler.getInstance().isScheduled(new ShuffleHopper()));
    public static Trigger hopperJammed = new Trigger(() -> Robot.hopperRollers.getJammed());

    // indexer
    public static Trigger feeding = new Trigger(() -> (
        Robot.hopperRollers.getState() == RollerStates.RUN_HOPPER && Robot.indexerRoller.getState() == RollerStates.INDEX));
    public static Trigger indexing = new Trigger(() -> Robot.indexerRoller.getState() == RollerStates.INDEX);

    // modes
    public static Trigger defenseMode = new Trigger(() -> CommandScheduler.getInstance().isScheduled(new DefenseMode()));

    // misc
    public static Trigger noArmResetting = new Trigger(() -> CommandScheduler.getInstance().isScheduled(new NoArmReset()));
    public static Trigger fullResetting = new Trigger(() -> CommandScheduler.getInstance().isScheduled(new FullReset()));
}
