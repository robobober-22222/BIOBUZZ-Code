package org.firstinspires.ftc.teamcode.setup;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Shooter Flywheel Setup", group = "Setup")
public class ShooterFlywheelSetup extends LinearOpMode {
    private DcMotor flywheel;
    double power = 0;
    boolean shooterIsActive = true;
    boolean stickControls = false; // false for buttons

    public void runOpMode() {
        flywheel = hardwareMap.get(DcMotor.class, "flywheel");
        flywheel.setDirection(DcMotorSimple.Direction.FORWARD);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        telemetry.addLine("Ready");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.xWasPressed()) {
                shooterIsActive = !shooterIsActive;
            }
            if (gamepad1.bWasPressed()) {
                stickControls = !stickControls;
            }
            if (!stickControls) {
                if (gamepad1.yWasPressed()) {
                    power += 0.05;
                } else if (gamepad1.aWasPressed()) {
                    power -= 0.5;
                }
            } else {
                power = gamepad1.left_stick_y;
            }
            if (shooterIsActive) {
                flywheel.setPower(power);
            } else {
                flywheel.setPower(0);
            }

            // ====== TELEMETRY ======
            telemetry.addData("Shooter is active", shooterIsActive);
            telemetry.addData("Stick controls", stickControls);
            telemetry.addData("Power", power);
            telemetry.update();
        }
    }
}
