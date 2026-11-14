package bot.den.orange.opmode.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import bot.den.orange.subsystems.Drive;
import bot.den.orange.subsystems.Intake;
import bot.den.orange.subsystems.Shooter;

@Autonomous(name = "ShootDrivePark", group = "Orange", preselectTeleOp = "BaseTeleop" )
public class LoopdyLoop extends OpMode {
    enum AutoState{
        DRIVE_A,
        TURN_A,
        DRIVE_B,
        TURN_B,
        SHOOT,
        TURN_C,
        DRIVE_C,
        TURN_D,
        DRIVE_D,
        END
    }
    private final Drive drive = new Drive(telemetry);
    private final Shooter shooter = new Shooter(telemetry);
    private final Intake intake = new Intake(telemetry);
    private AutoState state = AutoState.DRIVE_A;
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
                if (drive.drive(30, DistanceUnit.INCH));
                drive.resetEncoders();
                state = AutoState.TURN_A;
        }
    }
}
