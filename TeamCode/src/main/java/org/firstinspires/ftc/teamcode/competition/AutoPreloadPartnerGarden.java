package org.firstinspires.ftc.teamcode.competition;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.DrivetrainHardware;

@Disabled()
public class AutoPreloadPartnerGarden extends LinearOpMode{
    DrivetrainHardware robot;
    @Override
    public void runOpMode() {
        // Connect and prepare the robot hardware
        robot = new DrivetrainHardware(this);
        robot.initialize();

        waitForStart();

        // driveRotate() cannot handle 180 degrees as an argument. Use 170 instead to account for friction.
        if (opModeIsActive()){
            sleep(2500);
            //shoot
            robot.driveStraight(5,0.5);
            robot.driveRotate(120,0.4);
            //intake
            robot.driveRotate(-120,0.4);
            //shoot
            robot.driveStraight(300,0.5);
            robot.driveRotate(83,0.4);
            robot.driveStraight(110,0.5);
            robot.driveRotate(83,0.4);
            robot.driveStraight(40,0.5);
            robot.driveStraight(-20,0.5);
            robot.driveRotate(-83,0.4);
            robot.driveStraight(100,0.5);
            robot.driveRotate(-83,0.4);
            //shoot
            robot.driveRotate(83,0.4);
            robot.driveStraight(100,0.4);
            robot.driveRotate(-83,0.4);
            robot.driveStraight(40,0.4);
            robot.driveStraight(-40,0.4);
            robot.driveRotate(-83,0.4);
            robot.driveStraight(100,0.5);
            robot.driveRotate(-83,0.4);
            //shoot
            robot.driveRotate(83,0.4);
            robot.driveStraight(90,0.5);
            robot.driveRotate(83,0.4);
            robot.driveStraight(130,0.5);
        }
    }
}