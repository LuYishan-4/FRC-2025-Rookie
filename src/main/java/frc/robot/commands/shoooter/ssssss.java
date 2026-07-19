package frc.robot.commands.shoooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.elevator.elevator;
import frc.robot.subsystems.shooter.shooter;
import frc.robot.subsystems.elevator.elevator;
import frc.robot.subsystems.shooter.shooter.clock;

public class ssssss extends Command{
    private shooter shooter;
    private elevator elevator;
    private double speed;
    private double position;
    private clock clockstate;
    private double reve;


    public ssssss(shooter shooter,elevator elevator,clock clockstate){
        this.shooter = shooter;
        this.elevator = elevator;
        this.clockstate = clockstate;
        addRequirements(shooter);
        addRequirements(elevator);
    }
    public void initialize(){
        shooter.setShooter(speed);
        switch (clockstate){
            case clockwise:
                reve = 2;
                break;
            case counterclockwise:
                reve = -1;
                break;
            default:
                break;
        }

        

        position = elevator.getPos();


        if (position < Constants.elevatorConstants.zero){
        speed = 0.3 * reve;
        }
        else if (position < Constants.elevatorConstants.one){
        speed = 0.2 * reve;   
        }
        else if (position < Constants.elevatorConstants.two){
            speed = 0.3 * reve;
        }
        else if (position < Constants.elevatorConstants.three){
            speed = 0.3 * reve;
        }





    }
    public void end(boolean interrupted){
        shooter.setShooter(0);
    }
    @Override
    public boolean isFinished(){
        return false;
    }




}
