package frc.robot.subsystems.ballholder;


import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.google.flatbuffers.Constants;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DutyCycle;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.lib.controller.TalonFX_Controller;
import frc.robot.Constants.ballholderConstants;

import edu.wpi.first.wpilibj.DutyCycleEncoder;

public class ballholder extends SubsystemBase {
 
    private TalonFX_Controller arm;
    private DutyCycleEncoder armencoder;
    private boolean is_reset = false;
    

    public ballholder() {
      
        arm = new TalonFX_Controller()
                .with_ID(ballholderConstants.ballholderIDARM)
                .with_config_slot0(ballholderConstants.pid0)
                .with_config_slot1(ballholderConstants.pid1)
               
                .with_motion_config(ballholderConstants.motion_config)
                .with_config(InvertedValue.CounterClockwise_Positive)
                .with_config(NeutralModeValue.Brake)
                .build();
        armencoder = new DutyCycleEncoder(9);
        
        
    }

    public enum armpos {
        up,
        down2,
        down,
        down3
    }
    public armpos armposs = armpos.up;
   
    public double getarmpos() {
        return arm.getPosition();
      
    }
    
    public void setarm(double sspeed,int slot) {
        arm.setMotionPosition(sspeed, slot);
    }
    public void setarmm(double speed) {
        arm.set(speed);
    }
  

    @Override
    public void periodic() {
        
        
        SmartDashboard.putNumber("aess", armencoder.get()*360);
        SmartDashboard.putNumber("arm pos", arm.getPosition());
        SmartDashboard.putNumber("armve", arm.getVelocity());
        SmartDashboard.putNumber("armcurrent", arm.getSupplyCurrent());



    
        if (DriverStation.isAutonomous()) {
            if (getarmpos()+50 >= ballholderConstants.arm_up) {
                setarm(ballholderConstants.arm_up, 0);
            }else if (getarmpos()-50 <= ballholderConstants.arm_up) {
                setarm(ballholderConstants.arm_up, 1);
            }
        }

        if (getarmpos()+50 <= ballholderConstants.arm_up) {
            setarm(ballholderConstants.arm_up, 0);
        }else if (getarmpos()-30 >= ballholderConstants.arm_up2) {
            setarm(ballholderConstants.arm_up, 1);
        }
    }
}


