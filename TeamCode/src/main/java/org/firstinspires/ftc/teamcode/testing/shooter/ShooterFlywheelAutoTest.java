package org.firstinspires.ftc.teamcode.testing.shooter;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.ShooterHardware;

@Autonomous(name = "Shooter Flywheel Test Auto Test", group = "testing")
public class ShooterFlywheelAutoTest extends LinearOpMode {
    ShooterHardware shooter;
    boolean shooterIsActive = true;
    double power = 0;

    public void runOpMode() {
        // Connect and prepare the hardware
        shooter = new ShooterHardware(this);
        shooter.initialize();

        waitForStart();

        while (opModeIsActive()) {
            // ------ Toggle Shooter ------
            if (gamepad1.xWasPressed()) {
                shooterIsActive = !shooterIsActive;
            }
            // ------ Speed Selection ------
            if (gamepad1.yWasPressed()) {
                power += 0.1;
            }
            if (gamepad1.aWasPressed()) {
                power -= 0.1;
            }
            if (gamepad1.dpad_up) {
                power += 0.01;
            }
            if (gamepad1.dpad_down) {
                power -= 0.01;
            }
            // ------ Rotate Flywheel ------
            if (shooterIsActive) {
                shooter.flywheel.setPower(power);
            } else {
                shooter.flywheel.setPower(0);
            }

            // ====== TELEMETRY ======
            telemetry.addLine("x = toggle flywheel (when the flywheel is disabled the power can be changed but will not be applied to the flywheel.");
            telemetry.addLine("y/a = +-0.1");
            telemetry.addLine("dpad up/down = +-0.01");
            telemetry.addData("Flywheel is Enabled", shooterIsActive);
            telemetry.addData("Power", power);
            telemetry.update();
        }
    }
}
