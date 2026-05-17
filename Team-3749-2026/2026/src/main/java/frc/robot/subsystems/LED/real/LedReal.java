package frc.robot.subsystems.LED.real;

import edu.wpi.first.wpilibj.LEDPattern;
import frc.robot.config.LEDConfig;
import frc.robot.subsystems.LED.LEDIO;
import java.util.Arrays;
import org.littletonrobotics.junction.Logger;

/** Hardware LED using Arduino I2C RGB writer. */
public class LedReal implements LEDIO {
    private final ArduinoLEDRW arduinoRW;
    private final byte[] appliedFrame;

    private LEDPattern pattern = LEDPattern.kOff;
    private int currentPin = 0;

    private boolean connected = false;

    public LedReal() {
        this.arduinoRW = new ArduinoLEDRW(LEDConfig.I2C_ADDRESS, LEDConfig.LED_COUNT);
        this.appliedFrame = new byte[LEDConfig.LED_COUNT * 3];

        Arrays.fill(appliedFrame, (byte) -1);

        Logger.recordOutput("LED/Init", "ok");
    }

    @Override
    public void setPattern(LEDPattern pattern, int pin) {
        this.pattern = pattern;
        this.currentPin = pin;
    }

    @Override
    public void applyPattern(int pin) {
        try {
            pattern.applyTo(arduinoRW);

            boolean changed = false;
            for (int i = 0; i < LEDConfig.LED_COUNT; i++) {
                int base = i * 3;
                byte red = (byte) arduinoRW.getRed(i);
                byte green = (byte) arduinoRW.getGreen(i);
                byte blue = (byte) arduinoRW.getBlue(i);

                if (appliedFrame[base] != red
                        || appliedFrame[base + 1] != green
                        || appliedFrame[base + 2] != blue) {
                    changed = true;
                    break;
                }
            }

            if (!changed) {
                connected = true;
                return;
            }

            arduinoRW.write(pin);

            for (int i = 0; i < LEDConfig.LED_COUNT; i++) {
                int base = i * 3;
                appliedFrame[base] = (byte) arduinoRW.getRed(i);
                appliedFrame[base + 1] = (byte) arduinoRW.getGreen(i);
                appliedFrame[base + 2] = (byte) arduinoRW.getBlue(i);
            }

            connected = true;
        } catch (Throwable t) {
            connected = false;
            Logger.recordOutput("LED/Errors/Write", t.getMessage());
        }
    }

    @Override
    public void stop() {
        pattern = LEDPattern.kOff;
        Arrays.fill(appliedFrame, (byte) -1);
        applyPattern(currentPin);
    }

    @Override
    public boolean isConnected() {
        return connected;
    }
}