package frc.robot.subsystems.Drive;
import edu.wpi.first.wpilibj.motorcontrol.MotorController;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj.simulation.FlywheelSim;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.math.system.LinearSystem;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.units.measure.Time;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class Drive extends SubsystemBase {
  private SparkMax motor = new SparkMax(3, MotorType.kBrushless);
  private final FlywheelSim flywheel = new FlywheelSim(LinearSystemId.createFlywheelSystem(DCMotor.getNEO(1), 0.04, 06), null, null);
  double position = 0;


  public void motorSetVoltage(double speed) {
    motor.setVoltage(speed);


  }

  // Optional: stop method
  public void stop() {
    motor.setVoltage(0);
    
    
  }

  @Override
  public void periodic() {
    motor.update();
    // Called every 20ms
  }
}