package frc.robot.subsystems.Swerve.gyro;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.units.measure.*;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Robot;
import frc.robot.config.RobotConfig;
import frc.robot.subsystems.Swerve.gyro.GyroDataAutoLogged;

/**
 * Simulation implementation for a gyroscope.
 *
 * @author Noah Simon
 */
public class GyroSim implements GyroIO {
  private Rotation2d yaw = new Rotation2d(0);

  private final GyroDataAutoLogged data;

  public GyroSim(GyroDataAutoLogged moduleData) {
    data = moduleData;
  }

  @Override
  public void updateData() {
    double deltaT = RobotConfig.General.SUBSYSTEM_LOOP_TIME_S;

    double angleDiffRad = Robot.swerve.getChassisSpeeds().omegaRadiansPerSecond * deltaT;
    yaw = yaw.plus(Rotation2d.fromRadians(angleDiffRad));

    data.yaw = yaw.getMeasure();
    data.lastUpdateS = Timer.getTimestamp();
  }

  @Override
  public void reset(Angle yaw) {
    data.yaw = Degrees.of(0);
  }
}
