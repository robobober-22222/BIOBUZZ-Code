package org.firstinspires.ftc.teamcode.testing.flowerBox;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "FlowerBox Test Tilt TeleOp")
public class FlowerBoxTestTiltTeleOp extends LinearOpMode {

    Servo flowerBoxTip;
    double position = 0;
//TODO: Set right positions

    @Override
    public void runOpMode() {
        flowerBoxTip = hardwareMap.get(Servo.class, "flowerBoxTip");
        flowerBoxTip.setDirection(Servo.Direction.FORWARD);
        flowerBoxTip.scaleRange(-1,1);
        flowerBoxTip.setPosition(0);
        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.aWasPressed()){
                position = 0.05;
            } else if (gamepad1.bWasPressed()) {
                position = 0.05;
            }
            flowerBoxTip.setPosition(position);
            telemetry.addData("flowerBoxTip", flowerBoxTip.getPosition());
            telemetry.update();
            sleep(100);
        }
    }
}
