// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.Constants.TowerConstants;
import frc.robot.subsystems.tower.TowerIOSparkMax;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.DriveIOTalonSRX;
import frc.robot.subsystems.tower.Tower;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class RobotContainer {
  private final CommandXboxController controller;
  
  private final Tower tower;
  private final Drive drive;

  public RobotContainer() {
    controller = new CommandXboxController(OperatorConstants.kDriverControllerPort);

    tower = new Tower(new TowerIOSparkMax());
    drive = new Drive(new DriveIOTalonSRX());

    configureBindings();
  }

  private void configureBindings() {
    controller.leftTrigger().whileTrue(tower.setRollerVelocity(TowerConstants.rollerVelocityRPM).alongWith(tower.setIndexerVolts(1.0)));
    controller.rightTrigger().whileTrue(tower.setRollerVelocity(TowerConstants.rollerVelocityRPM));

    drive.arcadeDrive(controller.getLeftX(), controller.getLeftY());
  }

  public Command getAutonomousCommand() {
      return null;
  }
}