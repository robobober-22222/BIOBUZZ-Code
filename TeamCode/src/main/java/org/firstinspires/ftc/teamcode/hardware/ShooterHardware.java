package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

public class ShooterHardware {
    private DcMotor flywheel;
    private Servo blocker;
    private LinearOpMode opMode;
    private final double SHOOTER_SPEED_FACTOR = 1;
    private final double BLOCKER_OPEN = 1; // TODO: Set this later
    private final double BLOCKER_CLOSED = 0; // TODO: Set this later

    public ShooterHardware(LinearOpMode opMode) {
        this.opMode = opMode;
    }
    public void initialize() {
        // ------ Hardware ------
        blocker = opMode.hardwareMap.get(Servo.class, "Blocker"); // TODO: Add to config
        flywheel = opMode.hardwareMap.get(DcMotor.class,"Shooter"); // TODO: Add to config

        flywheel.setDirection(DcMotorSimple.Direction.FORWARD);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
    // ======== FLYWHEEL ========
    public void activateShooter() { flywheel.setPower(SHOOTER_SPEED_FACTOR); }
    public void deactivateShooter() { flywheel.setPower(0); }
    public void setShooter(double targetPower) { flywheel.setPower(targetPower); }

    // ======== BLOCKER ========
    public void closeBlocker() { blocker.setPosition(BLOCKER_CLOSED); }
    public void openBlocker() { blocker.setPosition(BLOCKER_OPEN); }
}
