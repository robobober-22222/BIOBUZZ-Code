package org.firstinspires.ftc.teamcode.testing.drivetrain;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.hardware.DrivetrainHardware;

@Autonomous(name = "Auto Side Left Drivetrain")
public class AutoSideDrivetrainTest extends LinearOpMode {
    DrivetrainHardware robot; // We here introduce a variable robot and connect it to our hardware class
    // Now we can use all the variables that we added in our drivetrain hardware

    @Override
    public void runOpMode() {
        // Connect and prepare the robot hardware
        robot = new DrivetrainHardware(this);
        robot.initialize();

        while(opModeInInit()){
            telemetry.addLine("In this code the robot will first drive side to the left then to the right");
            telemetry.update();
        }


        waitForStart();

        // ====== Auto Path ======
        if (opModeIsActive()) {
            robot.driveSide(-30,0.4);
            robot.driveSide(30,0.4);
        }
    }
}