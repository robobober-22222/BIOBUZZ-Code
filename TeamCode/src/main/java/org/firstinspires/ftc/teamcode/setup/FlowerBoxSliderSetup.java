package org.firstinspires.ftc.teamcode.setup;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.hardware.FlowerBoxHardware;

@TeleOp(name = "TeleOp Flower Box First Test")
public class FlowerBoxSliderSetup extends LinearOpMode {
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

            double sliderPower = -gamepad1.left_stick_y;
            robot.setSlidePower(sliderPower);
            idle();
            robot.flowerEncoder();
        }
        robot.stopFlower();
    }
}