package frc.robot.subsystems.Climb;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.Timer;
import java.util.ArrayList;
import java.util.List;
import org.littletonrobotics.junction.Logger;

public class FeedForwardAutoTuner {

  private enum State {
    IDLE,
    FIND_KG,
    FIND_KV,
    FIND_KA,
    DONE
  }

  private State state = State.IDLE;
  private final Climb climb;

  // ================== TUNABLES ==================
  private static final double kG_RAMP_RATE = 0.09; // V/s
  private static final double MOTION_THRESHOLD = 0.02; // m/s
  private static final double KV_TEST_VOLTAGE = 5.0; // V
  private static final double MAX_VOLTAGE = 10.0;

  private static final double ACCEL_EPSILON = 0.05; // m/s^2
  private static final double KV_SAMPLE_TIME = 0.75; // seconds
  // ==============================================

  private double appliedVoltage = 0.0;
  private double kGVolts = 0.0;

  private double lastTime;
  private double lastVelocity;

  private double kvVelocitySum = 0.0;
  private double kvVoltageSum = 0.0;
  private int kvSamples = 0;
  private double kvStartTime = 0.0;

  private double startingHeight;

  public FeedForwardAutoTuner(Climb climb) {
    this.climb = climb;
  }

  public void setStartingHeight() {
    startingHeight = climb.getPosition();
  }

  public void start() {
    state = State.FIND_KA;
    appliedVoltage = 0.0;

    lastTime = Timer.getTimestamp();
    lastVelocity = 0.0;

    Logger.recordOutput("Climb/FFTuner/State", "FIND_KG");
  }

  public void update() {
    if (state == State.IDLE || state == State.DONE)
      return;

    double now = Timer.getTimestamp();
    double dt = now - lastTime;
    lastTime = now;

    double velocity = climb.getVelocityMetersPerSecond();
    double acceleration = (velocity - lastVelocity) / dt;
    lastVelocity = velocity;

    Logger.recordOutput("Climb/FFTuner/Velocity", velocity);
    Logger.recordOutput("Climb/FFTuner/Acceleration", acceleration);

    switch (state) {
      case FIND_KG -> findKg(velocity, dt);
      case FIND_KV -> findKv(velocity, acceleration, now);
      case FIND_KA -> findkA(velocity, acceleration, now);
      default -> {
      }
    }
  }

  // ================== kg ==================
  private void findKg(double velocity, double dt) {
    // appliedVoltage += kG_RAMP_RATE * dt;
    appliedVoltage = MathUtil.clamp(appliedVoltage, 0.0, MAX_VOLTAGE);

    climb.setVoltage(appliedVoltage);

    Logger.recordOutput("Climb/FFTuner/Voltage", appliedVoltage);

    // double startHeight =
    // ClimbConfig.ClimbSpecs.STARTING_HEIGHT.in(BaseUnits.DistanceUnit);

    if (climb.getPosition() > startingHeight /* +(1 * Math.pow(10, -30)) */) {
      appliedVoltage -= 0.01 * dt;

      if (climb.getPosition() < startingHeight) {
        kGVolts = appliedVoltage;
        Climb.kG.set(kGVolts);

        kvVelocitySum = 0.0;
        kvVoltageSum = 0.0;
        kvSamples = 0;
        kvStartTime = Timer.getTimestamp();

        state = State.FIND_KV;

        Logger.recordOutput("Climb/FFTuner/kG", kGVolts);
        Logger.recordOutput("Climb/FFTuner/State", "FIND_KV");
      }

    } else {
      appliedVoltage += kG_RAMP_RATE * dt;
    }
  }

  // ================== kV Auto-Tuner ==================
  private List<Double> kvVoltages = new ArrayList<>();
  private List<Double> kvVelocities = new ArrayList<>();

  // Voltages to test (choose safe voltages above static friction)
  private final double[] TEST_VOLTAGES = { 2, 4, 6, 8, 10 };
  private int currentStep = 0;

  private boolean sampling = false;
  private double sampleStartTime = 0.0;

