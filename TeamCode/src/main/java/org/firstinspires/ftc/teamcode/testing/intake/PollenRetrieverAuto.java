package org.firstinspires.ftc.teamcode.testing.intake;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;
@Autonomous(name = "Pollen Retriever Auto")
public class PollenRetrieverAuto extends LinearOpMode {
    IntakeHardware robot;
    @Override
    public void runOpMode(){
        robot = new IntakeHardware(this);
        robot.intakeInitialize();
        waitForStart();
        robot.upPollenRetrieval();
        sleep(3000);
        robot.downPollenRetrieval();
    }
}
