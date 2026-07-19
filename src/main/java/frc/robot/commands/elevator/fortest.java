package frc.robot.commands.elevator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.elevator;

public class fortest extends Command{

    private elevator elevator;
    private double speed;
    private double nowPose;
    public fortest(elevator elevator, double speed){
        this.elevator = elevator;
        this.speed = speed;

        addRequirements(elevator);
    }
    public void initialize(){
        elevator.fortest(speed);
    }
   

    public void end(boolean interrupted){
        elevator.fortest(0);
    }
    @Override
    public boolean isFinished(){
        return false;
    }

}
