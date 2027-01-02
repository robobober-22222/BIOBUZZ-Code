package org.firstinspires.ftc.teamcode.testing.shooter;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.ShooterHardware;

@Autonomous(name = "Shooter Gate Servo Auto Test", group = "testing")
public class ShooterGateServoAutoTest extends LinearOpMode {
    ShooterHardware shooter;
    double timer = 10; // 10 seconds, 10000ms

    public void runOpMode() {
        // Connect and prepare the hardware
        shooter = new ShooterHardware(this);
        shooter.initialize();

        waitForStart();

        if (opModeIsActive()) {
            shooter.openShooterGate();
            while (timer >= 0) {
                sleep(1000);
                timer -= 1;
                telemetry.addData("Seconds until close", timer);
                telemetry.addData("Gate position (0-1)", shooter.shooterGate.getPosition());
                telemetry.update();
            }
            shooter.closeShooterGate();

            telemetry.addLine("Finished.");
            telemetry.update();
        }
    }
}
