package frc.robot.subsystems.drive;


import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import frc.robot.RobotMap.Drive;;

public class DriveIOTalonSRX implements DriveIO {
    TalonSRX backLeft;
    TalonSRX backRight;
    TalonSRX frontLeft;
    TalonSRX frontRight;

    public DriveIOTalonSRX() {
        frontLeft = new TalonSRX(Drive.frontLeft);
        frontRight = new TalonSRX(Drive.frontRight);
        backLeft = new TalonSRX(Drive.backLeft);
        backRight = new TalonSRX(Drive.backRight);

        frontLeft.setInverted(false);
        frontLeft.setNeutralMode(NeutralMode.Coast);

        frontRight.setInverted(false);
        frontRight.setNeutralMode(NeutralMode.Coast);

        backLeft.setInverted(true);
        backLeft.setNeutralMode(NeutralMode.Coast);
        backLeft.follow(frontLeft);

        backRight.setInverted(true);
        backRight.setNeutralMode(NeutralMode.Coast);
        backRight.follow(frontRight);
    }

    @Override
    public void updateInputs(DrivetrainIOInputs inputs) {
        inputs.leftOutputVolts = frontLeft.getMotorOutputVoltage();
        inputs.rightOutputVolts = frontRight.getMotorOutputVoltage();
    }

    @Override
    public void arcadeDrive(double left, double right) {
        frontLeft.set(ControlMode.PercentOutput, left);
        frontRight.set(ControlMode.PercentOutput, right);
    }
}
