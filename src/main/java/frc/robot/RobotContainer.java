package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.Swerve;
import swervelib.SwerveInputStream;
public class RobotContainer {
    private final CommandXboxController driverController = new CommandXboxController(
        Constants.Operator.kDriverControllerPort
    );

    public final Swerve swerve = new Swerve();

    SwerveInputStream driveAngularVelocity = SwerveInputStream.of(
        swerve.getSwerveDrive(),
        () -> driverController.getLeftY() * -1,
        () -> driverController.getLeftX() * -1)
        .withControllerRotationAxis(driverController::getRightX)
        .deadband(Constants.Operator.stickDeadband)
        .scaleTranslation(0.8)
        .allianceRelativeControl(true);

    SwerveInputStream driveDirectAngle = driveAngularVelocity
        .copy()
        .withControllerHeadingAxis(driverController::getRightX, driverController::getRightY)
        .headingWhile(true);

        Command driveFieldOrientedDirectAngle = swerve.driveFieldOriented(driveDirectAngle);
        Command driveFieldOrientedAngularVelocity = swerve.driveFieldOriented(driveAngularVelocity);

    public RobotContainer() {
        configureBindings();

        swerve.setDefaultCommand(driveFieldOrientedAngularVelocity);
    }

    private void configureBindings() {
    }

    public Command getAutonomousCommand() {
        return Commands.print("No autonomous command configured");
    }
}
