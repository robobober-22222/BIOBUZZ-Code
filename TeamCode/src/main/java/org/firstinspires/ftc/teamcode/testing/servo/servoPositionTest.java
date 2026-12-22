package org.firstinspires.ftc.teamcode.testing.servo;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Servo Position Test")
public class servoPositionTest extends LinearOpMode {
    private Servo testServo;
    double servoPos = 0;

    public void runOpMode() {
        testServo = hardwareMap.servo.get("flowerBoxTip");
        testServo.setPosition(0);
        testServo.setDirection(Servo.Direction.FORWARD);
        telemetry.addLine("Ready");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // ====== SNAP TO LIMIT ======
            if (gamepad1.dpad_up) {
                servoPos = 1;
            } else if (gamepad1.dpad_down) {
                servoPos = 0;
            }
            // ======== 0.1 ADJUSTMENT ========
            if (gamepad1.yWasPressed() && servoPos <= 0.9) {
                servoPos += 0.1;
            } else if (gamepad1.aWasPressed() && servoPos > 0.1) {
                servoPos -= 0.1;
            }
            // ======== 0.01 ADJUSTMENT ========
            if (gamepad1.bWasPressed() && servoPos <= 0.99) {
                servoPos += 0.01;
            } else if (gamepad1.xWasPressed() && servoPos > 0.01) {
                servoPos -= 0.01;
            }

            testServo.setPosition(servoPos);

            // ====== TELEMETRY ======
            telemetry.addLine("D-pad up/down = 1/0, y/b = +/-0.1, x/a = +/-0.01");
            telemetry.addData("Position", testServo.getPosition());
            telemetry.update();
        }
    }
}
