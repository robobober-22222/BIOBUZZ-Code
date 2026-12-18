package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoRedPreloadedGarden extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(56.0, 8.81, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.curveone(67.74, 116.8, 46.82, 125.67, 90),
                        pedro.moveTo(60.68, 118.82, -90),
                        pedro.curvethree(71.47, 6.4, 36.91, 0.0, 37.85, 48.76, 9.09, 17.91, -90),
                        pedro.moveTo(9.01, 9.25, -90),
                        pedro.moveTo(58.48, 12.27, -90),
                        pedro.moveTo(58.9, 15.67, 90),
                        pedro.moveTo(15.84, 46.27, 180),
                        pedro.moveTo(58.54, 15.73, 90),
                        pedro.curveone(10.84, 35.86, 10.64, 95.59, 90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}