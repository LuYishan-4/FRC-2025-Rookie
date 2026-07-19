package frc.robot.subsystems.kop;

import edu.wpi.first.math.estimator.DifferentialDrivePoseEstimator;
import edu.wpi.first.math.interpolation.TimeInterpolatableBuffer;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.DriveConstants;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import org.littletonrobotics.junction.Logger;



public class PoseEstimator extends SubsystemBase {

    public DifferentialDrivePoseEstimator kposeEstimator;


    public PoseEstimator() {
        kposeEstimator = new DifferentialDrivePoseEstimator(Constants.DriveConstants.kinematics,new Rotation2d(),
                 0.0, 0.0, new Pose2d(),DriveConstants.stateStdDevs, DriveConstants.visionStdDevs)
                ;
    }
    public void update(Rotation2d gyroAngle, double leftEncoder, double rightEncoder) {
    
        kposeEstimator.update(gyroAngle, leftEncoder, rightEncoder);
       
    }
    
    public void updateVision(Pose2d visionMeasurement, double timestamp) {
        kposeEstimator.addVisionMeasurement(visionMeasurement, timestamp);
    }

    public void setpose(Pose2d visionMeasurement) {

        kposeEstimator.resetPose(visionMeasurement);
    }

    public Pose2d getEstimatedPosition() {
        return kposeEstimator.getEstimatedPosition();
    }



    @Override
    public void periodic() {

        Logger.recordOutput("EstimatedPose", getEstimatedPosition());

    }

}
