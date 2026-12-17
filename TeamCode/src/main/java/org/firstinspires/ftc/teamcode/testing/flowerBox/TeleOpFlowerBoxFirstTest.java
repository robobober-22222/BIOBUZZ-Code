package org.firstinspires.ftc.teamcode.testing.flowerBox;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.hardware.FlowerBoxHardware;
// tip is opposite 1 is down
@TeleOp(name = "TeleOp Flower Box First Test")
public class TeleOpFlowerBoxFirstTest extends LinearOpMode {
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
            if (gamepad1.dpadDownWasPressed()) {
                robot.servoTurn(0.09);
            }
            if (gamepad1.dpadLeftWasPressed()) {
                robot.servoTurn(-0.09);
            }
            if (gamepad1.dpadUpWasPressed()) {
                robot.servoTurn(0);
            }
            // ------ Slider Movement ------
            if (gamepad1.aWasPressed()) {
                robot.slide(0,0.4);
                robot.flowerEncoder();
            }
            if (gamepad1.xWasPressed()) {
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