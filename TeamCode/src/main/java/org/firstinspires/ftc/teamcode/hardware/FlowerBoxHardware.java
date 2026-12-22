package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.TouchSensor;

public class FlowerBoxHardware {
    private DcMotor flowerBox;
    private Servo flowerBoxTip;
    private TouchSensor touchSensorFlowerBox;
    private LinearOpMode opMode; // This lets us use OpMode features like sleep()

    public FlowerBoxHardware(LinearOpMode opMode) {this.opMode = opMode;}
    private final double MOTOR_TICKS = 384.5;
    private final double WHEEL_DIAMETER_MM = 38.2;
    private final double WHEEL_CIRCUMFERENCE = WHEEL_DIAMETER_MM * Math.PI;
    private final double TICKS_PER_MM = MOTOR_TICKS / WHEEL_CIRCUMFERENCE;
    private double TipAngle;
    private double maxTicksSeen = 0; // largest encoder magnitude since last reset

    // ====== FLOWER BOX INIT ======
    public void flowerInitialize(){
        flowerBox = opMode.hardwareMap.get(DcMotor.class, "flowerBox");
        flowerBoxTip = opMode.hardwareMap.get(Servo.class, "flowerBoxTip");
        touchSensorFlowerBox = opMode.hardwareMap.get(TouchSensor.class, "touchSensorFlowerBox");
        flowerBoxTip.scaleRange(-1, 1); // Limits

        flowerBox.setDirection(DcMotor.Direction.REVERSE);
        flowerBox.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    //    flowerBoxTip.setDirection(Servo.Direction.REVERSE);

        flowerBox.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flowerBox.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        flowerBoxTip.setPosition(0.09);
    }

    // ====== Move Slider to Position ======
    public void slide(double targetTicks, double sliderPower) {// target ticks found was about 2300 but need to double check
        // TODO: add max position
        sliderPower = Math.abs(sliderPower); // sliderPower is a magnitude, not a direction. This protects against value errors leading to potential hardware damage.
        if (!opMode.opModeIsActive()){ // exit the method if opMode is inactive
            return;
        }
        // protection against negative position numbers
        if (targetTicks <= 0) { // target position
            setSlidePower(-sliderPower); //
            while (opMode.opModeIsActive() && !(touchSensorFlowerBox.isPressed())){ // move slider until the button is pressed
                showSlideTelemetry();
                opMode.idle();
            }
            stopFlower();
        } else { // position is positive
            if (!touchSensorFlowerBox.isPressed()){
                slide(0, sliderPower);
            }
            resetFlower();
            setSlidePower(sliderPower);
            while (opMode.opModeIsActive() && Math.abs(flowerBox.getCurrentPosition()) < Math.abs(targetTicks)){
                showSlideTelemetry();
                opMode.idle();
            }
            stopFlower();
        }
        opMode.sleep(50);
    }
    public void TeleSlide(double ticks, double Power) {
        resetFlower();
        setSlidePower(Power);
        while (opMode.opModeIsActive() && Math.abs(flowerBox.getCurrentPosition()) < Math.abs(ticks)){
            showSlideTelemetry();
            opMode.idle();
        }
        stopFlower();
    }
    public void slideDown(double sliderPower) {
        // TODO: add max position
        sliderPower = Math.abs(sliderPower); // sliderPower is a magnitude, not a direction. This protects against value errors leading to potential hardware damage.
        if (!opMode.opModeIsActive()){ // exit the method if opMode is inactive
            return;
        }
        setSlidePower(-sliderPower); //
        while (opMode.opModeIsActive() && !(touchSensorFlowerBox.isPressed())){ // move slider until the button is pressed
                showSlideTelemetry();
                opMode.idle();
            }
            stopFlower();
        }

    // ====== Turn Servo to Position ======
    public void servoTurn(double position) {
        flowerBoxTip.setPosition(position);
        opMode.sleep(500);
    }

    // ====== Stop Slider ======
    public void stopFlower() {
        setSlidePower(0);
    }

    // TODO: add boundaries like MIN_TICKS and MAX_TICKS so that we do not move out of range
    public void setSlidePower(double sliderPower) {
        if (touchSensorFlowerBox.isPressed() && sliderPower < 0) {
            flowerBox.setPower(0);
        } else {
            flowerBox.setPower(sliderPower);
        }
        if (sliderPower != 0) {
            showSlideTelemetry();
        }
    }

    // Sends the live encoder count and the max reached to telemetry
    private void showSlideTelemetry() {
        double ticks = flowerBox.getCurrentPosition();
        maxTicksSeen = Math.max(maxTicksSeen, Math.abs(ticks));
        opMode.telemetry.addData("Flower encoder", ticks);
        opMode.telemetry.addData("Max encoder seen", maxTicksSeen);
        opMode.telemetry.update();
    }

    // in getters you always should return the value
    // that is the point of getter -- to get some value from your class
    public void getAngle(){
        TipAngle = flowerBoxTip.getPosition();
        //opMode.telemetry.addData("flowerBoxTip Angle: ",TipAngle);
        //opMode.telemetry.update();
    }

    public void getButton(){
        if (touchSensorFlowerBox.isPressed()){
            boolean pressed = true;
            opMode.telemetry.addData("Button pressed", pressed);
            opMode.telemetry.addData("Raw state", touchSensorFlowerBox.getValue());
            opMode.telemetry.update();
        } else {
            boolean pressed = false;
            opMode.telemetry.addData("Button pressed", pressed);
            opMode.telemetry.addData("Raw state", touchSensorFlowerBox.getValue());
            opMode.telemetry.update();
        }
    }

    // ====== HELPER METHODS ======
    public void resetFlower(){
        flowerBox.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flowerBox.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        maxTicksSeen = 0; // max is measured from the new zero
    }
    public void flowerEncoder(){
        opMode.telemetry.addData("Flower Box Motor Encoder: ",flowerBox.getCurrentPosition());
        opMode.telemetry.update();
    }
}