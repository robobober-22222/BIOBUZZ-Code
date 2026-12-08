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

    Servo SeperatorServo;

    double positionSeparator = 0;
    private LinearOpMode opMode; // This lets us use OpMode features like sleep.
    public IntakeHardware(LinearOpMode opMode) {
        this.opMode = opMode;
    }

    public void intakeInitialize() {
        intake = opMode.hardwareMap.get(DcMotor.class, "Intake");

        IntakeServoLeft = opMode.hardwareMap.get(Servo.class, "IntakeServoLeft");
        IntakeServoRight = opMode.hardwareMap.get(Servo.class,"IntakeServoRight");

        SeperatorServo = opMode.hardwareMap.get(Servo.class,"SeperatorServo");

        IntakeServoRight.setDirection(Servo.Direction.REVERSE);

        SeperatorServo.setDirection(Servo.Direction.REVERSE);

        IntakeServoLeft.scaleRange(-1,1);
        IntakeServoLeft.setPosition(0);

        IntakeServoRight.scaleRange(-1,1);
        IntakeServoRight.setPosition(0);

        SeperatorServo.scaleRange(-1,1);
        SeperatorServo.setPosition(0);
    }
    // ====== INTAKE START/STOP ======
    public void intakeStart(double power) {
        intake.setPower(power);
    }
    public void intakeStop(){
        intake.setPower(0);
    }



    // ====== POLLEN RETRIEVAL ======
    public void upPollenRetriveal() {
        positionLeft = 0;
        positionRight = 0;
        opMode.telemetry.addData("ServoLeft", IntakeServoLeft.getPosition());
        opMode.telemetry.addData("ServoRight", IntakeServoRight.getPosition());
        opMode.telemetry.update();

        IntakeServoLeft.setPosition(positionLeft);
        IntakeServoRight.setPosition(positionRight);
    }
    public void downPollenRetriveial(){
        positionLeft = 0.525;
        positionRight= 0.525;
        IntakeServoLeft.setPosition(positionLeft);
        IntakeServoRight.setPosition(positionRight);
        opMode.telemetry.addData("ServoLeft",IntakeServoLeft.getPosition());
        opMode.telemetry.addData("ServoRight",IntakeServoRight.getPosition());
        opMode.telemetry.update();

    }

        public void closeServoSeperator() {
            positionSeparator = 0.525;
            SeperatorServo.setPosition(positionSeparator);
            opMode.telemetry.addData("Seperator", SeperatorServo.getPosition());
            opMode.telemetry.update();
        }
        public void openServoSeperator() {
            positionSeparator = 0;
            SeperatorServo.setPosition(positionSeparator);
            opMode.telemetry.addData("Seperator",SeperatorServo.getPosition());
            opMode.telemetry.update();
            }

        }


