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
    boolean intakeRetriever;
    @Override
    public void runOpMode() {
        // ======== SERVO SETUP ========
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        waitForStart();
        while (opModeIsActive()) {
            if(gamepad2.b){
                if (intakeRetriever) {
                    robot.upPollenRetrieval(); intakeRetriever = false;
                } else {
                    robot.downPollenRetrieval(); intakeRetriever = true;
                }
            }
        }
    }
}