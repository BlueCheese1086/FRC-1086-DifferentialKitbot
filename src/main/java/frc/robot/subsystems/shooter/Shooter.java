// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
  private final ShooterIOInputsAutoLogged inputs;
  private ShooterIO io;

  public Shooter(ShooterIO io) {
    inputs = new ShooterIOInputsAutoLogged();
    this.io = io;
  }

  public Command setVelocity(double velocity) {
    return this.run(() -> io.setVelocity(velocity));
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
  }
}
