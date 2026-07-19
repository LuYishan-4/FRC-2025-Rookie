package frc.robot;

import java.io.IOException;

import com.fasterxml.jackson.core.sym.Name;
import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import org.json.simple.parser.ParseException;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Constants.DriveConstants;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandGenericHID;
import frc.robot.subsystems.kop.kopmod;
import frc.robot.subsystems.kop.PoseEstimator;
import frc.robot.subsystems.vision.vision;
import frc.robot.commands.shoooter.autoget;
import frc.robot.commands.shoooter.autoget;
import frc.robot.commands.shoooter.autoshooter;
import frc.robot.commands.shoooter.ssssss;
import frc.robot.subsystems.shooter.shooter;
import frc.robot.auto.buttonboxcommand.bc.POSE;
import frc.robot.commands.ballholder.catchball;
import frc.robot.commands.ballholder.movere;
import frc.robot.subsystems.ballholder.ballholder;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.XboxController;
import frc.robot.commands.elevator.fortest;
import frc.robot.commands.elevator.setele;
import frc.robot.subsystems.elevator.elevator;
import frc.robot.subsystems.elevator.elevator.heights;
import frc.robot.subsystems.ballholder.ballholder.armpos;
import frc.robot.commands.shoooter.autoget2;
import frc.robot.auto.buttonboxcommand.bc.getcancel;

import frc.robot.auto.buttonboxcommand.bc;
import frc.robot.commands.ballholder.roller;
import frc.robot.subsystems.ballholder.move;

public class RobotContainer {

    /* Controllers */
    private final CommandGenericHID controller0 = new CommandGenericHID(0);
    private final CommandGenericHID controller1 = new CommandGenericHID(1);
    private final PoseEstimator k_PoseEstimator = new PoseEstimator();
    private final vision k_VirtualPose = new vision();
    private final shooter k_shooter = new shooter();
    private SendableChooser<Command> autoChooser;

    private final ballholder ballholder = new ballholder();
    private final move move = new move();
    private final elevator elevator = new elevator();
    /* Driver Controls */

    private final kopmod s_Kopmod = new kopmod(k_PoseEstimator, k_VirtualPose);
   

    public RobotContainer() {
        /*
         * s_Kopmod.setDefaultCommand(
         * Commands.run(() -> s_Kopmod.drive(
         * -MathUtil.applyDeadband(controller0.getRawAxis(translationAxis),-0.03),
         * -MathUtil.applyDeadband(controller0.getRawAxis(rotationAxis),-0.08)),
         * s_Kopmod));
         * 
         */

       
        s_Kopmod.setDefaultCommand(
                Commands.run(() -> s_Kopmod.drive(
                        -controller0.getRawAxis(1),
                        -controller0.getRawAxis(4)),
                        s_Kopmod));

        /*
         * elevator.setDefaultCommand(
         * Commands.run(() -> elevator.sff(two += controller0.getRawAxis(2)*0.6,
         * three +=controller0.getRawAxis(3)*0.6),
         * elevator));
         */
        NamedCommand();
       configureButtonBindings();
       
       autoChooser = AutoBuilder.buildAutoChooser(); 
       SmartDashboard.putData("Auto Mode", autoChooser);
      
    }


    public void configureButtonBindings() {

        controller0.axisGreaterThan(2, 0.2).whileTrue(new ssssss(k_shooter, elevator, shooter.clock.clockwise));
        controller0.axisGreaterThan(3, 0.2).whileTrue(new ssssss(k_shooter, elevator, shooter.clock.counterclockwise));
        controller0.button(2).onTrue(new catchball(ballholder, armpos.down));
        controller0.button(1).onTrue(new catchball(ballholder, armpos.down3));
        controller0.button(8).toggleOnTrue(new movere(move, 0.3));


        controller0.povUp().onTrue(new setele(elevator, ballholder, heights.Zeros));

        controller0.povRight().onTrue(new setele(elevator, ballholder, heights.One));

        controller0.povDown().onTrue(new setele(elevator, ballholder, heights.Two));
        controller0.povLeft().onTrue(new setele(elevator, ballholder, heights.Three));

        controller0.button(3).toggleOnTrue(new roller(move, Constants.ballholderConstants.speed));
        controller0.button(4).onTrue(new catchball(ballholder, armpos.up));
       
        // controller0.button(6).whileTrue(new fortest(elevator,0.2));
        // controller0.button(5).whileTrue(new fortest(elevator,-0.2));

        controller1.button(1).onTrue(new bc(POSE.L2,getcancel.nocancel, k_PoseEstimator));
        controller1.button(2).onTrue(new bc(POSE.L1,getcancel.nocancel, k_PoseEstimator));
        controller1.button(3).onTrue(new bc(POSE.R1,getcancel.nocancel, k_PoseEstimator));
        controller1.button(4).onTrue(new bc(POSE.R2,getcancel.nocancel, k_PoseEstimator));
        controller1.button(5).onTrue(new bc(POSE.R3,getcancel.nocancel, k_PoseEstimator));

        controller1.button(6).onTrue(new bc(POSE.R4,getcancel.nocancel, k_PoseEstimator));
        controller1.button(7).onTrue(new bc(POSE.R5,getcancel.nocancel, k_PoseEstimator));
        controller1.button(8).onTrue(new bc(POSE.R6,getcancel.nocancel, k_PoseEstimator));
        controller1.button(9).onTrue(new bc(POSE.L6,getcancel.nocancel, k_PoseEstimator));
        controller1.button(10).onTrue(new bc(POSE.L5,getcancel.nocancel, k_PoseEstimator));
        controller1.button(11).onTrue(new bc(POSE.L4,getcancel.nocancel, k_PoseEstimator));
        controller1.button(12).onTrue(new bc(POSE.L3,getcancel.nocancel, k_PoseEstimator));
        //controller1.button(15).onTrue(new bc(POSE.R5,getcancel.cancel, k_PoseEstimator));

    }

    public Command getAutonomousCommand() {
        return autoChooser.getSelected();
      }

      public void NamedCommand(){
      
          NamedCommands.registerCommand("elevatorl3", new setele(elevator, ballholder, heights.Three));
          NamedCommands.registerCommand("elevatorl0", new setele(elevator, ballholder, heights.Zeros));
          NamedCommands.registerCommand("elevatorl2", new setele(elevator, ballholder, heights.Two));

          NamedCommands.registerCommand("shooterput", new autoshooter(k_shooter, -0.35,true).andThen(new WaitCommand(0.09)).andThen(new autoshooter(k_shooter, 0,true)));
          NamedCommands.registerCommand("gay", new autoget(k_shooter, -0.3,
          autoget.EndType.senser,
          autoget.EndThenStop.always));
          NamedCommands.registerCommand("shooterputl2", new autoshooter(k_shooter, -0.35,true).andThen(new WaitCommand(0.09)).andThen(new autoshooter(k_shooter, 0,true)));
          NamedCommands.registerCommand("gaydead",new autoget(k_shooter, -0.3,
                autoget.EndType.always,
                autoget.EndThenStop.never));
      }
}

