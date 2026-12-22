package org.firstinspires.ftc.teamcode.competition;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.DrivetrainHardware;

@Autonomous(name = "AutoLeavePark")
public class AutoLeavePark extends LinearOpMode{
    DrivetrainHardware robot;
    @Override
    public void runOpMode() {
        // Connect and prepare the robot hardware
        robot = new DrivetrainHardware(this);
        robot.initialize();

        waitForStart();

        if (opModeIsActive()){
            robot.driveStraight(40,0.3);
            robot.driveSide(-5,0.3);
        }
    }
}