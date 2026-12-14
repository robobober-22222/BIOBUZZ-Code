package org.firstinspires.ftc.teamcode.competition;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.DrivetrainHardware;
import org.firstinspires.ftc.teamcode.hardware.FlowerBoxHardware;
import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;
import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@TeleOp(name = "TeleOp Official")
public class TeleOpOfficial extends LinearOpMode{
    DrivetrainHardware robot;
    IntakeHardware intake;
    FlowerBoxHardware flowerBox;
    PedroPathingFunctions pedro;

    boolean flowerServo = true;
    boolean intakeRetriever = true;
    boolean intakeSeparator = true;

    @Override
    public void runOpMode(){
        robot = new DrivetrainHardware(this);
        robot.initialize();
        intake = new IntakeHardware(this);
        intake.intakeInitialize();
        flowerBox = new FlowerBoxHardware(this);
        flowerBox.flowerInitialize();

        while(opModeInInit()){
            intake.upPollenRetriveal();
            intake.closeServoSeperator();
        }

        waitForStart();


        while (opModeIsActive()){
            // ------ Gamepad Trackers ------
            double straightPower = gamepad1.left_stick_y * -1;
            double rotatePower = gamepad1.right_stick_x;
            double sidePower = gamepad1.right_trigger - gamepad1.left_trigger;
            double intakeRotate = gamepad2.left_stick_y;
            double sliderPower = gamepad2.right_stick_y;

            if (gamepad2.a){
                if (flowerServo){
                    flowerBox.servoTurn(0.09);
                    flowerServo = false;
                }
                else{
                    flowerBox.servoTurn(0);
                    flowerServo = true;
                }
            }
            if (gamepad2.b){
                if (intakeRetriever){
                    intake.upPollenRetriveal();
                    intakeRetriever = false;
                }
                else{
                    intake.downPollenRetriveial();
                    intakeRetriever = true;
                }
            }
            if (gamepad2.x){
                if (intakeSeparator){
                    intake.openServoSeperator();
                    intakeSeparator = false;
                }
                else{
                    intake.closeServoSeperator();
                    intakeSeparator = true;
                }


            }
            if (gamepad1.x){
                flowerBox.TeleSlide(2100,0.5);
            }
            if (gamepad1.y){
                flowerBox.TeleSlide(2100,-0.5);

            }


            // ------ Movement Calculations ------
            double leftFrontDrive = (straightPower + rotatePower + sidePower) * 0.6;
            double leftBackDrive = (straightPower + rotatePower - sidePower) * 0.6;
            double rightFrontDrive = (straightPower - rotatePower - sidePower) * 0.6;
            double rightBackDrive = (straightPower - rotatePower + sidePower) * 0.6;

            robot.setDrivePower(leftFrontDrive, leftBackDrive, rightFrontDrive, rightBackDrive);
            intake.intakeStart(intakeRotate*0.6);
            flowerBox.setSlidePower(sliderPower);
        }
        robot.setDrivePower(0,0,0,0);
    }
}
