package frc.robot.commands.shoooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.elevator.elevator;
import frc.robot.subsystems.shooter.shooter;
import frc.robot.subsystems.elevator.elevator;
import frc.robot.subsystems.shooter.shooter.clock;

public class autoshooter extends Command{
    private shooter shooter;
    private elevator elevator;
    private double speed;
    private double position;
    private clock clockstate;
    private double reve;
    private boolean Finish;


    public autoshooter(shooter shooter,double speed, boolean end){
        this.shooter = shooter;
        this.Finish = end;
        this.speed = speed;

  
        addRequirements(shooter);
        
    }
    public void initialize(){
       
       
        shooter.setShooter(speed);
     
        }
    @Override
    public void end(boolean interrupted){
        
    }
    @Override
    public boolean isFinished(){
        return Finish;
    }




}
