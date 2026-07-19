package frc.robot.subsystems.vision;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.apriltag.AprilTagFieldLayout;
import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.wpilibj.DriverStation;

import java.util.Optional;

import frc.robot.Constants;
import org.littletonrobotics.junction.Logger;
import org.photonvision.PhotonCamera;
import org.photonvision.targeting.PhotonPipelineResult;
import org.photonvision.targeting.PhotonTrackedTarget;
import frc.robot.subsystems.kop.PoseEstimator;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class vision extends SubsystemBase {
    private final PhotonCamera left = new PhotonCamera("left");
    private final PhotonCamera right = new PhotonCamera("right");
    private final AprilTagFieldLayout aprilTagFieldLayout;
    private PoseEstimator poseestimator;
    private boolean vision = false;

    private final Transform3d cameralToRobot = new Transform3d(
        0.3865, 0.2806, 0.2215, new Rotation3d(0, Units.degreesToRadians(-10), Units.degreesToRadians(-20))).inverse();
    private final Transform3d camerarToRobot = new Transform3d(
        0.3865, -0.2806 , 0.2215, new Rotation3d(0, Units.degreesToRadians(-10), Units.degreesToRadians(20))).inverse();
    public vision() {
        aprilTagFieldLayout =
            AprilTagFieldLayout.loadField(AprilTagFields.k2025ReefscapeAndyMark);
    }



    public void setPoseEstimator(PoseEstimator estimator) {
        this.poseestimator = estimator;
    }


    public void cameradata(PhotonCamera camera, Transform3d camToRobot, double single_LIMIT,double muittagl) {
        PhotonPipelineResult result = camera.getLatestResult();
        if (!result.hasTargets()) {
            return;
        }

        double timestampSeconds = result.getTimestampSeconds();
        boolean update = false;
        boolean useGyro = false;
        boolean muittag = true;
   
        Optional<Pose3d> robotPose = Optional.empty();
        SmartDashboard.putBoolean("d", muittag);

        if (result.getTargets().size() < 3) {
            for(PhotonTrackedTarget tar :result.getTargets()){
                  if (tar.getBestCameraToTarget().getTranslation().getDistance(new Translation3d()) < muittagl){
                    muittag = false;
                    //System.out.println("ddadaadadadadadadadadada");
                  }
            }
            
        }
        // ================================ MultiTag ================================
   
        if (result.multitagResult.isPresent()) {
            Transform3d multiTagPose = result.multitagResult.get().estimatedPose.best;
            Translation3d translation3d = multiTagPose.getTranslation();
            Rotation3d rotation3d = multiTagPose.getRotation();
            Pose3d MUITcameraToRobot = new Pose3d(translation3d, rotation3d);

            robotPose = Optional.ofNullable(MUITcameraToRobot.plus(camToRobot));
            update = true;
            Logger.recordOutput("VirtualPose/(" + camera.getName() + ")MutiTag_RobotPose", robotPose.get());
            System.out.println("gay");
           
        }




        // ================================ SingleTag ================================
       if (!muittag) {
        for (PhotonTrackedTarget target : result.getTargets()) {
    
            int tagId = target.getFiducialId();
            Optional<Pose3d> tagPosition = aprilTagFieldLayout.getTagPose(tagId);
           

            Pose3d estimatedCameraPose = tagPosition.get().plus(target.getBestCameraToTarget().inverse());
            robotPose = Optional.of(estimatedCameraPose.plus(camToRobot));
           // System.out.println("dick");

            if (Math.abs(robotPose.get().getZ())>0.05) {
                continue;
            }

            update = true;
            Logger.recordOutput("VirtualPose/(" + camera.getName() + ")SingleTag_RobotPose", robotPose.get());
        }
    }

        // ================================ Update ================================
        if (robotPose.isPresent()) {
            Pose3d updatePose = robotPose.get();
            vision = true;

            if (DriverStation.isAutonomous()) {
                if (!Constants.AutoAngleUseCamera) {
                    useGyro = true;
                }
            } else {
                if (!Constants.TeleAngleUseCamera) {
                    useGyro = true;
                }
            }

            if (useGyro) {
                updatePose = new Pose3d(
                    robotPose.get().getTranslation(),
                    
                    new Rotation3d(poseestimator.getEstimatedPosition().getRotation())
                );
            }

            
            poseestimator.updateVision(updatePose.toPose2d(), timestampSeconds);
        }else{
            vision = false;
        }
        
    }

    @Override
    public void periodic() {

        if (vision == true) {
            SmartDashboard.putBoolean("vision", true);
        } else {
            SmartDashboard.putBoolean("vision", false);
        }
    

        cameradata(right, camerarToRobot, 1, 3);
        cameradata(left, cameralToRobot, 1,3);
        
    }
}
