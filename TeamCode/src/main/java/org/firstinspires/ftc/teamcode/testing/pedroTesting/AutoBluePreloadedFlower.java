package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoBluePreloadedFlower extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(79.62, 9.22, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.moveTo(79.52, 16.83, 90),
                        pedro.curveone(88.54, 31.73, 94.78, 15.02, -90),
                        pedro.curveone(88.34, 32.43, 80.07, 17.2, 90),
                        pedro.curvetwo(74.8, 117.41, 87.99, 128.06, 132.26, 123.5, 90),
                        pedro.moveTo(132.4, 132.47, 90),
                        pedro.moveTo(83.23, 127.36, 90),
                        pedro.moveTo(83.23, 127.36, -90),
                        pedro.moveTo(126.45, 94.88, 0),
                        pedro.moveTo(83.23, 127.36, -90),
                        pedro.curveone(126.12, 84.73, 131.47, 45.88, -90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}