package frc.robot.subsystems.LED;

import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.config.LEDConfig;

public final class LEDBindings {
    private LEDBindings() {}

    public static void apply() {
    }

    public static void bindState(Trigger trigger, LED led, LEDConfig.State onState, LEDConfig.State offState, int pin) {
        trigger.onTrue(Commands.runOnce(() -> led.setState(onState, pin)));
        trigger.onFalse(Commands.runOnce(() -> led.setState(offState, pin)));
    }

    public static void bindPattern(Trigger trigger, LED led, LEDConfig.State patternState, LEDConfig.State offState, int pin) {
        trigger.onTrue(Commands.runOnce(() -> led.setState(patternState, pin)));
        trigger.onFalse(Commands.runOnce(() -> led.setState(offState, pin)));
    }
}