package frc.robot.auto;

import java.util.ArrayList;
import java.util.List;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.auto.buttonboxcommand.bc;

public class RedPose {

        public ArrayList<Pose2d> get(bc.POSE pose) {

                switch (pose) {
                        case R5:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(3.655, 2.903, Rotation2d.fromDegrees(60))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(3.655, 2.903, Rotation2d.fromDegrees(60))
                                                                .plus(new Transform2d(0.01, 0.0, new Rotation2d()))));
                        case L6:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(3.103, 4.185, Rotation2d.fromDegrees(0))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(3.103, 4.185, Rotation2d.fromDegrees(0))
                                                                .plus(new Transform2d(0.01, 0.0, new Rotation2d()))));
                        case L4:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(3.934, 5.301, Rotation2d.fromDegrees(-60))
                                                                .plus(new Transform2d(-0.7, 0.02, new Rotation2d())),
                                                new Pose2d(3.934, 5.301, Rotation2d.fromDegrees(-60))
                                                                .plus(new Transform2d(0.015, 0.02, new Rotation2d()))));
                        case L2:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(5.321, 5.144, Rotation2d.fromDegrees(-120))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(5.321, 5.144, Rotation2d.fromDegrees(-120))
                                                                .plus(new Transform2d(0.01, 0.0, new Rotation2d()))));
                        case R1:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(5.874, 3.865, Rotation2d.fromDegrees(180))
                                                                .plus(new Transform2d(-0.7, -0.0, new Rotation2d())),
                                                new Pose2d(5.874, 3.865, Rotation2d.fromDegrees(180))
                                                                .plus(new Transform2d(0.01, 0.0,
                                                                                new Rotation2d()))));
                        case R3:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(5.041, 2.738, Rotation2d.fromDegrees(120))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(5.041, 2.738, Rotation2d.fromDegrees(120))
                                                                .plus(new Transform2d(0.01, 0.0, new Rotation2d()))));
                        case R4:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(3.949, 2.748, Rotation2d.fromDegrees(60))
                                                                .plus(new Transform2d(-0.7, -0.02, new Rotation2d())),
                                                new Pose2d(3.949, 2.748, Rotation2d.fromDegrees(60))
                                                                .plus(new Transform2d(0.01, 0.-0.02, new Rotation2d()))));
                        case R6:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(3.103, 3.853, Rotation2d.fromDegrees(0))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(3.103, 3.853, Rotation2d.fromDegrees(0))
                                                                .plus(new Transform2d(0.01, 0.0, new Rotation2d()))));
                        case L5:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(3.643, 5.142, Rotation2d.fromDegrees(-60))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(3.643, 5.142, Rotation2d.fromDegrees(-60))
                                                                .plus(new Transform2d(0.01, 0.0, new Rotation2d()))));
                        case L3:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(5.037, 5.315, Rotation2d.fromDegrees(-120))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(5.037, 5.315, Rotation2d.fromDegrees(-120))
                                                                .plus(new Transform2d(0.05, 0.0, new Rotation2d()))));
                        case L1:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(5.874, 4.194, Rotation2d.fromDegrees(180))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(5.874, 4.194, Rotation2d.fromDegrees(180))
                                                                .plus(new Transform2d(0.01, 0.0,
                                                                                new Rotation2d()))));
                        case R2:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(5.333, 2.904, Rotation2d.fromDegrees(120))
                                                                .plus(new Transform2d(-0.7, 0.0, new Rotation2d())),
                                                new Pose2d(5.333, 2.904, Rotation2d.fromDegrees(120))
                                                                .plus(new Transform2d(0.01, 0.0, new Rotation2d()))));

                        case LGet:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(1.367, 7.192, Rotation2d.fromDegrees(-53.6))
                                                                .plus(new Transform2d(0.30, 0.0, new Rotation2d())),
                                                new Pose2d(1.367, 7.192, Rotation2d.fromDegrees(-53.6))
                                                                .plus(new Transform2d(0.10, 0.0, new Rotation2d()))));
                        case RGet:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(1.367, 0.818, Rotation2d.fromDegrees(53.6))
                                                                .plus(new Transform2d(0.30, 0.0, new Rotation2d())),
                                                new Pose2d(1.367, 0.818, Rotation2d.fromDegrees(53.6))
                                                                .plus(new Transform2d(0.10, 0.0, new Rotation2d()))));
        
                         
                        default:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(0, 0, Rotation2d.fromDegrees(0))
                                                                .plus(new Transform2d(0.0, 0.0, new Rotation2d())),
                                                new Pose2d(0, 0, Rotation2d.fromDegrees(0))
                                                                .plus(new Transform2d(0.0, 0.0, new Rotation2d()))));
                }
        }
}