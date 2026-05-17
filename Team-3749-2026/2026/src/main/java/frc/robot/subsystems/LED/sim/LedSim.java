package frc.robot.subsystems.LED.sim;

import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.LEDPattern;
import frc.robot.config.LEDConfig;
import frc.robot.subsystems.LED.LEDIO;
import java.util.Arrays;

/** Simulation LED: tracks LED state for logging without hardware IO. */
public class LedSim implements LEDIO {
    private final AddressableLEDBuffer patternBuffer;
    private final byte[] pendingFrame;
    private final byte[] appliedFrame;

    public LedSim() {
        this.patternBuffer = new AddressableLEDBuffer(LEDConfig.LED_COUNT);
        this.pendingFrame = new byte[LEDConfig.LED_COUNT * 3];
        this.appliedFrame = new byte[LEDConfig.LED_COUNT * 3];
        Arrays.fill(appliedFrame, (byte) -1);
    }

    @Override
    public void setPattern(LEDPattern pattern, int pin) {
        // pin is ignored in sim
        pattern.applyTo(patternBuffer);

        for (int i = 0; i < LEDConfig.LED_COUNT; i++) {
            int base = i * 3;
            pendingFrame[base] = (byte) patternBuffer.getRed(i);
            pendingFrame[base + 1] = (byte) patternBuffer.getGreen(i);
            pendingFrame[base + 2] = (byte) patternBuffer.getBlue(i);
        }
    }

    @Override
    public void applyPattern(int pin) {
        // pin is ignored in sim
        if (Arrays.equals(pendingFrame, appliedFrame)) {
            return;
        }

        System.arraycopy(pendingFrame, 0, appliedFrame, 0, appliedFrame.length);
    }

    @Override
    public void stop() {
        Arrays.fill(pendingFrame, (byte) 0);
        Arrays.fill(appliedFrame, (byte) -1);
        applyPattern(0);
    }

    @Override
    public boolean isConnected() {
        return true;
    }
}