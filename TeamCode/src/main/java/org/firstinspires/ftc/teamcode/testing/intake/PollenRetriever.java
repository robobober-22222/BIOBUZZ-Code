package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "TeleOp Pollen Retriever")
public class PollenRetriever extends LinearOpMode {

    Servo IntakeServoLeft;
    Servo IntakeServoRight;
    double positionLeft = 0;
    double positionRight = 0;
// 0.525 servo Left
// ??? servo Right

    @Override
    public void runOpMode() {
        IntakeServoLeft = hardwareMap.get(Servo.class, "IntakeServoLeft");
        IntakeServoRight = hardwareMap.get(Servo.class,"IntakeServoRight");

        IntakeServoRight.setDirection(Servo.Direction.REVERSE);


        IntakeServoLeft.scaleRange(-1,1);
        IntakeServoLeft.setPosition(0);

        IntakeServoRight.scaleRange(-1,1);
        IntakeServoRight.setPosition(0);
        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.aWasPressed()){
                positionLeft = 0;
                positionRight = 0;
            } else if (gamepad1.bWasPressed()) {
                positionLeft = 0.525;
                positionRight = 0.525;
            }
            IntakeServoLeft.setPosition(positionLeft);
            IntakeServoRight.setPosition(positionRight);

            telemetry.addData("ServoLeft",IntakeServoLeft.getPosition());
            telemetry.addData("ServoRight",IntakeServoRight.getPosition());
            telemetry.update();

            sleep(100);
        }
        // IntakeServoLeft.setPosition(0); if works correctly.
        // IntakeServoRight.setPosition(0);
    }
}
