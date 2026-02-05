package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.IntakeConstants;
import frc.robot.Constants.OIConstants;
import frc.robot.Constants.ShooterConstants;
import frc.robot.commands.IntakeCommand;
import frc.robot.commands.ShootCommand;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.ShooterSubsystem;

public class RobotContainer {

  private final IntakeSubsystem intake = new IntakeSubsystem();
  private final ShooterSubsystem shooter = new ShooterSubsystem();


  private final CommandXboxController controllerOne =
    new CommandXboxController(OIConstants.kControllerPort_0);

  
  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    controllerOne.leftTrigger().whileTrue(new IntakeCommand(intake, false));
    controllerOne.rightTrigger().whileTrue(new ShootCommand(shooter, intake, 3000, false));
    // controllerOne.leftBumper().whileTrue(new IntakeCommand(intake, false));
    // controllerOne.rightBumper().whileTrue(new ParallelCommandGroup(
    //     // new RunCommand(() -> intake.agitateFuel(true), intake), 
    //     new InstantCommand(() -> shooter.setShooterVelocity(ShooterConstants.kTestShooterVelocityRPM)), 
    //     new RunCommand(() -> shooter.kickFuel(true), shooter)
    //   ));
    controllerOne.a().onTrue(new InstantCommand(() -> intake.setIntakePosition(45)));
    controllerOne.b().onTrue(new InstantCommand(() -> intake.setIntakePosition(90)));
    controllerOne.x().onTrue(new InstantCommand(() -> shooter.setShooterVelocity(3000), shooter)).
      onFalse(new InstantCommand(() -> shooter.setShooterVelocity(0), shooter));
    controllerOne.y().onTrue(new InstantCommand(() -> intake.setIntakePosition(10)));
  }

  // private boolean leftTrigger() {
  //   return copilotController.getRawAxis(2) > 0.75;
  // }
  // private boolean rightTrigger() {
  //   return copilotController.getRawAxis(3) > 0.75;
  // }
  // private boolean R1Down() {
  //   return copilotController.getRawAxis(5) > 0.75;
  // }
  // private boolean R1Up() {
  //   return copilotController.getRawAxis(5) < -0.75;
  // }
  // private boolean R1Left(){
  //   return copilotController.getRawAxis(4) < -0.75;
  // }
  // private boolean R1Right(){
  //   return copilotController.getRawAxis(4) > 0.75;
  // }
  // private boolean L1Down() {
  //   return copilotController.getRawAxis(1) > 0.75;
  // }
  // private boolean L1Up() {
  //   return copilotController.getRawAxis(1) < -0.75;
  // }


  public Command getAutonomousCommand() {

    return null;
  }

}
