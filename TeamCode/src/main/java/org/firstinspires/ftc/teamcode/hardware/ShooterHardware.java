package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

public class ShooterHardware {
    public DcMotor flywheel;
    private DcMotor transfer;
    private Servo shooterGate;
    private LinearOpMode opMode;

    // ======== CONSTANTS ========
    // TODO: Set these later
    private final double SHOOTER_SPEED_FACTOR = 1;
    private final double TRANSFER_SPEED_FACTOR = 1;
    private final double BLOCKER_OPEN = 1;
    private final double BLOCKER_CLOSED = 0;

    public ShooterHardware(LinearOpMode opMode) {
        this.opMode = opMode;
    }
    public void initialize() {
        // ------ Hardware ------
        shooterGate = opMode.hardwareMap.get(Servo.class, "shooterGate"); // TODO: Add to config
        transfer = opMode.hardwareMap.get(DcMotor.class,"Transfer"); // TODO: Add to config
        flywheel = opMode.hardwareMap.get(DcMotor.class,"Flywheel"); // TODO: Add to config

        transfer.setDirection(DcMotorSimple.Direction.FORWARD);
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        flywheel.setDirection(DcMotorSimple.Direction.FORWARD);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
    // ======== FLYWHEEL ========
    public void activateShooter() {
        flywheel.setPower(SHOOTER_SPEED_FACTOR);
    }
    public void deactivateShooter() {
        flywheel.setPower(0);
    }
    public void setShooterPower(double targetPower) {
        flywheel.setPower(targetPower);
    }
    // ======== BLOCKER ========
    public void closeShooterGate() {
        shooterGate.setPosition(BLOCKER_CLOSED);
    }
    public void openShooterGate() {
        shooterGate.setPosition(BLOCKER_OPEN);
    }

    // ======== TRANSFER ========
    // NOTE: In future versions the codebase for this system might be moved to IntakeHardware.java,
    // as it is likely that it will be physically merged with the intake rollers.
    public void activateTransfer() {
        transfer.setPower(TRANSFER_SPEED_FACTOR);
    }
    public void deactivateTransfer() {
        transfer.setPower(TRANSFER_SPEED_FACTOR);
    }
}
