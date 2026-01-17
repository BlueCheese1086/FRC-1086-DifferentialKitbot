// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.util.Units;
import frc.robot.Constants;
import frc.robot.Constants.ShooterConstants;
import frc.robot.RobotMap.Shooter;
import frc.robot.util.LoggedTunableNumber;

/** Add your docs here. */
public class ShooterIOSparkMax implements ShooterIO {
    private SparkMax motor;
    private SparkMaxConfig config;
    private SparkClosedLoopController controller;
    private RelativeEncoder encoder;

    private LoggedTunableNumber kV;
    private LoggedTunableNumber kA;
    private LoggedTunableNumber kP;
    private LoggedTunableNumber kI;
    private LoggedTunableNumber kD;

    public ShooterIOSparkMax() {
        motor = new SparkMax(Shooter.motor, MotorType.kBrushless);
        controller = motor.getClosedLoopController();
        encoder = motor.getEncoder();

        kV = new LoggedTunableNumber("/tuning/tower/kV", ShooterConstants.kV);
        kA = new LoggedTunableNumber("/tuning/tower/kA", ShooterConstants.kA);
        kP = new LoggedTunableNumber("/tuning/tower/kP", ShooterConstants.kP);
        kI = new LoggedTunableNumber("/tuning/tower/kI", ShooterConstants.kI);
        kD = new LoggedTunableNumber("/tuning/tower/kD", ShooterConstants.kD);

        config = new SparkMaxConfig();
        config.inverted(true);
        config.voltageCompensation(12.0);
        config.smartCurrentLimit(Constants.motorCurrentLimit);

        configPID();

        motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    public void configPID() {
        config.closedLoop.feedForward.kV(kV.getAsDouble()).kA(kA.getAsDouble());
        config.closedLoop.pid(kP.getAsDouble(), kI.getAsDouble(), kD.getAsDouble());
    }

    @Override
    public void setVelocity(double velocity) {
        controller.setSetpoint(velocity, ControlType.kVelocity);
    }

    @Override
    public void updateInputs(ShooterIOInputs inputs) {
        inputs.outputVolts = motor.getBusVoltage() * motor.getAppliedOutput();
        inputs.velocityRadiansPerSecond = Units.rotationsPerMinuteToRadiansPerSecond(encoder.getVelocity());
        inputs.positionRadians = Units.rotationsToRadians(encoder.getPosition());
        inputs.currentAmps = motor.getOutputCurrent();

        if (
            kV.hasChanged(hashCode()) ||
            kA.hasChanged(hashCode()) ||
            kP.hasChanged(hashCode()) ||
            kI.hasChanged(hashCode()) ||
            kD.hasChanged(hashCode())
        ) {
            configPID();
        }
    }
}