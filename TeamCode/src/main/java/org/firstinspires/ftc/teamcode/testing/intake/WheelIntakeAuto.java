package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@Autonomous(name = "Wheel Intake Auto")
public class WheelIntakeAuto extends LinearOpMode {
    IntakeHardware robot;
    public void runOpMode(){
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        waitForStart();
        robot.intakeStart(0.5);
        sleep(5000);
        robot.intakeStop();
    }
}
