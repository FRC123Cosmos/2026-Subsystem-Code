// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {

    public static final class OIConstants {
        public static final int kControllerPort_0 = 0;
        public static final double kDriveDeadband = 0.05;
    }

    public static final class LEDConstants {
        public static final int kLEDBarPWM = 9;
        public static final int ledLength = 40;
        public static final int ledBufferLength = 40;
    }

    public static final class ShooterConstants {
        public static final int kShooterCANID = 9;
        public static final int kShooterFollowerCANID = 10;
        public static final int kKickerCANID = 11;

        public static final double kickerKickSpeed = 0.5;

        public static final double kShooterSpeedDeadband = 300;

        public static final double kTestShooterVelocityRPM = 1000;
    }

    public static final class IntakeConstants {
        public static final int kIndexerCANID = 12;
        public static final int kIntakeCANID = 13;
        public static final int kIntakeRollerCANID = 14;

        public static final double kIntakeGearReduction = 25;
        public static final double kIntakeRollerGearReduction = 5;

        public static final double kIntakePositionDeadband = 1;

        public static final double kS = 0;
        public static final double kV = 0;
        public static final double kG = 3.5;


        public static final double kIntakeInitialPosition = 0;
        public static final double kIntakeFinalPosition = 115;

        public static final double indexerSpeed = 0.8;
        public static final double intakeSpeed = 0.75;
        public static final double indexerUnjamSpeed = -0.3;
        public static final double intakeRollerAgitationSpeed = 0.3;
    }
  }
