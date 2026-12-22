package org.firstinspires.ftc.teamcode.testing.drivetrain;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.hardware.DrivetrainHardware;

@Autonomous(name = "Auto Rotate Left Drivetrain")
public class AutoRotateLeftDrivetrain extends LinearOpMode {
    DrivetrainHardware robot; // We here introduce a variable robot and connect it to our hardware class
    // Now we can use all the variables that we added in our drivetrain hardware

    @Override
    public void runOpMode() {
        // Connect and prepare the robot hardware
        robot = new DrivetrainHardware(this);
        robot.initialize();

        waitForStart();

        // ====== Auto Path ======
        if (opModeIsActive()) {
            robot.driveRotate(-90,0.3);
        }
    }
}