  // Call this periodically
  private void findKv(double velocity, double acceleration, double now) {
    final double STEADY_ACCEL_THRESHOLD = 0.05; // rad/s² or m/s²
    final double STEADY_SAMPLE_TIME = 0.5; // seconds to consider steady

    // Check if all voltages have been tested
    if (currentStep >= TEST_VOLTAGES.length) {
      if (kvVoltages.size() < 2) {
        Logger.recordOutput("Climb/FFTuner/State", "NOT ENOUGH DATA");
        climb.setVoltage(0.0);
        state = State.DONE;
        return;
      }

      // Compute kV using linear regression (slope of V vs v)
      double meanV = kvVoltages.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
      double meanVel = kvVelocities.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);

      double numerator = 0.0;
      double denominator = 0.0;

      for (int i = 0; i < kvVoltages.size(); i++) {
        double vDiff = kvVelocities.get(i) - meanVel;
        double voltDiff = kvVoltages.get(i) - meanV;
        numerator += vDiff * voltDiff;
        denominator += vDiff * vDiff;
      }

      double kV = numerator / denominator; // slope = kV
      Climb.kV.set(kV);

      climb.setVoltage(0.0);
      state = State.DONE;

      Logger.recordOutput("Climb/FFTuner/kV", kV);
      Logger.recordOutput("Climb/FFTuner/State", "DONE");

      // Clear for next run if needed
      kvVoltages.clear();
      kvVelocities.clear();
      currentStep = 0;
      return;
    }

    // Apply current test voltage
    double targetVoltage = TEST_VOLTAGES[currentStep];
    climb.setVoltage(targetVoltage);
    Logger.recordOutput("Climb/FFTuner/Voltage", targetVoltage);

    // Start sampling when acceleration is low (steady-state)
    if (!sampling && Math.abs(acceleration) < STEADY_ACCEL_THRESHOLD) {
      sampling = true;
      sampleStartTime = now;
    }

    // Record velocity after steady-state time
    if (sampling && now - sampleStartTime >= STEADY_SAMPLE_TIME) {
      kvVoltages.add(targetVoltage);
      kvVelocities.add(velocity);

      currentStep++; // move to next voltage
      sampling = false; // reset sampling for next step
    }
  }

  // Call this periodically in robot code
  // Inputs: current velocity (m/s), current applied voltage, current time (s)
  private List<Double> aValues = new ArrayList<>();
  private List<Double> residualVoltages = new ArrayList<>();

  private double lV = 0.0;
  private double lT = 0.0;
  private boolean tuningKA = false;

  // Call this periodically in your robot code
  private void findkA(double velocity, double appliedVoltage, double now) {
    final double MIN_ACCELERATION = 0.01; // minimum meaningful acceleration
    final double SAMPLE_INTERVAL = 0.02; // seconds

    // Initialize on first call
    if (!tuningKA) {
      lV = velocity;
      lT = now;
      tuningKA = true;
      Logger.recordOutput("Climb/FFTuner/State", "TUNING");
      return;
    }

    double dt = now - lastTime;
    if (dt < SAMPLE_INTERVAL)
      return; // wait until next sample

    // Compute acceleration
    double acceleration = (velocity - lastVelocity) / dt;

    // Only sample when acceleration is significant
    if (Math.abs(acceleration) >= MIN_ACCELERATION) {
      // Compute residual voltage after removing kG and kV
      double residual = appliedVoltage - Climb.kG.get() - Climb.kV.get() * velocity;

      // Collect samples
      aValues.add(acceleration);
      residualVoltages.add(residual);
    }

    lV = velocity;
    lT = now;

    // Check if we have enough samples to compute kA
    if (aValues.size() >= 20) { // adjust minimum sample count as needed
      // Linear regression to calculate slope = kA
      double meanA = aValues.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
      double meanResidual = residualVoltages.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);

      double numerator = 0.0;
      double denominator = 0.0;

      for (int i = 0; i < aValues.size(); i++) {
        double aDiff = aValues.get(i) - meanA;
        double resDiff = residualVoltages.get(i) - meanResidual;
        numerator += resDiff * aDiff;
        denominator += aDiff * aDiff;
      }

      double kA = numerator / denominator;
      Climb.kA.set(kA);

      Logger.recordOutput("Climb/FFTuner/kA", kA);
      Logger.recordOutput("Climb/FFTuner/State", "DONE");

      // Reset for next run
      aValues.clear();
      residualVoltages.clear();
      tuningKA = false;
    }
  }

  public boolean isFinished() {
    return state == State.DONE;
  }
}
