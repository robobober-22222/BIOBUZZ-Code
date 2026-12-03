package org.firstinspires.ftc.teamcode.testing.intake;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Seperator TeleOp")
public class SeperatorTeleOp extends LinearOpMode {

    Servo SeperatorServo;
    double position = 0;
// 0.525 servo down

    @Override
    public void runOpMode() {
        SeperatorServo = hardwareMap.get(Servo.class, "SeperatorServo");
        SeperatorServo.scaleRange(-1,1);
        SeperatorServo.setPosition(0);
        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.aWasPressed()) {
                position -= 0.05;
            } else if (gamepad1.bWasPressed()) {
                position += 0.05;
            }
            SeperatorServo.setPosition(position);
            telemetry.addData("Servo Seperator",SeperatorServo.getPosition());
            telemetry.update();
            sleep(100);
        }
    }
}
