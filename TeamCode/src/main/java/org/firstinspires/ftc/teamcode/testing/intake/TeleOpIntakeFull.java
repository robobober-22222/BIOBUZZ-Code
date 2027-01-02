package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@TeleOp(name = "TeleOp Intake Full")
public class TeleOpIntakeFull extends LinearOpMode {
    IntakeHardware robot;
    boolean intakeRetriever;
    boolean intakeSeparator;
    @Override
    public void runOpMode(){
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        waitForStart();
        while(opModeIsActive()){
            if(gamepad2.b){
                if (intakeRetriever) {
                    robot.upPollenRetrieval(); intakeRetriever = false;
                } else {
                    robot.downPollenRetrieval(); intakeRetriever = true;
                }
            }
            if(gamepad2.x){
                if (intakeSeparator) {
                    robot.closeServoSeparator(); intakeSeparator = false;
                } else {
                    robot.openServoSeparator(); intakeSeparator = true;
                }
            }
            double intakeRotate = -gamepad1.left_stick_y;
            robot.intakeStart(intakeRotate);
        }
    }
}
