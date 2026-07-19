package frc.robot.subsystems.elevator;

import frc.robot.Constants;



import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.lib.controller.TalonFX_Controller;
import frc.robot.Constants.elevatorConstants;

import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
public class elevator extends SubsystemBase{
    private TalonFX_Controller leftMotor;
    private TalonFX_Controller rightMotor;

    private double speed;
    private double left = 0;
    private double right = 0;
    private double fff = 0;
    private double speeds;
    private double speedee;



    public enum heights{
        Zeros,
        One,
        Two,
        Three
    }
   

   
    

    public elevator(){
        leftMotor = new TalonFX_Controller()
         .with_ID(elevatorConstants.leftMotorID)
         .with_config_slot0(Constants.elevatorConstants.pid0)
         .with_config_slot1(Constants.elevatorConstants.pid1)
         .with_motion_config(Constants.elevatorConstants.motion_config)
         .with_config(InvertedValue.Clockwise_Positive)
         .with_config(NeutralModeValue.Brake)
         .build()
         ;
         
        rightMotor = new TalonFX_Controller()
        .with_ID(elevatorConstants.rightMotorID)
        .with_config_slot0(Constants.elevatorConstants.pid0)
        .with_config_slot1(Constants.elevatorConstants.pid1)
        .with_motion_config(Constants.elevatorConstants.motion_config)
        .with_config(InvertedValue.CounterClockwise_Positive)
        .with_config(NeutralModeValue.Brake)
        .build();
        
        
    }
    public void setPos0(double position){
        leftMotor.setMotionPosition(position, 0);
        rightMotor.setMotionPosition(position, 0);
    }
    public void setPos1(double position){
        leftMotor.setMotionPosition(position, 1);
        rightMotor.setMotionPosition(position, 1);
    }
    public double getPos(){
        return leftMotor.getPosition();
    }

    public void fortest(double speed){
        this.speed = speed;
        leftMotor.set(speed);
        rightMotor.set(speed);
    }
    public void sff(double speeds,double speeeee){
        

        
        
        double finall = (speeds +(-speeeee))*360;
        fff =+ finall;

        leftMotor.setMotionPosition(fff, 0);
        rightMotor.setMotionPosition(fff, 0);
    }
    
    @Override
    public void periodic(){
      SmartDashboard.putNumber("elevator pos", leftMotor.getPosition());
      SmartDashboard.putNumber("right elevator pos", rightMotor.getPosition());
      SmartDashboard.putNumber("elevator vel", leftMotor.getVelocity());
      SmartDashboard.putNumber("right elevator vel", rightMotor.getVelocity());

      SmartDashboard.putNumber("target height", speed);
  
    }


}
