// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.tower;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.math.util.Units;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;

import frc.robot.Constants.TowerConstants;
import frc.robot.RobotMap.Tower;
import frc.robot.util.LoggedTunableNumber;

public class TowerIOSparkMax implements TowerIO {
    private SparkMax indexer;
    private SparkMaxConfig indexerConfig;

    private SparkMax roller;
    private SparkMaxConfig rollerConfig;
    private SparkClosedLoopController rollerController;
    private RelativeEncoder rollerEncoder;

    private LoggedTunableNumber kV;
    private LoggedTunableNumber kA;
    private LoggedTunableNumber kP;
    private LoggedTunableNumber kI;
    private LoggedTunableNumber kD;

    public TowerIOSparkMax() {
        indexer = new SparkMax(Tower.indexer, MotorType.kBrushless);
        indexerConfig = new SparkMaxConfig();
        indexerConfig.inverted(true);
        indexerConfig.smartCurrentLimit(TowerConstants.motorCurrentLimit);
        indexer.configure(indexerConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

        roller = new SparkMax(Tower.roller, MotorType.kBrushless);
        rollerController = roller.getClosedLoopController();
        rollerEncoder = roller.getEncoder();

        kV = new LoggedTunableNumber("/tuning/tower/kV", TowerConstants.kV);
        kA = new LoggedTunableNumber("/tuning/tower/kA", TowerConstants.kA);
        kP = new LoggedTunableNumber("/tuning/tower/kP", TowerConstants.kP);
        kI = new LoggedTunableNumber("/tuning/tower/kI", TowerConstants.kI);
        kD = new LoggedTunableNumber("/tuning/tower/kD", TowerConstants.kD);

        rollerConfig = new SparkMaxConfig();
        rollerConfig.inverted(true);
        rollerConfig.voltageCompensation(12.0);
        rollerConfig.smartCurrentLimit(TowerConstants.motorCurrentLimit);

        configPID();

        roller.configure(rollerConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    public void configPID() {
        rollerConfig.closedLoop.feedForward.kV(kV.getAsDouble()).kA(kA.getAsDouble());
        rollerConfig.closedLoop.pid(kP.getAsDouble(), kI.getAsDouble(), kD.getAsDouble());
    }

    @Override
    public void setIndexerVolts(double voltage) {
        indexer.set(voltage);
    }

    @Override
    public void setRollerVelocity(double velocity) {
        rollerController.setSetpoint(velocity, ControlType.kVelocity);
    }

    @Override
    public void updateInputs(TowerIOInputs inputs) {
        inputs.outputVolts = roller.getBusVoltage() * roller.getAppliedOutput();
        inputs.velocityRadiansPerSecond = Units.rotationsPerMinuteToRadiansPerSecond(rollerEncoder.getVelocity());
        inputs.positionRadians = Units.rotationsToRadians(rollerEncoder.getPosition());
        inputs.currentAmps = roller.getOutputCurrent();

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