package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@TeleOp(name = "TeleOp Intake Full")
public class TeleOpIntakeFull extends LinearOpMode {
    IntakeHardware robot;

    @Override
    public void runOpMode(){
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        waitForStart();
        while(opModeIsActive()){
            if(gamepad1.a){
                robot.upPollenRetriveal();
            }
            else if(gamepad1.b){
                robot.downPollenRetriveial();
            }
            else if(gamepad1.y){
                robot.closeServoSeperator();
            }
            else if(gamepad1.x){
                robot.openServoSeperator();
            }
            double intakeRotate = -gamepad1.left_stick_y;
            robot.intakeStart(intakeRotate);
        }
    }
}
