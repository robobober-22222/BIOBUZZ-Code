package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoRedCompletePartner extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(56.09, 9.08, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.curveone(37.19, 66.15, 9.54, 12.88, -90),
                        pedro.moveTo(9.16, 8.97, -90),
                        pedro.moveTo(57.47, 14.43, -90),
                        pedro.moveTo(57.47, 14.43, 90),
                        pedro.moveTo(15.54, 47.08, 180),
                        pedro.moveTo(58.04, 14.47, 90),
                        pedro.curveone(5.63, 58.7, 10.45, 95.55, 90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}