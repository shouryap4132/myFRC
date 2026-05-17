package frc.robot.subsystems.LED.real;

import edu.wpi.first.wpilibj.I2C;
import edu.wpi.first.wpilibj.LEDReader;
import edu.wpi.first.wpilibj.LEDWriter;
import edu.wpi.first.wpilibj.util.Color;

public class ArduinoLEDRW implements LEDReader, LEDWriter {

    private final int length;
    private final byte[] buffer;
    private final I2C i2c;

    public ArduinoLEDRW(int i2cAddress, int length) {
        this.length = length;
        this.buffer = new byte[length * 3];
        this.i2c = new I2C(I2C.Port.kOnboard, i2cAddress);
    }

    public void setRGB(int index, int r, int g, int b) {
        int i = index * 3;
        buffer[i] = (byte) r;
        buffer[i + 1] = (byte) g;
        buffer[i + 2] = (byte) b;
    }

    public void fillRGB(int r, int g, int b) {
        for (int i = 0; i < length; i++) {
            setRGB(i, r, g, b);
        }
    }

    public void fillRGB(Color color) {
        fillRGB((int) (color.red * 255.0), (int) (color.green * 255.0), (int) (color.blue * 255.0));
    }

    public static int[] hsvToRgb(int h, int s, int v) {
        float hf = h / 180.0f * 360f;
        float sf = s / 255f;
        float vf = v / 255f;

        int i = (int) (hf / 60f) % 6;
        float f = (hf / 60f) - i;
        float p = vf * (1 - sf);
        float q = vf * (1 - f * sf);
        float t = vf * (1 - (1 - f) * sf);

        float r = 0, g = 0, b = 0;
        switch (i) {
            case 0: r = vf; g = t;  b = p;  break;
            case 1: r = q;  g = vf; b = p;  break;
            case 2: r = p;  g = vf; b = t;  break;
            case 3: r = p;  g = q;  b = vf; break;
            case 4: r = t;  g = p;  b = vf; break;
            case 5: r = vf; g = p;  b = q;  break;
        }

        return new int[] {
            (int) (r * 255.0),
            (int) (g * 255.0),
            (int) (b * 255.0)
        };
    }

   
    public void write(int arduinoPin) {
        for (int i = 0; i < buffer.length; i += 30) {
            int size = Math.min(30, buffer.length - i);
            byte[] chunk = new byte[size + 2]; // +2 for pin and offset
            chunk[0] = (byte) arduinoPin;
            chunk[1] = (byte) i;
            System.arraycopy(buffer, i, chunk, 2, size);
            i2c.writeBulk(chunk);
        }
    }

    @Override
    public int getLength() {
        return length;
    }

    @Override
    public int getRed(int index) {
        return buffer[index * 3] & 0xFF;
    }

    @Override
    public int getGreen(int index) {
        return buffer[index * 3 + 1] & 0xFF;
    }

    @Override
    public int getBlue(int index) {
        return buffer[index * 3 + 2] & 0xFF;
    }
}