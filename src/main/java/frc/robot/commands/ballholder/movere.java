package frc.robot.commands.ballholder;


import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ballholder.move;

public class movere extends Command{
    private move ballholder;
    private double speed;
    private double pos;
    public movere(move ballholder, double speed){
        this.ballholder = ballholder;
        this.speed = speed;
        addRequirements(ballholder);
    }
    public void initialize(){
        ballholder.mov(speed);
       
    }
    public void execute(){


    }
    public void end(boolean interrupted){
        ballholder.mov(0);
    }
    

@Override
public boolean isFinished(){
    return false;
}

}