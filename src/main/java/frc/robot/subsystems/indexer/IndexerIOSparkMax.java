// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.indexer;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import frc.robot.Constants;
import frc.robot.RobotMap.Indexer;

/** Add your docs here. */
public class IndexerIOSparkMax implements IndexerIO {
    private SparkMax motor;
    private SparkMaxConfig config;

    public IndexerIOSparkMax() {
        motor = new SparkMax(Indexer.motor, MotorType.kBrushless);
        config = new SparkMaxConfig();
        config.inverted(true);
        config.smartCurrentLimit(Constants.motorCurrentLimit);
        motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    @Override
    public void setVolts(double volts) {
        motor.set(volts);
    }
}
