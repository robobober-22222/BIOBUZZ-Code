package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoBlueLeavePark extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(132.18, 8.75, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.moveTo(130.77, 24.23, 90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}