package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Pollen Retriever")
public class PollenRetriever extends LinearOpMode {

    Servo intakeServoLeft;
    Servo intakeServoRight;
    final double retrieverUp = 0;
    final double retrieverDown = 0.525;
    double positionLeft = retrieverUp;
    double positionRight = retrieverUp;
    

    @Override
    public void runOpMode() {
        // ======== SERVO SETUP ========
        intakeServoLeft = hardwareMap.get(Servo.class, "IntakeServoLeft");
        intakeServoRight = hardwareMap.get(Servo.class,"IntakeServoRight");
                
        intakeServoRight.setDirection(Servo.Direction.REVERSE);
        intakeServoLeft.scaleRange(-1,1);
        intakeServoRight.scaleRange(-1,1);
        
        intakeServoLeft.setPosition(0);
        intakeServoRight.setPosition(0);
        
        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.aWasPressed()){
                positionLeft = retrieverUp;
                positionRight = retrieverUp;
            } else if (gamepad1.bWasPressed()) {
                positionLeft = retrieverDown;
                positionRight = retrieverDown;
            }
            intakeServoLeft.setPosition(positionLeft);
            intakeServoRight.setPosition(positionRight);

            telemetry.addData("ServoLeft", intakeServoLeft.getPosition());
            telemetry.addData("ServoRight", intakeServoRight.getPosition());
            telemetry.update();

            sleep(50);
        }
        intakeServoLeft.setPosition(0);
        intakeServoRight.setPosition(0);
    }
}