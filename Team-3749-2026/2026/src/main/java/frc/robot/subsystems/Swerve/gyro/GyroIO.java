package frc.robot.subsystems.Swerve.gyro;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.units.measure.*;
import org.littletonrobotics.junction.AutoLog;

/** IO interface for gyroscopes */
public interface GyroIO {
  @AutoLog
  public class GyroData {
    public Angle yaw = Radians.of(0);
    public double lastUpdateS = 0.0;
  }

  public void updateData();

  public void reset(Angle rotation);
}
