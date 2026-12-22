package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Servo Right Teleop")
public class ServoRightTeleOp extends LinearOpMode {

    Servo IntakeServoRight;
    double position = 0;
// 0.525 servo down

    @Override
    public void runOpMode() {
        IntakeServoRight = hardwareMap.get(Servo.class, "IntakeServoRight");
        IntakeServoRight.setDirection(Servo.Direction.FORWARD);
        IntakeServoRight.scaleRange(-1,1);
        IntakeServoRight.setPosition(0);
        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.aWasPressed()){
                position -= 0.05;
            } else if (gamepad1.bWasPressed()) {
                position += 0.05;
            }
            IntakeServoRight.setPosition(position);
            telemetry.addData("ServoRight",IntakeServoRight.getPosition());
            telemetry.update();
            sleep(100);
        }
    }
}
