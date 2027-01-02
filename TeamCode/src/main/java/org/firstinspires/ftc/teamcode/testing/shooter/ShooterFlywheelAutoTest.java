package org.firstinspires.ftc.teamcode.testing.shooter;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.ShooterHardware;

@Autonomous(name = "Shooter Flywheel Auto Test", group = "testing")
public class ShooterFlywheelAutoTest extends LinearOpMode {
    ShooterHardware shooter;
    double timer = 10; // 10 seconds, 10000ms

    public void runOpMode() {
        // Connect and prepare the hardware
        shooter = new ShooterHardware(this);
        shooter.initialize();

        waitForStart();

        if (opModeIsActive()) {
            shooter.activateShooter();
            while (timer >= 0) {
                sleep(1000);
                timer -= 1;
                telemetry.addData("Seconds until break", timer);
                telemetry.addData("Flywheel power", shooter.flywheel.getPower());
                telemetry.update();
            }
            shooter.deactivateShooter();

            telemetry.addLine("Finished.");
            telemetry.update();
        }
    }
}
