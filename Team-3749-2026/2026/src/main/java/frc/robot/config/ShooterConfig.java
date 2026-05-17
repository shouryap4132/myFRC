package frc.robot.config;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.units.measure.*;

public class ShooterConfig {
  public static class ShooterSpecs {
    public static final Translation3d SHOOTER_OFFSET = new Translation3d(
        Inches.of(12.5),
        Inches.of(0),
        Inches.of(0));

    public static final Angle HOOD_ANGLE = Degrees.of(34);

    public static final boolean SIMULATE_GRAVITY = true;
    public static final boolean IS_INVERTED = false;
  }
}
