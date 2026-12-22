package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@TeleOp(name = "Wheel Intake _ Separator")
public class WheelIntake_Separator extends LinearOpMode {
    IntakeHardware robot;
    boolean intakeSeparator;
    public void runOpMode() {
        waitForStart();
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        while (opModeIsActive()) {
            if (gamepad2.x) {
                if (intakeSeparator) {
                    robot.closeServoSeparator();
                    intakeSeparator = false;
                } else {
                    robot.openServoSeparator();
                    intakeSeparator = true;
                }
            }
            double intakeRotate = -gamepad1.left_stick_y;
            robot.intakeStart(intakeRotate);
        }
    }
}
