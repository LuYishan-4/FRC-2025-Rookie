package frc.robot.subsystems.shooter;

import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.lib.controller.TalonFX_Controller;
import frc.robot.Constants.shooterConstants;

public class shooter extends SubsystemBase{
    private TalonFX_Controller shooter;
    private double speed;

    public shooter(){
        
        shooter = new TalonFX_Controller()
         .with_ID(shooterConstants.shoooterID)
         .with_config(NeutralModeValue.Brake)
         .build()
         ;
    }
    public void setShooter(double speed){
        this.speed = speed;
        shooter.set(speed);
    }
    public enum clock{
        clockwise,
        counterclockwise,
    }
    public double get_roller_MotorCurrent(){
        return shooter.getTorqueCurrent();
    }
    public double getVelocity(){
        return shooter.getVelocity();
    }


    @Override
    public void periodic(){
        SmartDashboard.putNumber("shooter curret", shooter.getTorqueCurrent());
        
    }

}
