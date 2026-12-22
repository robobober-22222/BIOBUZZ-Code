package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@Autonomous(name = "Separator Auto")
public class SeparatorAuto extends LinearOpMode {
    IntakeHardware robot;
    @Override
    public void runOpMode(){
        waitForStart();
        robot = new IntakeHardware(this);
        robot.intakeInitialize();

        robot.closeServoSeparator();
        sleep(2000);
        robot.openServoSeparator();
    }
}
