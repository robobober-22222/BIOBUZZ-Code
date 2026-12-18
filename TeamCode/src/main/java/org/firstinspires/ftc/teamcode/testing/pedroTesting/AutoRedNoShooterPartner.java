package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoRedNoShooterPartner extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(56.0, 8.99, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.curveone(36.26, 52.65, 9.11, 9.13, -90),
                        pedro.curveone(26.41, 105.03, 57.64, 128.72, -90),
                        pedro.moveTo(56.92, 128.91, 150),
                        pedro.moveTo(56.97, 126.82, -90),
                        pedro.curveone(32.18, 104.55, 9.5, 130.98, 90),
                        pedro.curveone(79.87, 134.74, 57.22, 9.5, 90),
                        pedro.moveTo(15.71, 46.28, 180),
                        pedro.moveTo(57.22, 9.5, 90),
                        pedro.curvetwo(55.9, 93.91, 87.05, 130.78, 10.1, 118.04, 90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}