package bot.den.orange.opmode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import bot.den.orange.Constants;
import bot.den.orange.subsystems.Drive;
import bot.den.orange.subsystems.Intake;
import bot.den.orange.subsystems.Shooter;

@TeleOp(name = "Dual Controller Teleop", group = "Denbot")
public class DualControlTeleop extends OpMode {
    private final Drive drive = new Drive(telemetry);
    private final Shooter shooter = new Shooter(telemetry);
    private final Intake intake = new Intake(telemetry);

    @Override
    public void init() {
        drive.init(hardwareMap);
        shooter.init(hardwareMap);
        intake.init(hardwareMap);

        telemetry.addData("Status", "Initialized");
    }


    @Override
    public void loop() {
        drive.arcadeDrive(-gamepad1.left_stick_y, gamepad1.right_stick_x);

        if (gamepad2.triangle) {
            shooter.startLauncher();
        } else if (gamepad2.cross) {
            shooter.stopLauncher();
        }

        if (gamepad1.left_bumper) {
            shooter.shoot();
            intake.intake();
        } else if (gamepad1.leftBumperWasPressed()) {
            shooter.stop();
            intake.stopIntake();
        }

        if (gamepad1.right_bumper) {
            intake.intake();
        } else if (gamepad2.left_trigger > 0.5) {
            intake.outtake();
        } else {
            intake.stopIntake();
        }

        if (gamepad2.dpadDownWasPressed()) {
            shooter.setTargetSpeed(Constants.Shooter.shooterSpeedFar);
        } else if (gamepad2.dpadUpWasPressed()) {
            shooter.setTargetSpeed(Constants.Shooter.shooterSpeedClose);
        }

        if (gamepad2.squareWasPressed()) {
            shooter.startPinwheel();
        } else if (gamepad2.shareWasReleased()) {
            shooter.stopPinwheel();
        }

        drive.showTelemetry();
        shooter.showTelemetry();
        intake.showTelemetry();
    }

}
