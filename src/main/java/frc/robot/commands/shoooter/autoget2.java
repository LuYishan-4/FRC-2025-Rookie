package frc.robot.commands.shoooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.shooter.shooter;


public class autoget2 extends Command{

    public shooter k_shooter;
    private boolean finish;
    private boolean atCurrentLimit = false;

    public autoget2(shooter shooter){
        this.k_shooter = shooter;
       
        addRequirements(k_shooter);
    }
    public void initialize(){
        
        atCurrentLimit = false;
        k_shooter.setShooter(Constants.shooterConstants.speed);
    }
    public void execute(){
        if (!atCurrentLimit&&Math.abs(k_shooter.get_roller_MotorCurrent()) >= Constants.shooterConstants.current_limit) {
            k_shooter.setShooter(0);
            finish = true;
            atCurrentLimit = true;
            System.out.println("AutoGet: Finished due to current limit.");
        }
        
    }
    
    @Override
    public boolean isFinished(){
        return finish;
    }

}
