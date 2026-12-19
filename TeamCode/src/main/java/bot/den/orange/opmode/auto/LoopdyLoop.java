package bot.den.orange.opmode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import bot.den.orange.subsystems.Drive;
import bot.den.orange.subsystems.Intake;
import bot.den.orange.subsystems.Shooter;

@Autonomous(name = "ShootDrivePark", group = "Orange", preselectTeleOp = "BaseTeleop")
public class LoopdyLoop extends OpMode {
    enum AutoState {
        DRIVE_A,
        TURN_A,
        DRIVE_B,
        TURN_B,
        DRIVE_C,
        TURN_C,
        SHOOT,
        TURN_D,
        DRIVE_D,
        TURN_E,
        DRIVE_E,
        TURN_F,
        END
    }

    private final Drive drive = new Drive(telemetry);
    private final Shooter shooter = new Shooter(telemetry);
    private final Intake intake = new Intake(telemetry);
    private AutoState state = AutoState.DRIVE_A;
    private final ElapsedTime shotTimer = new ElapsedTime();

    @Override
    public void init() {
        drive.init(hardwareMap);
        drive.resetEncoders();
        shooter.init(hardwareMap);
        intake.init(hardwareMap);
    }

    @Override
    public void loop() {
        switch (state) {
            case DRIVE_A:
                if (drive.drive(30, DistanceUnit.INCH)) {
                    drive.resetEncoders();
                    state = AutoState.TURN_A;
                }

                break;
            case TURN_A:
                if (drive.rotate(90, AngleUnit.DEGREES)) {
                    drive.resetEncoders();
                    state = AutoState.DRIVE_B;
                }
                break;
            case DRIVE_B:
                if (drive.drive(24, DistanceUnit.INCH)) {
                    drive.resetEncoders();
                    state = AutoState.TURN_B;
                }
                break;
            case TURN_B:
                if (drive.rotate(-90, AngleUnit.DEGREES)) {
                    drive.resetEncoders();
                    state = AutoState.DRIVE_C;
                }
                break;
            case DRIVE_C:
                if (drive.drive(18, DistanceUnit.INCH)) {
                    drive.resetEncoders();
                    state = AutoState.TURN_C;
                }
                break;
            case TURN_C:
                if (drive.rotate(-90, AngleUnit.DEGREES)) {
                    drive.resetEncoders();
                    state = AutoState.SHOOT;
                    shotTimer.reset();
                }
                break;
            case SHOOT:
                shooter.startLauncher();
                if (shotTimer.seconds() > 7) {
                    shooter.stopLauncher();
                    drive.resetEncoders();
                    state = AutoState.TURN_D;
                }
                break;
            case TURN_D:
                if (drive.rotate(-90, AngleUnit.DEGREES)) {
                    drive.resetEncoders();
                    state = AutoState.DRIVE_D;
                }
                break;
            case DRIVE_D:
                if (drive.drive(35, DistanceUnit.INCH)) {
                    drive.resetEncoders();
                    state = AutoState.TURN_E;
                }
                break;
            case TURN_E:
                if (drive.rotate(90, AngleUnit.DEGREES)) {
                    drive.resetEncoders();
                    state = AutoState.DRIVE_E;
                }
                break;
            case DRIVE_E:
                if (drive.drive(72, DistanceUnit.INCH)) {
                    drive.resetEncoders();
                    state = AutoState.TURN_F;
                }
                break;
            case TURN_F:
                if (drive.rotate(-90, AngleUnit.DEGREES)) {
                    drive.resetEncoders();
                    state = AutoState.END;
                }
        }
    }
}
