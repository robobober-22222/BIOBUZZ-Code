package org.firstinspires.ftc.teamcode.testing.intake;

import com.pedropathing.paths.curves.Line;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@TeleOp(name = "Pollen Retriever_Wheel Intake")
public class PollenRetriever_WheelIntake extends LinearOpMode {
    IntakeHardware robot;
    boolean intakeRetriever;
    public void runOpMode(){
        waitForStart();
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        while(opModeIsActive()){
            if(gamepad2.b){
                if (intakeRetriever) {
                    robot.upPollenRetrieval(); intakeRetriever = false;
                } else {
                    robot.downPollenRetrieval(); intakeRetriever = true;
                }
            }
                        double intakeRotate = -gamepad1.left_stick_y;
            robot.intakeStart(intakeRotate);
        }
    }
}












































































