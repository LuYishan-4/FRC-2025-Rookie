package frc.robot.commands.ballholder;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ballholderConstants;
import frc.robot.subsystems.ballholder.ballholder;
import frc.robot.subsystems.ballholder.ballholder.armpos;

public class catchball extends Command{
    private ballholder ballholder;
    private double nowheight;

    private armpos arm;

    private double pos;
    
    private int slot =0;


    public catchball(ballholder Ballholder,armpos arm){
        this.ballholder = Ballholder;
       
        this.arm = arm;
   
        addRequirements(ballholder);
    }

    public void initialize(){  
        nowheight = ballholder.getarmpos();
        switch (arm) {
            case up:
                pos = ballholderConstants.arm_up2;
       
                break;
            case down:
                pos = ballholderConstants.arm_down;
           
                break;
            case down2:
                pos = ballholderConstants.arm_down2;
             
                break;
            case down3:
                pos = ballholderConstants.arm_down3;
             
                break;
            default:
                break;  
               

        }
       
    }
    public void execute(){
         
        if (nowheight+50 <= pos) {
            ballholder.setarm(pos, 0);
        }else if (nowheight-50 >= pos) {
            ballholder.setarm(pos, 1);
        }
          
       
}
    @Override
    public boolean isFinished(){
        return false;
    }

}
