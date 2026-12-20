package org.firstinspires.ftc.teamcode.competition;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.pedropathing.api.PoseFactory;



import org.firstinspires.ftc.teamcode.hardware.DrivetrainHardware;
import org.firstinspires.ftc.teamcode.hardware.FlowerBoxHardware;
import org.firstinspires.ftc.teamcode.hardware.IntakeHardware;
import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@TeleOp(name = "TeleOp Official")
public class TeleOpOfficial extends LinearOpMode{
    DrivetrainHardware robot;
    IntakeHardware intake;
    FlowerBoxHardware flowerBox;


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
            intake.upPollenRetrieval();;
            intake.openServoSeparator();
        }

        waitForStart();

        while (opModeIsActive()){


            // ------ Gamepad Trackers ------
            double straightPower = gamepad1.left_stick_y * -1;
            double rotatePower = gamepad1.right_stick_x;
            double sidePower = gamepad1.right_trigger - gamepad1.left_trigger;
            double intakeRotate = gamepad2.left_stick_y;
            double sliderPower = gamepad2.right_stick_y;

            // ------ FlowerBox Servo ------
            if(gamepad2.a){
                if (flowerServo){
                    flowerBox.servoTurn(0.09); flowerServo = false;
                } else{
                    flowerBox.servoTurn(0); flowerServo = true;
                }
            }
            // ------ Pollen Retrieval ------
            if(gamepad2.b){
                if (intakeRetriever) {
                    intake.upPollenRetrieval(); intakeRetriever = false;
                } else {
                    intake.downPollenRetrieval(); intakeRetriever = true;
                }
            }
            // ------ Separator ------
            if(gamepad2.x){
                if (intakeSeparator){
                    intake.openServoSeparator(); intakeSeparator = false;
                } else {
                    intake.closeServoSeparator(); intakeSeparator = true;
                }
            }


            if (gamepad1.x){
                flowerBox.TeleSlide(2100,0.5); // shouldn't be pressed if robot slider isn't below
            }
            if (gamepad1.y){
                flowerBox.TeleSlide(2100,-0.5); // an error it would go down without checking button
            }


            // ------ Movement Calculations ------ //
            double leftFrontDrive = (straightPower + rotatePower + sidePower) * 0.6;
            double leftBackDrive = (straightPower + rotatePower - sidePower) * 0.6;
            double rightFrontDrive = (straightPower - rotatePower - sidePower) * 0.6;
            double rightBackDrive = (straightPower - rotatePower + sidePower) * 0.6;

            intake.intakeStart(intakeRotate*0.6);
            flowerBox.setSlidePower(sliderPower);
        }
        robot.setDrivePower(0,0,0,0);
        flowerBox.setSlidePower(0);
        intake.intakeStart(0);
    }
}