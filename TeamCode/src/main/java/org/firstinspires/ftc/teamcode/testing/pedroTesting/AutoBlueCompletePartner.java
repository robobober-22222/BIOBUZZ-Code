package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoBlueCompletePartner extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(86.23, 132.69, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.curveone(111.8, 75.74, 131.73, 125.74, 90),
                        pedro.moveTo(132.08, 132.42, 90),
                        pedro.moveTo(84.44, 128.39, 90),
                        pedro.moveTo(80.55, 128.35, -90),
                        pedro.moveTo(126.57, 94.53, 0),
                        pedro.moveTo(80.4, 125.87, -90),
                        pedro.curveone(135.11, 107.29, 131.21, 45.71, -90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}