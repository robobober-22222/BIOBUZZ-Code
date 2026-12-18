package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

public class ShooterHardware {
    private DcMotor Shooter;
    private LinearOpMode opMode;
    public ShooterHardware(LinearOpMode opMode) {
        this.opMode = opMode;
    }
    public void initialize(){
        Shooter = opMode.hardwareMap.get(DcMotor.class,"Shooter");
    }
    public void activateShooter(double power){
        Shooter.setPower(power);
    }
    public void deactivateShooter(){
        Shooter.setPower(0);
    }
}
