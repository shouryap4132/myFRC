package frc.robot.subsystems.LED;

import edu.wpi.first.wpilibj.LEDPattern;

/** LED IO abstraction for real hardware and simulation. */
public interface LEDIO {
    void setPattern(LEDPattern pattern, int pin);

    void applyPattern(int pin);

    void stop();

    boolean isConnected();
}