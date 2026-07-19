package frc.robot.commands.elevator;

import java.net.ContentHandler;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.elevator;
import frc.robot.subsystems.elevator.elevator.heights;
import frc.robot.Constants;
import frc.robot.subsystems.ballholder.ballholder;
import frc.robot.subsystems.ballholder.ballholder.armpos;
import frc.robot.Constants.elevatorConstants;

public class setele extends Command{
    private elevator elevator;
    private ballholder ballholder;
    private double ballholderpos;
    private double position;
    private double targetHeight;
    private double nowheight;
    private heights height;
    private boolean is_finished;


    public setele(elevator elevator,ballholder ballholder, heights position){
        this.elevator = elevator;
        this.ballholder = ballholder;
        this.height = position;
        addRequirements(elevator);
        addRequirements(ballholder);
    }
    public void initialize(){
        is_finished = false;
        switch(height){
            case Zeros:
                targetHeight = elevatorConstants.zero;
                ballholderpos = Constants.ballholderConstants.arm_up2;

       
                
                Constants.shooterConstants.speed = -0.4;

                break;
            case One:
                targetHeight = elevatorConstants.one;
                Constants.shooterConstants.speed = -0.2;
                ballholderpos = Constants.ballholderConstants.arm_up3;
                
                break;    
            case Two:
                targetHeight = elevatorConstants.two;
                Constants.shooterConstants.speed = -0.4;
                ballholderpos = Constants.ballholderConstants.arm_up3;
              
                break;
            case Three:
                targetHeight = elevatorConstants.three;
                Constants.shooterConstants.speed = -0.4;
                ballholderpos = Constants.ballholderConstants.arm_up3;
              
                break;
            default:
                
                break;
        }
   




        
    }
    @Override
    public void execute(){
        nowheight = elevator.getPos();

        if (nowheight != targetHeight){
            elevator.setPos0(targetHeight);
        }
        if (nowheight+30 <= ballholderpos) {
            ballholder.setarm(ballholderpos, 0);
        }else if (nowheight-30 >= ballholderpos) {
            ballholder.setarm(ballholderpos, 1);
        }

        
        if (nowheight >= targetHeight-300 && nowheight <= targetHeight+300){
            is_finished = true;
        }
        


    }



    public void end(boolean interrupted){
        
    }
    @Override
    public boolean isFinished(){
        return is_finished;
    }

}
