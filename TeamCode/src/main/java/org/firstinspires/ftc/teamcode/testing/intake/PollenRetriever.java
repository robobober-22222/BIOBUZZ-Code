package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@TeleOp(name = "Pollen Retriever")
public class PollenRetriever extends LinearOpMode {
    IntakeHardware robot;

    @Override
    public void runOpMode() {
        // ======== SERVO SETUP ========
        waitForStart();
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        while (opModeIsActive()) {
            if (gamepad1.a) {
                robot.upPollenRetrieval();
            } else if (gamepad1.b) {
                robot.downPollenRetrieval();
            }
        }
    }
}