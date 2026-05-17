package frc.robot.subsystems.Roller;

import static edu.wpi.first.units.Units.*;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.units.measure.*;
import org.littletonrobotics.junction.AutoLog;

/**
 * IO for roller subsystem
 *
 * @author Anish Gupta
 * @author Rigved Gaddam
 * @author Seonyoo Pak
 */
public interface RollerIO {
  @AutoLog
  public static class RollerData {
    public int numMotors = 1;
    public Angle position = Degrees.of(0);
    public AngularVelocity velocity = RadiansPerSecond.of(0.0);
    public AngularAcceleration accel = RadiansPerSecondPerSecond.of(0.0);
    public double[] appliedVolts = new double[numMotors];
    public double[] currentAmps = new double[numMotors];
  }

  public void updateData();

  public void setVoltage(double rollerVolts);

  public void setMotorIdleMode(IdleMode idleMode);
}
