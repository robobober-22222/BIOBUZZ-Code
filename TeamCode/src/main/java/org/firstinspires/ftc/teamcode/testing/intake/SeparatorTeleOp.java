package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@TeleOp(name = "Separator TeleOp")
public class SeparatorTeleOp extends LinearOpMode {
    IntakeHardware robot;
// 0.525 servo down

    @Override
    public void runOpMode() {
        waitForStart();
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        while (opModeIsActive()) {
            if (gamepad1.y){
                robot.closeServoSeparator();
            }
            else if (gamepad1.x){
                robot.openServoSeparator();
            }
            sleep(100);
        }
    }
}