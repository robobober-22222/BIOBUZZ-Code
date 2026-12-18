package org.firstinspires.ftc.teamcode.testing.pedroTesting;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import org.firstinspires.ftc.teamcode.hardware.PedroPathingFunctions;

@Disabled()
public class AutoBlueNoShooterPartner extends OpMode {

    private PedroPathingFunctions pedro;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startingPose = poseFactory.of(85.47, 132.7, 90);

    @Override
    public void init() {
        pedro = new PedroPathingFunctions(hardwareMap, startingPose);
    }

    @Override
    public void start() {
        pedro.start(
                sequential(
                        pedro.curveone(108.25, 83.7, 132.09, 128.21, 90),
                        pedro.moveTo(132.46, 132.74, 90),
                        pedro.curveone(115.96, 20.18, 82.77, 12.61, 90),
                        pedro.curveone(89.64, 33.18, 94.2, 16.36, -90),
                        pedro.curveone(89.93, 32.58, 82.97, 12.76, 90),
                        pedro.curveone(107.59, 42.8, 131.23, 9.75, -90),
                        pedro.curveone(62.77, 6.22, 83.08, 132.69, -90),
                        pedro.moveTo(125.49, 94.86, 0),
                        pedro.moveTo(82.74, 131.77, -90),
                        pedro.curveone(60.88, 3.6, 130.03, 20.43, -90)
                )
        );
    }

    @Override
    public void loop() {
        pedro.update();
    }
}