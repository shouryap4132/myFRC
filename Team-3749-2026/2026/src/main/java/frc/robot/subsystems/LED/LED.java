package frc.robot.subsystems.LED;

import edu.wpi.first.wpilibj.LEDPattern;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

import frc.robot.config.LEDConfig;
import frc.robot.config.RobotConfig.RobotType;
import frc.robot.subsystems.LED.real.LedReal;
import frc.robot.subsystems.LED.sim.LedSim;
import frc.robot.utils.MiscUtils;
import java.util.function.Supplier;

public class LED extends SubsystemBase {
    private final LEDIO io;

    private LEDConfig.State currentState;
    private Supplier<LEDPattern> patternSupplier;
    private int currentPin;

    public LED() {
        if (MiscUtils.getRobotType() == RobotType.REAL) {
            io = new LedReal();
        } else {
            io = new LedSim();
        }

        currentState = LEDConfig.State.DISABLED;
        patternSupplier = currentState.patternSupplier();
        currentPin = 0; // default pin
    }

    /**
     * Sets the LED state and which Arduino analog/PWM pin to write to.
     *
     * @param state the LED state
     * @param pin   the Arduino pin number this strip is connected to
     */
    public void setState(LEDConfig.State state, int pin) {
        currentState = state;
        patternSupplier = state.patternSupplier();
        currentPin = pin;
    }

    public LEDConfig.State getState() {
        return currentState;
    }

    /**
     * Sets a custom LED pattern and which Arduino analog/PWM pin to write to.
     *
     * @param pattern the LED pattern to apply
     * @param pin     the Arduino pin number this strip is connected to
     */
    public void setPattern(LEDPattern pattern, int pin) {
        currentState = LEDConfig.State.CUSTOM;
        patternSupplier = () -> pattern;
        currentPin = pin;
    }

    public int getCurrentPin() {
        return currentPin;
    }

    public void stop() {
        io.stop();
    }

    private void logData() {
        Logger.recordOutput("LED/State", currentState.name());
        Logger.recordOutput("LED/Pin", currentPin);
        Logger.recordOutput("LED/Connected", io.isConnected());
        Logger.recordOutput(
                "LED/currentCommand",
                this.getCurrentCommand() == null ? "None" : this.getCurrentCommand().getName());
    }

    @Override
    public void periodic() {
        io.setPattern(patternSupplier.get(), currentPin);
        io.applyPattern(currentPin);
        logData();
    }
}