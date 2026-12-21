package org.firstinspires.ftc.teamcode.hardware;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

public class IntakeHardware {
    private DcMotor intake;
    Servo IntakeServoLeft;
    Servo IntakeServoRight;
    double positionLeft = 0;
    double positionRight = 0;

    Servo SeparatorServo;

    double positionSeparator = 0;
    private LinearOpMode opMode; // This lets us use OpMode features like sleep.
    public IntakeHardware(LinearOpMode opMode) {
        this.opMode = opMode;
    }

    public void intakeInitialize() {
        intake = opMode.hardwareMap.get(DcMotor.class, "Intake");

        IntakeServoLeft = opMode.hardwareMap.get(Servo.class, "IntakeServoLeft");
        IntakeServoRight = opMode.hardwareMap.get(Servo.class,"IntakeServoRight");
        SeparatorServo = opMode.hardwareMap.get(Servo.class,"SeperatorServo"); // TODO: Fix name in config

        IntakeServoRight.setDirection(Servo.Direction.FORWARD);
        IntakeServoLeft.setDirection(Servo.Direction.REVERSE);
        SeparatorServo.setDirection(Servo.Direction.FORWARD);

        IntakeServoLeft.scaleRange(-1,1);
        IntakeServoLeft.setPosition(0);
        IntakeServoRight.scaleRange(-1,1);
        IntakeServoRight.setPosition(0);

        SeparatorServo.scaleRange(-1,1);
        SeparatorServo.setPosition(0);
    }
    // ====== INTAKE START/STOP ======
    public void intakeStart(double power) {
        intake.setPower(power);
    }
    public void intakeStop() {
        intake.setPower(0);
    }

    // ====== POLLEN RETRIEVAL ======
    public void upPollenRetrieval() {
        positionLeft = 0;
        positionRight = 0;
        opMode.telemetry.addData("ServoLeft", IntakeServoLeft.getPosition());
        opMode.telemetry.addData("ServoRight", IntakeServoRight.getPosition());
        opMode.telemetry.update();

        IntakeServoLeft.setPosition(positionLeft);
        IntakeServoRight.setPosition(positionRight);
    }
    public void downPollenRetrieval(){
        positionLeft = 0.525;
        positionRight = 0.525; // both servos go down to the same position
        IntakeServoLeft.setPosition(positionLeft);
        IntakeServoRight.setPosition(positionRight);
        opMode.telemetry.addData("ServoLeft",IntakeServoLeft.getPosition());
        opMode.telemetry.addData("ServoRight",IntakeServoRight.getPosition());
        opMode.telemetry.update();
    }
        public void closeServoSeparator() {
            positionSeparator = 0.525;
            SeparatorServo.setPosition(positionSeparator);
            opMode.telemetry.addData("Separator", SeparatorServo.getPosition());
            opMode.telemetry.update();
        }
        public void openServoSeparator() {
            positionSeparator = 0;
            SeparatorServo.setPosition(positionSeparator);
            opMode.telemetry.addData("Separator",SeparatorServo.getPosition());
            opMode.telemetry.update();
            }
        }