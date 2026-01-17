// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.util.Units;

public final class Constants {
  public static final boolean tuningMode = true;

  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class TowerConstants {
    public static final int motorCurrentLimit = 60;

    public static final double rollerVelocityRPM = 1000.0;

    public static final double kV = 1.0;
    public static final double kA = 1.0;
    public static final double kP = 1.0;
    public static final double kI = 0.0;
    public static final double kD = 0.0;
  }

  public static class DriveConstants{
    public static final double gearing = 0;
    public static final double maxRPM = 0;

    public static final double m_RobotWidth = Units.inchesToMeters(26.5);

    public static final double maxSpeed = 0;
  }
}
