package frc.robot.commands.ballholder;


import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ballholder.move;

public class roller extends Command{
    private move ballholder;
    private double speed;
    private double pos;
    public roller(move ballholder, double speed){
        this.ballholder = ballholder;
        this.speed = speed;
        addRequirements(ballholder);
    }
    public void initialize(){
        ballholder.mov(speed);
       
    }
    public void execute(){
        pos = ballholder.getpos();
        if (ballholder.getc() < -140) {
            ballholder.movpos(pos, 0);
        }

    }
    public void end(boolean interrupted){
        ballholder.mov(0);
    }
    

@Override
public boolean isFinished(){
    return false;
}

}
