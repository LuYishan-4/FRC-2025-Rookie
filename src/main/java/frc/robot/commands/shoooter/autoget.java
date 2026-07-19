package frc.robot.commands.shoooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.shooter.shooter;


public class autoget extends Command {
    private shooter s_pipeHolder_Kraken;
    private boolean Finished;
    private double power;
    private EndType EndType;
    private EndThenStop EndThenStop;
    private double CURRENT_LIMIT = 30;

    public static enum EndType {
        never, always, senser
    };

    public static enum EndThenStop {
        never, always
    };

    public autoget(shooter s_pipeHolder_Kraken, double power,
            EndType EndType,
            EndThenStop EndThenStop) {
        this.s_pipeHolder_Kraken= s_pipeHolder_Kraken;
        this.power = power;
        this.EndType = EndType;
        this.EndThenStop = EndThenStop;
        addRequirements(s_pipeHolder_Kraken);
    }

    

    @Override
    public void initialize() {
        
        Finished = false;
        /*
         * if(s_elevator.get_elevator_state() == Height.INTAKE){
         * power = Constants.pipeHolder.pipeHolder_Output_L1scoring;
         * }else{
         * power = Constants.pipeHolder.pipeHolder_Output_Scoring;
         * }
         */
        s_pipeHolder_Kraken.setShooter(power);
    }

    @Override
    public void execute() {
        switch (EndType) {
            case never:
                Finished = false;
                break;

            case always:
                Finished = true;
                break;

            case senser:
                if (Math.abs(s_pipeHolder_Kraken.get_roller_MotorCurrent()) > CURRENT_LIMIT && Math.abs(s_pipeHolder_Kraken.getVelocity()) < 0.3) {
                    Finished = true;
                } 
                break;
        }
    }

    @Override
    public void end(boolean interrupted) {
        
        switch (EndThenStop) {
            case never:
                break;

            case always:
                s_pipeHolder_Kraken.setShooter(0);
                break;
        }

    }

    @Override
    public boolean isFinished() {
        return Finished;
    }
}
