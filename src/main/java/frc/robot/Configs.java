package frc.robot;

import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.AbsoluteEncoderConfig;
import com.revrobotics.spark.config.SparkMaxConfig;

import frc.robot.Constants.IntakeConstants;
import frc.robot.Constants.ShooterConstants;


public final class Configs {

    public static final class ShooterMaxConfig {

        public static final SparkMaxConfig shooterConfig = new SparkMaxConfig();
        public static final SparkMaxConfig follwerConfig = new SparkMaxConfig();
        public static final SparkMaxConfig kickerConfig = new SparkMaxConfig();

        static{
                shooterConfig
                        .idleMode(IdleMode.kCoast)
                        .inverted(true)
                        .smartCurrentLimit(40)
                        .voltageCompensation(12);
                shooterConfig.closedLoop.feedForward
                        .kV(2e-4);
                shooterConfig.closedLoop
                        .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                        .pid(1.25e-4, 0e-4, 0)
                        .iZone(0.2)
                        .outputRange(-1, 1);

                follwerConfig
                        .idleMode(IdleMode.kCoast)
                        .smartCurrentLimit(40)
                        .voltageCompensation(12)
                        .follow(ShooterConstants.kShooterCANID, true);
                follwerConfig.closedLoop.feedForward
                        .kV(2e-4);
                follwerConfig.closedLoop
                        .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                        .pid(1.25e-4, 0, 0)
                        .outputRange(-1, 1);
                
                kickerConfig
                        .idleMode(IdleMode.kBrake)
                        .smartCurrentLimit(40)
                        .voltageCompensation(12);
                kickerConfig.closedLoop
                        .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                        .pid(0.7, 0, 0)
                        .outputRange(-0.7, 0.7);
                }
        }

        public static final class IntakeConfigs {
        
                public static final SparkMaxConfig indexerConfigs = new SparkMaxConfig();
                public static final SparkMaxConfig intakeConfigs = new SparkMaxConfig();
                public static final SparkMaxConfig intakeRollerConfigs = new SparkMaxConfig();

                static {
                        indexerConfigs
                                .idleMode(IdleMode.kCoast)
                                .inverted(true)
                                .smartCurrentLimit(40)
                                .voltageCompensation(12);
                        indexerConfigs.closedLoop
                                .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                                .pid(0.8, 0, 0)
                                .outputRange(-0.8, 0.8);

                        intakeConfigs
                                .idleMode(IdleMode.kCoast)
                                .inverted(true)
                                .smartCurrentLimit(40)
                                .voltageCompensation(12);
                        intakeConfigs.absoluteEncoder
                                .positionConversionFactor(360)
                                .velocityConversionFactor(360 / 60.0)
                                .apply(AbsoluteEncoderConfig.Presets.REV_ThroughBoreEncoder);
                        intakeConfigs.softLimit
                                .forwardSoftLimit(IntakeConstants.kIntakeFinalPosition)
                                .forwardSoftLimitEnabled(true)
                                .reverseSoftLimit(IntakeConstants.kIntakeInitialPosition)
                                .reverseSoftLimitEnabled(true);
                        intakeConfigs.closedLoop.feedForward
                                .kV(0.0005);
                        //         .kG(0.9); // 2.0
                                // .kCos();
                        intakeConfigs.closedLoop
                                .feedbackSensor(FeedbackSensor.kAbsoluteEncoder)
                                .pid(0.0015, 0e-5, 0, ClosedLoopSlot.kSlot0)
                                .iZone(0.1, ClosedLoopSlot.kSlot0)
                                .pid(0.0015, 0e-5, 0)
                                .iZone(0.1)
                                .outputRange(-0.8, 0.8);

                        intakeRollerConfigs
                                .idleMode(IdleMode.kBrake)
                                .smartCurrentLimit(25)
                                .voltageCompensation(12);
                        intakeRollerConfigs.closedLoop
                                .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                                .pid(0.8, 0, 0)
                                .outputRange(-1, 1);
                }
        }
}

        // public static final class IntakeConfigs {
        
        //         public static final SparkMaxConfig indexerConfigs = new SparkMaxConfig();
        //         public static final SparkMaxConfig intakeConfigs = new SparkMaxConfig();
        //         public static final SparkMaxConfig intakeRollerConfigs = new SparkMaxConfig();

        //         static {
        //                 indexerConfigs
        //                         .idleMode(IdleMode.kCoast)
        //                         .inverted(true)
        //                         .smartCurrentLimit(40)
        //                         .voltageCompensation(12);
        //                 indexerConfigs.closedLoop
        //                         .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        //                         .pid(0.8, 0, 0)
        //                         .outputRange(-0.8, 0.8);

        //                 intakeConfigs
        //                         .idleMode(IdleMode.kCoast)
        //                         // .inverted(true)
        //                         .smartCurrentLimit(40)
        //                         .voltageCompensation(12);
        //                 intakeConfigs.encoder
        //                         // .inverted(false)
        //                         .positionConversionFactor(360 / 25.0)
        //                         .velocityConversionFactor((360 / 25.0) / 60.0);
        //                         // .apply(AbsoluteEncoderConfig.Presets.REV_ThroughBoreEncoder);
        //                 intakeConfigs.softLimit
        //                         .forwardSoftLimit(IntakeConstants.kIntakeFinalPosition)
        //                         .forwardSoftLimitEnabled(true)
        //                         .reverseSoftLimit(IntakeConstants.kIntakeInitialPosition)
        //                         .reverseSoftLimitEnabled(true);
        //                 intakeConfigs.closedLoop.feedForward
        //                         .kV(0.0005);
        //                 //         .kG(0.9); // 2.0
        //                         // .kCos();
        //                 intakeConfigs.closedLoop
        //                         .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        //                         .pid(0.0015, 0e-5, 0, ClosedLoopSlot.kSlot0)
        //                         .iZone(0.1, ClosedLoopSlot.kSlot0)
        //                         .pid(0.0015, 0e-5, 0)
        //                         .iZone(0.1)
        //                         .outputRange(-0.8, 0.8);

        //                 intakeRollerConfigs
        //                         .idleMode(IdleMode.kBrake)
        //                         .smartCurrentLimit(25)
        //                         .voltageCompensation(12);
        //                 intakeRollerConfigs.closedLoop
        //                         .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        //                         .pid(0.8, 0, 0)
        //                         .outputRange(-1, 1);
        //         }
        // }

