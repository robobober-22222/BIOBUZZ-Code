package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoRedPreloadedFlower extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(62.02, 132.54, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.moveTo(60.61, 123.45, -90),
                        pedro.moveTo(46.41, 125.24, 90),
                        pedro.moveTo(60.36, 123.56, -90),
                        pedro.curveone(75.54, 5.01, 9.19, 16.84, -90),
                        pedro.moveTo(9.16, 9.63, -90),
                        pedro.moveTo(59.0, 13.2, -90),
                        pedro.moveTo(59.0, 13.2, 90),
                        pedro.moveTo(15.36, 46.88, 180),
                        pedro.moveTo(58.47, 13.13, 90),
                        pedro.curveone(19.87, 39.79, 9.67, 94.97, 90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}