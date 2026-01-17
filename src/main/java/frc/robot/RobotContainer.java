// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.Constants.ShooterConstants;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.DriveIOTalonSRX;
import frc.robot.subsystems.indexer.Indexer;
import frc.robot.subsystems.indexer.IndexerIOSparkMax;
import frc.robot.subsystems.shooter.Shooter;
import frc.robot.subsystems.shooter.ShooterIOSparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class RobotContainer {
  private final CommandXboxController controller;
  
  private final Drive drive;
  private final Indexer indexer;
  private final Shooter shooter;

  public RobotContainer() {
    controller = new CommandXboxController(OperatorConstants.kDriverControllerPort);

    indexer = new Indexer(new IndexerIOSparkMax());
    shooter = new Shooter(new ShooterIOSparkMax());
    drive = new Drive(new DriveIOTalonSRX());

    configureBindings();
  }

  private void configureBindings() {
    controller.leftTrigger().whileTrue(shooter.setVelocity(ShooterConstants.velocityRPM).alongWith(indexer.setVolts(1.0)));
    controller.rightTrigger().whileTrue(shooter.setVelocity(ShooterConstants.velocityRPM));

    drive.arcadeDrive(controller.getLeftX(), controller.getLeftY());
  }

  public Command getAutonomousCommand() {
      return null;
  }
}