package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Servo Left TeleOp")
public class ServoLeftTeleop extends LinearOpMode {

    Servo IntakeServoLeft;
    double position = 0;
// 0.525 servo down

    @Override
    public void runOpMode() {
        IntakeServoLeft = hardwareMap.get(Servo.class, "IntakeServoLeft");
        IntakeServoLeft.setDirection(Servo.Direction.FORWARD);
        IntakeServoLeft.scaleRange(-1,1);
        IntakeServoLeft.setPosition(0);
        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.aWasPressed()){
                position -= 0.05;
            } else if (gamepad1.bWasPressed()) {
                position += 0.05;
            }
            IntakeServoLeft.setPosition(position);
            telemetry.addData("ServoLeft",IntakeServoLeft.getPosition());
            telemetry.update();
            sleep(100);
        }
    }
}