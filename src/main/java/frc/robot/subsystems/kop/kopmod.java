package frc.robot.subsystems.kop;


import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.DifferentialDriveWheelSpeeds;
import edu.wpi.first.math.VecBuilder;
import com.pathplanner.lib.auto.AutoBuilder;

import com.pathplanner.lib.config.RobotConfig;

import com.pathplanner.lib.util.PathPlannerLogging;

import edu.wpi.first.wpilibj.DriverStation;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;

import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;
import com.pathplanner.lib.controllers.PPLTVController;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import com.studica.frc.AHRS;


import com.studica.frc.AHRS.NavXComType;


import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;


import frc.lib.controller.SPARKMAX_Controller;

import frc.robot.subsystems.vision.vision;

public class kopmod extends SubsystemBase {
  private SPARKMAX_Controller leftMaster;
  private SPARKMAX_Controller rightMaster;
  private SPARKMAX_Controller leftSlave;
  private SPARKMAX_Controller rightSlave;

  private DifferentialDrive m_drive;

  private AHRS ahrs = new AHRS(NavXComType.kMXP_SPI);
  public RobotConfig config;
  private PoseEstimator k_PoseEstimator;
  private Field2d field = new Field2d();
  private vision k_VirtualPose;
  private double leftOutput;
  private double rightOutput;
  public static final double ks =  0.12803;
  public static final double Kv = 0.22439;
  

  public kopmod(PoseEstimator k_PoseEstimator, vision k_VirtualPose) {
    this.k_PoseEstimator = k_PoseEstimator;
    this.k_VirtualPose = k_VirtualPose;
    k_VirtualPose.setPoseEstimator(k_PoseEstimator);

    leftMaster = new SPARKMAX_Controller()
        .with_ID(DriveConstants.leftMasterID)
        .with_MotorType(MotorType.kBrushless)
        .with_IdleMode(IdleMode.kBrake)
        .with_is_inverted(false)
        .positonFactor(DriveConstants.ConversionFactor)
        .velocityFactor(DriveConstants.ConversionFactor / 60)
        .with_PIDconfig(
            DriveConstants.left)
        .build();

    leftSlave = new SPARKMAX_Controller()
        .with_ID(DriveConstants.leftSlaveID)
        .with_MotorType(MotorType.kBrushless)
        .with_IdleMode(IdleMode.kBrake)
        .follow(DriveConstants.leftMasterID)
        .positonFactor(DriveConstants.ConversionFactor)
        .velocityFactor(DriveConstants.ConversionFactor / 60)
        .with_is_inverted(false)
        .with_PIDconfig(
            DriveConstants.left)
        .build();
    rightMaster = new SPARKMAX_Controller()
        .with_ID(DriveConstants.rightMasterID)
        .with_MotorType(MotorType.kBrushless)
        .with_IdleMode(IdleMode.kBrake)
        .with_is_inverted(true)
        .positonFactor(DriveConstants.ConversionFactor)
        .velocityFactor(DriveConstants.ConversionFactor / 60)
        .with_PIDconfig(
            DriveConstants.right)
        .build();
    rightSlave = new SPARKMAX_Controller()
        .with_ID(DriveConstants.rightSlaveID)
        .with_MotorType(MotorType.kBrushless)
        .with_IdleMode(IdleMode.kBrake)
        .follow(DriveConstants.rightMasterID)
        .with_is_inverted(true)
        .positonFactor(DriveConstants.ConversionFactor)
        .velocityFactor(DriveConstants.ConversionFactor / 60)
        .with_PIDconfig(
            DriveConstants.right)
        .build();

    m_drive = new DifferentialDrive(leftMaster.returnm(), rightMaster.returnm());
    reset();
  
 

    try {
      config = RobotConfig.fromGUISettings();
    } catch (Exception e) {
      // Handle exception as needed
      e.printStackTrace();
    }
   

    AutoBuilder.configure(

        this::getPose, // Robot pose supplier
        this::resetPose, // Method to reset odometry (will be called if your auto has a starting pose)
        this::getRobotRelativeSpeeds, // ChassisSpeeds supplier. MUST BE ROBOT RELATIVE
        (speeds, feedforwards) -> drivepath(speeds), // Method that will drive the robot given ROBOT RELATIVE
                                                    // ChassisSpeeds. Also optionally outputs individual
                                                    // module feedforwards
        new PPLTVController(VecBuilder.fill(0.34, 0.34, .325), //qX qY, qθ,Like kP — how aggressively it corrects error
        VecBuilder.fill(1, 1),0.02), // PPLTVController is the built in path following controller for differential
                                   // drive trains
        config, // The robot configuration
        () -> {
          // Boolean supplier that controls when the path will be mirrored for the red
          // alliance
          // This will flip the path being followed to the red side of the field.
          // THE ORIGIN WILL REMAIN ON THE BLUE SIDE

          var alliance = DriverStation.getAlliance();
          if (alliance.isPresent()) {
            return DriverStation.Alliance.Red == alliance.get();
          }
          return false;
        },
        this // Reference to this subsystem to set requirements
    );
    PathPlannerLogging.setLogActivePathCallback((poses) -> field.getObject("path").setPoses(poses));

  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run


    SmartDashboard.putNumber("leftds", leftMaster.getPosition());
    SmartDashboard.putNumber("rightds", rightMaster.getPosition());
    SmartDashboard.putNumber("lefts", leftMaster.getVelocity());
    SmartDashboard.putNumber("rights", rightMaster.getVelocity());
    SmartDashboard.putNumber("gyro", ahrs.getRotation2d().getDegrees());
   
    SmartDashboard.putNumber("leftOutput", leftOutput);
    /* 
    SmartDashboard.putNumber("rightOutput", rightOutput);
    Twist2d twist =
          DriveConstants.kinematics.toTwist2d(
            leftMaster.getPosition() - lastLeftPositionMeters,
              rightMaster.getPosition() - lastRightPositionMeters);
       gryo.plus(new Rotation2d(twist.dtheta));
      lastLeftPositionMeters = leftMaster.getPosition();
      lastRightPositionMeters = rightMaster.getPosition();
      */
      PoseUpdate();

  }

