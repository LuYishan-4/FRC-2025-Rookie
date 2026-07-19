// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.kinematics.DifferentialDriveKinematics;
import edu.wpi.first.math.numbers.N1;
import edu.wpi.first.math.numbers.N2;
import edu.wpi.first.math.numbers.N3;
import edu.wpi.first.math.util.Units;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;

import edu.wpi.first.math.Matrix;
import frc.lib.controller.TalonFX_Controller.TanlonConfig;
import frc.lib.controller.TalonFX_Controller.TanlonMotionConfig;
import frc.lib.controller.SPARKMAX_Controller.SparkConfig;
import edu.wpi.first.math.geometry.Rectangle2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide
 * numerical or boolean
 * constants. This class should not be used for any other purpose. All constants
 * should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>
 * It is advised to statically import this class (or one of its inner classes)
 * wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static final boolean TeleAngleUseCamera = true;

  public static final boolean AutoAngleUseCamera = true;

  public static final class DriveConstants {
    public static final int leftMasterID = 1;
    public static final int leftSlaveID = 2;
    public static final int rightMasterID = 3;
    public static final int rightSlaveID = 4;
    public static enum POSE {
      R1, R2, R3, R4, R5, R6, L1, L2, L3, L4, L5, L6, LGet, RGet
}

    public static final double kTrackWidth = 0.52; // 24 inch
    public static final double kWheelRadius = Units.inchesToMeters(6); // 6 inch wheel
    public static final double kGearRatio = 10.71;
    public static final double kDrivingMotorFreeSpeedRps = 5676 / 60;
    public static final double kWheelCircumference = Math.PI * kWheelRadius;
    public static final double kDriveWheelFreeSpeedRps = (kDrivingMotorFreeSpeedRps * kWheelCircumference) / kGearRatio;
    public static final double revkff = 1.0 / 473;
    public static final double ConversionFactor = kWheelCircumference / kGearRatio;
    public static SparkConfig left = new SparkConfig(0.01, 0, 0, 0, revkff,5.6,5.6, 1, -1);
    public static SparkConfig right = new SparkConfig(0.01, 0, 0, 0, revkff,5.6,5.6, 1, -1);
    public static final Matrix<N3, N1> stateStdDevs = VecBuilder.fill(0.01, 0.01, 0.01);
    public static final Matrix<N3, N1> visionStdDevs = VecBuilder.fill(-0.1, -0.1, -0.1);
    public static DifferentialDriveKinematics kinematics = new DifferentialDriveKinematics(kTrackWidth);
    public static final Matrix<N3, N1> ltvq = VecBuilder.fill(0.0625, 0.0625, .0625);
    public static final Matrix<N2, N1> ltvr = VecBuilder.fill(.5, 1);



  }

  public static final class elevatorConstants {
    public static final int leftMotorID = 51;
    public static final int rightMotorID = 52;
    public static final TanlonConfig pid0 = new TanlonConfig(1.5, 0, 0.12, 0, 0.015,
    0.0, 0.022);
    public static final TanlonConfig pid1 = new TanlonConfig(1.5, 0, 0.11, 0, 0.015,
    0.0, 0.022);
    public static final TanlonMotionConfig motion_config = new TanlonMotionConfig(12, -12,
    148, 200, 3800.0, 0.0, 0.0);
    public static final double zero = 0;

    public static final double one = 3300;

    public static final double two = 5200;

    public static final double three = 7650;
  }

  public static final class shooterConstants {
    public static final int shoooterID = 5;
    public static double speed = -0.3;
    public static double sspeed =0.3;
    public static double current_limit = 90;
  }

  public static final class ballholderConstants {
    public static final int ballholderID = 6;
    public static final int ballholderIDARM = 9;
    public static TanlonConfig pid0 = new TanlonConfig(1.6,     
    0,
    0.18,
    0, 0.015,
    0.0, 0.022);
    public static TanlonConfig pid1 = new TanlonConfig(1.5,     
    0,
    0.18,
    0, 0.012,
    0.0, 0.022);
    
    public static TanlonMotionConfig motion_config = new TanlonMotionConfig(
      12, -12,50, 240, 2300, 0.0, 0.0);

    public static TanlonConfig movepid = new TanlonConfig(2.4,     
    0,
    0.18,
    0.070,
    0.10,
    0.000,
    -0.45);
    public static double gearing = 10.2857;
   
    public static double off_set = 0;
    public static double speed = -0.3;
    public static double arm_up = 310;

    public static double arm_up2 = 280;
    public static double arm_up3 = 340;

    public static double arm_down = 450;
    public static double arm_down2 = 1000;
    public static double arm_down3 = 1200;
  }
  public static final class autopath{
    public static Pose2d  getcoral= new Pose2d(1.367, 7.192, Rotation2d.fromDegrees(-53.6));
    public static Pose2d second = new Pose2d(5.321, 5.144, Rotation2d.fromDegrees(-120)).plus(new Transform2d(-0.5, 0.0, new Rotation2d()));

    public static Pose2d third = new Pose2d(5.321, 5.144, Rotation2d.fromDegrees(-120)).plus(new Transform2d(0.01, 0.0, new Rotation2d()));
  


}
}




