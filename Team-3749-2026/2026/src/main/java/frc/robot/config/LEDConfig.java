package frc.robot.config;

import edu.wpi.first.wpilibj.LEDPattern;
import edu.wpi.first.wpilibj.util.Color;
import java.util.function.Supplier;

/** Centralized LED pattern configuration for the robot. */
public final class LEDConfig {
    public static final int I2C_ADDRESS = 8;    // Arduino I2C address
    public static final int LED_COUNT   = 18;   // Number of LEDs

    public enum State {
        DISABLED,
        AUTONOMOUS,
        TELEOP,
        TEST,
        SIMULATION,
        RAINBOW,
        CUSTOM;

        public Supplier<LEDPattern> patternSupplier() {
            return switch (this) {
                case DISABLED -> () -> LEDPattern.solid(Color.kBlack);
                case AUTONOMOUS -> () -> LEDPattern.solid(Color.kBlue);
                case TELEOP -> () -> LEDPattern.solid(Color.kGreen);
                case TEST -> () -> LEDPattern.solid(new Color(1.0, 0.5, 0.0));
                case SIMULATION -> () -> LEDPattern.solid(Color.kCyan);
                case RAINBOW -> () -> LEDPattern.rainbow(255, 255);
                case CUSTOM -> () -> LEDPattern.solid(Color.kBlack);
            };
        }
    }
}
