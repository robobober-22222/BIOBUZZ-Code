package org.firstinspires.ftc.teamcode.testing.intake;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;

@TeleOp(name = "TeleOp Intake")
public class TeleOpIntake extends LinearOpMode {

    IntakeHardware robot;

    @Override
    public void runOpMode() {
        robot = new IntakeHardware(this);
        robot.intakeInitialize();

        waitForStart();
        while (opModeIsActive()){
            // ====== INTAKE ROTATION ======
            robot.intakeStart(-gamepad1.left_stick_y);

            // ====== POLLEN RETRIEVAL ======
            if (gamepad1.dpad_up) {
                robot.setPollenRetrieval(false); // pollen retrieval up
            } if (gamepad1.dpad_down) {
                robot.setPollenRetrieval(true); // pollen retrieval down
            }
        }
    }
}
