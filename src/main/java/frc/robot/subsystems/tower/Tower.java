// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.tower;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Tower extends SubsystemBase {
    private final TowerIOInputsAutoLogged inputs;
    private TowerIO io;
    
    public Tower(TowerIO io){
        inputs = new TowerIOInputsAutoLogged();
        this.io = io;
    }

    public Command setIndexerVolts(double voltage){
        return this.run(() -> io.setIndexerVolts(voltage));
    }

    public Command setRollerVelocity(double velocity){
        return this.run(() -> io.setRollerVelocity(velocity));
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
    }
}
 