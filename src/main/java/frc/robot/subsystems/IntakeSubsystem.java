package frc.robot.subsystems;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController.ArbFFUnits;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.Unit;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Configs;
import frc.robot.Constants.IntakeConstants;
import frc.robot.utils.MathUtils;

public class IntakeSubsystem extends SubsystemBase{

    private final SparkMax kIndexerMax;
    private final SparkMax kIntakeMax;
    private final SparkMax kIntakeRollerMax;

    private final SparkClosedLoopController kIndexerController;
    private final SparkClosedLoopController kIntakeController;
    private final SparkClosedLoopController kIntakeRollerController;

    private final AbsoluteEncoder intakeEncoder;

    private double targetPosition = 0;

    private boolean agitateHigh = false;
    private boolean wasAtPosition = false;

    private ArmFeedforward feedforward;
    private double ffVolts;

    public IntakeSubsystem(){
        kIndexerMax = new SparkMax(IntakeConstants.kIndexerCANID, MotorType.kBrushless);
        kIntakeMax = new SparkMax(IntakeConstants.kIntakeCANID, MotorType.kBrushless);
        kIntakeRollerMax = new SparkMax(IntakeConstants.kIntakeRollerCANID, MotorType.kBrushless);

        kIndexerMax.configure(Configs.IntakeConfigs.indexerConfigs, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        kIntakeMax.configure(Configs.IntakeConfigs.intakeConfigs, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        kIntakeRollerMax.configure(Configs.IntakeConfigs.intakeRollerConfigs, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);


        intakeEncoder = kIntakeMax.getAbsoluteEncoder();

        feedforward = new ArmFeedforward(IntakeConstants.kS, IntakeConstants.kG, IntakeConstants.kV);

        kIndexerController = kIndexerMax.getClosedLoopController();
        kIntakeController = kIntakeMax.getClosedLoopController();
        kIntakeRollerController = kIntakeRollerMax.getClosedLoopController();
    }

    public void setIndexer(double setPoint){
        kIndexerController.setSetpoint(setPoint, ControlType.kDutyCycle);
    }

    public void setIntakeRoller(double setPoint){
        kIntakeRollerController.setSetpoint(setPoint, ControlType.kDutyCycle);
    }

    public boolean intakeAtPosition(){
        return Math.abs((intakeEncoder.getPosition()) - targetPosition) < IntakeConstants.kIntakePositionDeadband;
    }

    public double getIntakePos(){
        return intakeEncoder.getPosition();
    }

    private double getNextAgitatePosition() {
        agitateHigh = !agitateHigh;

        return agitateHigh
            ? IntakeConstants.kIntakeFinalPosition
            : 2 * IntakeConstants.kIntakeFinalPosition / 5;
    }

    public void agitateFuel(boolean runRollers){
        if (runRollers) {
            setIntakeRoller(IntakeConstants.intakeRollerAgitationSpeed);
        }

        boolean atPos = intakeAtPosition();

        if (atPos && !wasAtPosition) {
            targetPosition = getNextAgitatePosition();
        }

        wasAtPosition = atPos;
    }


    public void setIntakePosition(double position){
        targetPosition = position;
    }

    public double getFeedForwardOutput(){
        double ffAngle = MathUtils.map(getIntakePos(), 0, 95, 0, 180);

        if (getIntakePos() >= 85 || getIntakePos() <= 10) {
            return 0;
        } else {
            return feedforward.calculate(Units.degreesToRadians(ffAngle), 0);
        }
    }

    @Override
    public void periodic(){
        SmartDashboard.putNumber("Target Intake Pos", targetPosition);
        SmartDashboard.putNumber("Intake Pos", getIntakePos());

        ffVolts = getFeedForwardOutput();

        kIntakeController.setSetpoint(targetPosition, ControlType.kPosition, ClosedLoopSlot.kSlot0,
            ffVolts, ArbFFUnits.kVoltage);

        // kIntakeController.setSetpoint(targetPosition, ControlType.kPosition);
    }

}
