package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoBluePreloadedGarden extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(85.92, 132.4, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.curveone(80.45, 127.24, 80.99, 15.26, -90),
                        pedro.moveTo(80.99, 15.26, 90),
                        pedro.curveone(90.63, 30.04, 94.68, 12.7, -90),
                        pedro.curveone(90.34, 30.32, 80.68, 15.33, 90),
                        pedro.curvetwo(77.23, 139.78, 87.84, 109.94, 131.63, 120.78, 90),
                        pedro.moveTo(130.99, 132.49, 90),
                        pedro.moveTo(84.72, 128.49, 90),
                        pedro.moveTo(84.57, 128.41, -90),
                        pedro.moveTo(128.16, 94.17, 0),
                        pedro.moveTo(84.72, 128.49, -90),
                        pedro.curveone(117.27, 91.52, 131.45, 46.16, -90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}