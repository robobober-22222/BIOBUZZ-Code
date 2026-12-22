package org.firstinspires.ftc.teamcode.testing.flowerBox;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.hardware.FlowerBoxHardware;
//TODO: Set right positions
@TeleOp(name = "TeleOp Flower Box First Test")
public class FlowerFullTestTeleOp extends LinearOpMode {
    FlowerBoxHardware robot;

    @Override
    public void runOpMode() {
        robot = new FlowerBoxHardware(this);
        robot.flowerInitialize();

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.yWasPressed()) {
                robot.resetFlower();
            }
            // ------ Servo Movement ------
            if (gamepad1.xWasPressed()) {
                robot.servoTurn(0);
            }
            if (gamepad1.yWasPressed()) {
                robot.servoTurn(0.09);
            }
            // ------ Slider Movement ------
            if (gamepad1.aWasPressed()) {
                robot.slide(0,0.4);
                robot.flowerEncoder();
            }
            if (gamepad1.bWasPressed()) {
                robot.slide(680.4,0.4);
            }
            double sliderPower = -gamepad1.left_stick_y;
            robot.setSlidePower(sliderPower);
            idle();
            robot.flowerEncoder();
        }
        robot.stopFlower();
    }
}