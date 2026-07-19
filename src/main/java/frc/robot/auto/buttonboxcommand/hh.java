
/*package frc.robot.auto.buttonboxcommand;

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
import java.util.List;

import frc.robot.subsystems.kop.PoseEstimator;

import frc.robot.Constants.DriveConstants.POSE;
import java.util.ArrayList;


public class hh extends Command {



       
        // ('r','l')<ID> (面對珊瑚礁的左右位置)<Apriltag ID>

        private POSE pose;
        
        

        // 定位位置和尋路位置的列表
        private List<Pose2d> pathPoint;
        private Alliance alliance;
        public Pose2d nowPose;
        private Command pathfindingCommand;
        private Command findpath;
        private RedPose redPose = new RedPose();
        private Pose2d neePose2d;
        private BluePose bluePose = new BluePose();
        private double redx;
        private double redy;
        private Rotation2d redr;
        private double nx;
        private double ny;
        private Rotation2d midle;

        
        private PoseEstimator k_PoseEstimator;

        // Constructor
        public hh(POSE pose, PoseEstimator k_PoseEstimator) {
                this.pose = pose;
                this.k_PoseEstimator = k_PoseEstimator;
             
                SmartDashboard.putNumber("AA", 0);

        }

        @Override
        public void initialize() {
              
              
                alliance = DriverStation.getAlliance().get();
                nowPose = k_PoseEstimator.kposeEstimator.getEstimatedPosition();
              
                redx = (17.548-nowPose.getX());
                redy = (8.052-nowPose.getY());
                redr = new Rotation2d(nowPose.getRotation().getDegrees());
                
                if (alliance == Alliance.Red){
                        nowPose = new Pose2d(redx, redy,redr);
                   }else if (alliance == Alliance.Blue){
                        nowPose = new Pose2d(nowPose.getX(), nowPose.getY(),nowPose.getRotation());
                   }
                   pathPoint = getPathPoints(pose, alliance);
                
                  // midle = new Pose2d( Math.abs((nowPose.getX()+pathPoint.get(1).getX())/2)*1.8, Math.abs((nowPose.getY()+pathPoint.get(1).getY())/2)*1.8,new Rotation2d());
                   //pathPoint.set(0, midle);

                   








             

                PathConstraints dotconstraints = new PathConstraints(
                                2, 1.5,
                                Units.degreesToRadians(540), Units.degreesToRadians(720));
                PathConstraints pathconstraints = new PathConstraints(
                        2, 2,
                        Units.degreesToRadians(540), Units.degreesToRadians(720));

;
                        double AA = SmartDashboard.getNumber("AA", 0);
                        System.out.println(AA);

                       //pathPoint.set(1, pathPoint.get(1).rotateBy(pathPoint.get(1).getRotation().ge));
                       
                        nx = 17.584 -pathPoint.get(1).getX();
                        ny = 8.052 -pathPoint.get(1).getY();
                        midle = new Rotation2d(pathPoint.get(1).getRotation().getDegrees());
                        
                        neePose2d = new Pose2d (nx,ny,midle);
                        //pathPoint.set(1, neePose2d);
                


                
      
                List<Waypoint> waypoint = PathPlannerPath.waypointsFromPoses(pathPoint.get(0),pathPoint.get(1));
                

                
 


                GoalEndState goalEndState = new GoalEndState(0.01,
                                Rotation2d.fromDegrees(pathPoint.get(0).getRotation().getDegrees()));
                IdealStartingState startingState = new IdealStartingState(1,
                                Rotation2d.fromDegrees(0));

                // Create the path using the waypoints created above
                PathPlannerPath path = new PathPlannerPath(
                                waypoint,
                                dotconstraints,
                                startingState,
                                goalEndState);

                               

                // Since AutoBuilder is configured, we can use it to build pathfinding commands


              

           

             findpath = AutoBuilder.pathfindToPose(
                                pathPoint.get(1),
                                pathconstraints
                                );
                              findpath.schedule();

        }
      

        @Override
        public void execute() {
              /*
                if (pathfindingCommand.isFinished()){
                        findpath.schedule();
                }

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
                //return pathfindingCommand == null || pathfindingCommand.isFinished();
                return true;
        }

        @Override
        public void end(boolean interrupted) {
                // 結束時停止機器人
        }
}
*/