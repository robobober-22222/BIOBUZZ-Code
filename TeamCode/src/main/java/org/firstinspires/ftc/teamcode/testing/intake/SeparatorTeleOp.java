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
    boolean intakeSeparator;
    @Override
    public void runOpMode() {
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        waitForStart();
        while (opModeIsActive()) {
            if(gamepad2.x){
                if (intakeSeparator) {
                    robot.closeServoSeparator(); intakeSeparator = false;
                } else {
                    robot.openServoSeparator(); intakeSeparator = true;
                }
            }
            sleep(100);
        }
    }
}