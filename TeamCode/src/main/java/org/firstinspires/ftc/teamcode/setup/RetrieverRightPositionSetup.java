package org.firstinspires.ftc.teamcode.setup;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Retriever Right Setup", group = "Setup")
public class RetrieverRightPositionSetup extends LinearOpMode {
    private Servo servo;
    double servoPos = 0;

    public void runOpMode() {
        servo = hardwareMap.servo.get("IntakeServoRight");
        servo.setPosition(0);
        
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

            servo.setPosition(servoPos);

            // ====== TELEMETRY ======
            telemetry.addLine("D-pad up/down = 1/0, y/b = +/-0.1, x/a = +/-0.01");
            telemetry.addData("Position", servo.getPosition());
            telemetry.update();
        }
    }
}
