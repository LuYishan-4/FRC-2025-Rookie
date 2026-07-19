package frc.lib.controller;

import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import frc.robot.Constants;
import com.revrobotics.RelativeEncoder;


public class SPARKMAX_Controller {
    private SparkMax m_motor;
    private int masterID;
    private SparkClosedLoopController m_closedLoopController;
    private RelativeEncoder m_encoder;
    private int deviceID = 0;
    private double pfactor;
    private double vfactor;
    private MotorType mtype = MotorType.kBrushless;
    private IdleMode idle = IdleMode.kCoast;
    private boolean is_inverted = false;
    private double secondaryCurrentLimit = 0;
    private int smartCurrentLimit = 0;
    private SparkMaxConfig m_motorConfig = new SparkMaxConfig();
    public static class SparkConfig {
        public double kP, kI, kD, kIz, kFF,maxv,maxa, kMaxOutput, kMinOutput, smartCurrentLimit, secondaryCurrentLimit;
        public SparkConfig() {
            this.kP = 0;
            this.kI = 0;
            this.kD = 0;
            this.kIz = 0;
            this.kFF = 0;
            this.maxv = 0;
            this.maxa = 0;
            this.kMaxOutput = 0;
            this.kMinOutput = 0;
            this.smartCurrentLimit = 0;
            this.secondaryCurrentLimit = 0;
        }

        public SparkConfig(double kP, double kI, double kD, double kIz, double kFF,double maxv,double maxa, double kMaxOutput, double kMinOutput) {
            this.kP = kP;
            this.kI = kI;
            this.kD = kD;
            this.kIz = kIz;
            this.kFF = kFF;
            this.maxv = maxv;
            this.maxa = maxa;
            this.kMaxOutput = kMaxOutput;
            this.kMinOutput = kMinOutput;
            this.smartCurrentLimit = 80;
            this.secondaryCurrentLimit = 0;
        }

 
    }

    public SPARKMAX_Controller build() {
        m_motor = new SparkMax(deviceID, mtype);
        m_motorConfig.idleMode(idle);
        m_motorConfig.follow(masterID);
        m_motorConfig.inverted(is_inverted);
        m_motorConfig.closedLoop.velocityFF(Constants.DriveConstants.revkff);
        m_motorConfig.secondaryCurrentLimit(secondaryCurrentLimit);
        m_motorConfig.smartCurrentLimit(smartCurrentLimit);
        m_motorConfig.encoder.positionConversionFactor(pfactor);
        m_motorConfig.encoder.velocityConversionFactor(vfactor);
        m_motorConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder);
       
        m_motor.configure(m_motorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_closedLoopController = m_motor.getClosedLoopController();
        m_encoder = m_motor.getEncoder();
      
    
     
    
        return this;
    }

    public SPARKMAX_Controller with_ID(int deviceID) {
        this.deviceID = deviceID;
        return this;
    }

    public SPARKMAX_Controller positonFactor(double pfactor){
        this.pfactor = pfactor;
        return this;
    }
    public SPARKMAX_Controller velocityFactor(double vfactor){
        this.vfactor = vfactor;
        return this;
    }


    public SPARKMAX_Controller with_MotorType(MotorType mtype) {
        this.mtype = mtype;
        return this;
    }

    public SPARKMAX_Controller with_IdleMode(IdleMode idle) {
        this.idle = idle;
        return this;
    }
    public SPARKMAX_Controller follow(int masterID){
        this.masterID = masterID;
        return this;
    }

    public SPARKMAX_Controller with_is_inverted(Boolean is_inverted) {
        this.is_inverted = is_inverted;
        return this;
    }

    public SPARKMAX_Controller with_PIDconfig(SparkConfig config) {
        this.m_motorConfig.closedLoop.p(config.kP);
        this.m_motorConfig.closedLoop.i(config.kI); 
        this.m_motorConfig.closedLoop.d(config.kD);
        this.m_motorConfig.closedLoop.iZone(config.kIz);
        this.m_motorConfig.closedLoop.velocityFF(config.kFF);
        this.m_motorConfig.closedLoop.maxMotion.maxVelocity(config.maxv);
        this.m_motorConfig.closedLoop.maxMotion.maxAcceleration(config.maxa);
        this.m_motorConfig.closedLoop.minOutput(config.kMinOutput);
        this.m_motorConfig.closedLoop.maxOutput(config.kMaxOutput);
        return this;
    }

    public void setPositionControl(double setpoint) {
        m_closedLoopController.setReference(setpoint / 360,ControlType.kPosition);
    }

    public void setVelocityControl(double Velocity,double kff) {
        m_closedLoopController.setReference(Velocity, ControlType.kVelocity,ClosedLoopSlot.kSlot0,kff);
    }
    public void setPosition(double Pos) {
        m_encoder.setPosition(Pos);
    }

    public void setMAXMotionPositionControl(double setpoint) {
        m_closedLoopController.setReference(setpoint / 360,ControlType.kMAXMotionPositionControl);
    }

    public void setMAXMotionVelocityControl(double Velocity) {
        m_closedLoopController.setReference(Velocity, ControlType.kMAXMotionVelocityControl);
    }

    public void set(double power) {
        m_motor.set(power);
    }
    public void setVoltage(double volts) {
        m_motor.setVoltage(volts);
    }
    public double get() {
        return m_motor.get();
    }

    public void setInverted(boolean bool) {
        m_motorConfig.inverted(bool);
    }

    public double getPosition() {
        return m_encoder.getPosition();
    }

    public double getVelocity() {
        return m_encoder.getVelocity();
    }
    public SparkMax returnm() {
       return m_motor;
    }

    public double getMotorCurrent(){
        return m_motor.getOutputCurrent();
    }
   



    public void setClosedLoopOutputRange(double minOutput, double maxOutput) {
       m_motorConfig.closedLoop.minOutput(minOutput) ;
       m_motorConfig.closedLoop.maxOutput(maxOutput);
    }

    public void setMaxMotion(double maxVelocity, ClosedLoopSlot slotID) {
        m_motorConfig.closedLoop.maxMotion.maxVelocity(maxVelocity, slotID);
        m_motorConfig.closedLoop.maxMotion.maxAcceleration(1500, slotID);
        m_motorConfig.closedLoop.maxMotion.allowedClosedLoopError(0.1,slotID);
        m_motorConfig.closedLoop.maxMotion.positionMode(null, slotID);

    }

    public void setClosedLoopRampRate(double rampRate) {
        m_motorConfig.closedLoopRampRate(rampRate);
    }
    public void stopfollow(){
        m_motorConfig.disableFollowerMode();
    }
}