  public void drive(double fwd, double rot) {
    m_drive.arcadeDrive(fwd, rot);
    
  }


  public void resetPose(Pose2d newPose) {
    //ahrs.reset();
    //reset();
    k_PoseEstimator.kposeEstimator.resetPosition(
      Rotation2d.fromDegrees(-ahrs.getAngle()),
        leftMaster.getPosition(),
        rightMaster.getPosition(),
        newPose);
  }

/* */
  public Pose2d getPose() {
    return k_PoseEstimator.kposeEstimator.getEstimatedPosition();
  }
  public void reset() {
    leftMaster.setPosition(0);
    rightMaster.setPosition(0);
    ahrs.reset();
  }


  public ChassisSpeeds getRobotRelativeSpeeds() {
     
    double leftSpeed = leftMaster.getVelocity();
    double rightSpeed = rightMaster.getVelocity();
    var wheelSpeeds = new DifferentialDriveWheelSpeeds(
        leftSpeed,
        rightSpeed);
    return DriveConstants.kinematics.toChassisSpeeds(wheelSpeeds);
  }


  public void PoseUpdate() {
     

    k_PoseEstimator.update(Rotation2d.fromDegrees(-ahrs.getAngle()), leftMaster.getPosition(), rightMaster.getPosition());

    field.setRobotPose(getPose());
  }
  public void setVelocity(
    double leftRadPerSec, double rightRadPerSec, double leftFFVolts, double rightFFVolts) {
      m_drive.feed();
  leftMaster.setVelocityControl(
      leftRadPerSec,leftFFVolts);
  rightMaster.setVelocityControl(
      rightRadPerSec,rightFFVolts);
}
  public void drivepath(ChassisSpeeds speeds) {
    var wheelSpeeds = DriveConstants.kinematics.toWheelSpeeds(speeds);
  runClosedLoop(wheelSpeeds.leftMetersPerSecond, wheelSpeeds.rightMetersPerSecond);
  }
 
  public void runClosedLoop(double leftMetersPerSec, double rightMetersPerSec) {
    double leftRadPerSec = leftMetersPerSec / DriveConstants.kWheelRadius;
    double rightRadPerSec = rightMetersPerSec / DriveConstants.kWheelRadius;


    double leftFFVolts = ks * Math.signum(leftRadPerSec) + Kv * leftRadPerSec;
    double rightFFVolts = ks * Math.signum(rightRadPerSec) + Kv * rightRadPerSec;
    setVelocity(leftRadPerSec, rightRadPerSec, leftFFVolts, rightFFVolts);
  }
}