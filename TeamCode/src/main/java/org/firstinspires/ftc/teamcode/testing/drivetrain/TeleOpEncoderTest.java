package org.firstinspires.ftc.teamcode.testing.drivetrain;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import org.firstinspires.ftc.teamcode.hardware.DrivetrainHardware;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

@Disabled()
public class TeleOpEncoderTest extends LinearOpMode {
    // NOTE: This is a simple test and was created with an agent to quickly test encoders
    @Override
    public void runOpMode() {
        DrivetrainHardware robot = new DrivetrainHardware(this);
        robot.initialize();

        // ======== HARDWARE INIT ========
        String[] names = {"leftFront", "leftBack", "rightFront", "rightBack"};
        DcMotorEx[] motors = new DcMotorEx[4];
        for (int i = 0; i < 4; i++) {
            motors[i] = hardwareMap.get(DcMotorEx.class, names[i]);
        }
        // Whether to use encoder
        boolean useEncoder = true;

        waitForStart();

        while (opModeIsActive()) {
            // [A] switches between the two modes
            if (gamepad1.aWasPressed()) {
                useEncoder = !useEncoder;
                for (DcMotorEx motor : motors) {
                    motor.setMode(useEncoder ? DcMotor.RunMode.RUN_USING_ENCODER
                            : DcMotor.RunMode.RUN_WITHOUT_ENCODER);
                }
            }

            double straightPower = -gamepad1.left_stick_y;
            double rotatePower = gamepad1.right_stick_x;
            double sidePower = gamepad1.right_trigger - gamepad1.left_trigger;

            robot.setDrivePower(
                    (straightPower + rotatePower + sidePower) * 0.6,
                    (straightPower + rotatePower - sidePower) * 0.6,
                    (straightPower - rotatePower - sidePower) * 0.6,
                    (straightPower - rotatePower + sidePower) * 0.6
            );

            telemetry.addData("Mode (press A)", useEncoder ? "USING encoder" : "WITHOUT encoder");
            telemetry.addData("Battery", "%.2f V",
                    hardwareMap.voltageSensor.iterator().next().getVoltage());

            for (int i = 0; i < 4; i++) {
                DcMotorEx m = motors[i];
                telemetry.addLine("--- " + names[i] + " (port " + m.getPortNumber() + ") ---");
                telemetry.addData("Type", m.getMotorType().getName());
                telemetry.addData("Power / velocity", "%.2f / %.0f", m.getPower(), m.getVelocity());
                telemetry.addData("Position", m.getCurrentPosition());
                telemetry.addData("Current", "%.2f A", m.getCurrent(CurrentUnit.AMPS));
            }
            telemetry.update();
        }
        robot.stopMotors();
    }
}