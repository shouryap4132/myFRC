package frc.robot.subsystems.myelevator;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import frc.robot.subsystems.myelevator.ElevatorConstants.ElevatorStates;
import frc.robot.utils.MiscConstants.MotorControllerConstants;
import frc.robot.utils.OptixSpark;
import frc.robot.utils.UtilityFunctions;

public class Myelevator {

    private final OptixSpark backMotor =
            new OptixSpark(ElevatorConstants.ElevatorSpecs.motorIds[0],
                    OptixSpark.Type.SPARKMAX);

    private final OptixSpark frontMotor =
            new OptixSpark(ElevatorConstants.ElevatorSpecs.motorIds[1],
                    OptixSpark.Type.SPARKMAX);

    private ElevatorStates state = ElevatorStates.STOW;

    private final ProfiledPIDController pid;
    private final ElevatorFeedforward feedforward;

    public Myelevator() {

        backMotor.setPositionConversionFactor(
                2 * Math.PI * 2
                        * ElevatorConstants.ElevatorSpecs.drumRadiusMeters
                        / ElevatorConstants.ElevatorSpecs.gearing
        );

        backMotor.setVelocityConversionFactor(
                2 * Math.PI * 2
                        * ElevatorConstants.ElevatorSpecs.drumRadiusMeters
                        / (60.0 * ElevatorConstants.ElevatorSpecs.gearing)
        );

        backMotor.setCurrentLimit(
                MotorControllerConstants.standardStallLimit,
                MotorControllerConstants.standardFreeLimit
        );

        backMotor.setInverted(ElevatorConstants.ElevatorSpecs.motorInverted[0]);
        backMotor.setBrakeMode(true);
        backMotor.applyConfig();

        frontMotor.applyConfig(backMotor.getConfig());
        frontMotor.setInverted(ElevatorConstants.ElevatorSpecs.motorInverted[1]);
        frontMotor.applyConfig();

        pid = new ProfiledPIDController(
                ElevatorConstants.ElevatorControl.kP.get(),
                ElevatorConstants.ElevatorControl.kI.get(),
                ElevatorConstants.ElevatorControl.kD.get(),
                new TrapezoidProfile.Constraints(
                        ElevatorConstants.ElevatorControl.maxVelocity.get(),
                        ElevatorConstants.ElevatorControl.maxAcceleration.get()
                )
        );

        feedforward = new ElevatorFeedforward(
                ElevatorConstants.ElevatorControl.kS.get(),
                ElevatorConstants.ElevatorControl.kG.get(),
                ElevatorConstants.ElevatorControl.kV.get(),
                ElevatorConstants.ElevatorControl.kA.get()
        );

        pid.reset(getPositionMeters());
        setState(ElevatorStates.STOW);
    }

    public void setState(ElevatorStates newState) {
        state = newState;

        if (state == ElevatorStates.STOP) {
            stop();
        } else {
            pid.setGoal(state.heightMeters);
        }
    }

    public ElevatorStates getState() {
        return state;
    }

    public boolean atGoal() {
        return Math.abs(getPositionMeters() - state.heightMeters)
                < ElevatorConstants.stateMarginOfError;
    }

    public double getPositionMeters() {
        return (backMotor.getPosition() + frontMotor.getPosition()) / 2.0;
    }

    public double getVelocityMetersPerSecond() {
        return (backMotor.getVelocity() + frontMotor.getVelocity()) / 2.0;
    }

    public void stop() {
        setVoltage(0.0);
    }

    public void periodic() {
        if (state == ElevatorStates.STOP) {
            stop();
            return;
        }

        var setpoint = pid.getSetpoint();

        double pidOutput = pid.calculate(getPositionMeters());
        double ffOutput = feedforward.calculate(setpoint.velocity);

        setVoltage(pidOutput + ffOutput);
    }

    private void setVoltage(double volts) {
        double v = MathUtil.clamp(volts, -12.0, 12.0);
        v = UtilityFunctions.applyDeadband(v, MotorControllerConstants.deadbandVoltage);
        backMotor.setVoltage(v);
        frontMotor.setVoltage(v);
    }
}
