package frc.robot.subsystems.ballholder;

import com.ctre.phoenix6.signals.NeutralModeValue;
import frc.robot.Constants.ballholderConstants;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.lib.controller.TalonFX_Controller;

public class move extends SubsystemBase{
    private TalonFX_Controller ballholder;
    public move(){
          ballholder = new TalonFX_Controller()
                .with_ID(ballholderConstants.ballholderID)
                .with_config_slot0(ballholderConstants.movepid)
                .with_config(NeutralModeValue.Brake)
                .build();

    }
    public void mov(double speed){
        ballholder.set(speed);
    }
    public void movpos(double pos,int slot){
        ballholder.setPosition(pos, slot);
    }
    public double getc(){
        return ballholder.getTorqueCurrent();
    }
    public double getpos(){
        return ballholder.getPosition();
    }
    @Override
    public void periodic() {
     SmartDashboard.putNumber("ballholder c", ballholder.getTorqueCurrent());

    }

}
