package frc.robot.auto.buttonboxcommand;

import frc.robot.auto.BluePose;
import frc.robot.auto.RedPose;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;

import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import com.pathplanner.lib.path.PathPlannerPath;
import com.pathplanner.lib.path.Waypoint;
import com.pathplanner.lib.path.GoalEndState;
import com.pathplanner.lib.path.IdealStartingState;
import com.pathplanner.lib.path.PathConstraints;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.commands.PathPlannerAuto;

import java.util.List;

import frc.robot.subsystems.kop.PoseEstimator;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;

public class bc extends Command {

        public static enum POSE {
                R1, R2, R3, R4, R5, R6, L1, L2, L3, L4, L5, L6, LGet, RGet, cancel
        }

        public static enum getcancel {
                cancel,
                nocancel
        }
        // ('r','l')<ID> (面對珊瑚礁的左右位置)<Apriltag ID>

        private POSE pose;
        private getcancel getcancel;

        // 定位位置和尋路位置的列表
        private List<Pose2d> pathPoint;
        private Alliance alliance;
        public Pose2d nowPose;
        private Command pathfindingCommand;
        private RedPose redPose = new RedPose();

        private BluePose bluePose = new BluePose();
        private double redx;
        private double redy;
        private Rotation2d redr;

        private PoseEstimator k_PoseEstimator;

        // Constructor

        public bc(POSE pose, getcancel cancel, PoseEstimator k_PoseEstimator) {
                this.pose = pose;
                this.getcancel = cancel;
                this.k_PoseEstimator = k_PoseEstimator;

                SmartDashboard.putNumber("AA", 0);

        }

        @Override
        public void initialize() {

                alliance = DriverStation.getAlliance().get();
                nowPose = k_PoseEstimator.kposeEstimator.getEstimatedPosition();
                redx = (17.548 - nowPose.getX());
                redy = (8.052 - nowPose.getY());
                redr = new Rotation2d(nowPose.getRotation().getDegrees() - 180);
                if (alliance == Alliance.Red) {
                        nowPose = new Pose2d(redx, redy, redr);
                } else if (alliance == Alliance.Blue) {
                        nowPose = new Pose2d(nowPose.getX(), nowPose.getY(), nowPose.getRotation());
                }
                pathPoint = getPathPoints(pose, alliance);

                // midle = new Pose2d( Math.abs((nowPose.getX()+pathPoint.get(1).getX())/2)*1.8,
                // Math.abs((nowPose.getY()+pathPoint.get(1).getY())/2)*1.8,new Rotation2d());
                // pathPoint.set(0, midle);

                PathConstraints dotconstraints = new PathConstraints(
                                1.5, 1,
                                Units.degreesToRadians(540), Units.degreesToRadians(720));
                PathConstraints pathconstraints = new PathConstraints(
                                2, 2,
                                Units.degreesToRadians(540), Units.degreesToRadians(720));

                ;
                double AA = SmartDashboard.getNumber("AA", 0);
                System.out.println(AA);

                // pathPoint.set(1,
                // pathPoint.get(1).rotateBy(pathPoint.get(1).getRotation().ge));

                List<Waypoint> waypoint = PathPlannerPath.waypointsFromPoses(nowPose, pathPoint.get(0),
                                pathPoint.get(1));

                GoalEndState goalEndState = new GoalEndState(0.01,
                                Rotation2d.fromDegrees(pathPoint.get(1).getRotation().getDegrees()));
                IdealStartingState startingState = new IdealStartingState(1,
                                Rotation2d.fromDegrees(pathPoint.get(0).getRotation().getDegrees()));

                // Create the path using the waypoints created above
                PathPlannerPath path = new PathPlannerPath(
                                waypoint,
                                dotconstraints,
                                startingState,
                                goalEndState);

                // Since AutoBuilder is configured, we can use it to build pathfinding commands

                // pathfindingCommand = AutoBuilder.pathfindToPose(new
                // Pose2d(17.584-pathPoint.get(0).getX(),8.052-pathPoint.get(0).getY(),new
                // Rotation2d(pathPoint.get(0).getRotation().getDegrees()-180)),pathconstraints);
                pathfindingCommand = AutoBuilder.pathfindThenFollowPath(path, pathconstraints);

                pathfindingCommand.schedule();

        }

        private ArrayList<Pose2d> getPathPoints(POSE pose, Alliance alliance) {

                switch (alliance) { // re f+ l+ b- r-
                        case Red:
                                return redPose.get(pose);
                        case Blue:
                                return bluePose.get(pose);
                        default:
                                return new ArrayList<Pose2d>(List.of(
                                                new Pose2d(0, 0, Rotation2d.fromDegrees(0))
                                                                .plus(new Transform2d(0.0, 0.0, new Rotation2d())),
                                                new Pose2d(0, 0, Rotation2d.fromDegrees(0))
                                                                .plus(new Transform2d(0.0, 0.0, new Rotation2d()))));
                }

        }

        @Override
        public boolean isFinished() {
                // 判斷是否完成
                return true;
        }

        @Override
        public void end(boolean interrupted) {
                // 結束時停止機器人
        }

}
