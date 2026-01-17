// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import org.littletonrobotics.junction.AutoLog;

/** Add your docs here. */
public interface ShooterIO {
    @AutoLog
    public class ShooterIOInputs {
        public double outputVolts = 0.0;
        public double velocityRadiansPerSecond = 0.0;
        public double positionRadians = 0.0;
        public double currentAmps = 0.0;
    }

    public abstract void setVelocity(double velocity);
    public abstract void updateInputs(ShooterIOInputs inputs);
}
