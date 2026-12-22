package org.firstinspires.ftc.teamcode.hardware;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

public class PedroPathingFunctions {
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private Pose lastPose;
    private Command activeTeleMove;


    public PedroPathingFunctions(HardwareMap hardwareMap, Pose startPose) {
        Scheduler.reset();

        follower = PedroPathingConstants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();

        lastPose = startPose;

    }
    public void TeleMove(double x, double y, double heading){

        Pose currentPose = poseFactory.of(currentX(),currentY(),currentHeading());
        Pose targetPose = poseFactory.of(x, y, heading);
        Path path = line(currentPose,targetPose).linear(currentPose,targetPose);

        activeTeleMove = follow(follower,path);

        schedule(activeTeleMove);
    }
    public void cancelTeleMove(){

        if(activeTeleMove != null){
            Scheduler.cancel(activeTeleMove);
            activeTeleMove = null;
        }
        follower.stop();
    }

    public Command moveTo(double x, double y, double heading) {
        // Create the destination
        Pose targetPose = poseFactory.of(x, y, heading);
        Path path = line(lastPose, targetPose).linear(lastPose, targetPose);
        lastPose = targetPose;
        return follow(follower, path);
    }
    public Command curveone(double controlx, double controly,double x, double y, double heading){
            Pose controlPose = poseFactory.of(
                    controlx, controly, 0
            );
            Pose Pose = poseFactory.of(
                    x, y, heading
            );
            Path path = curve(lastPose, controlPose, Pose)
                    .linear(lastPose, Pose);
            lastPose = Pose;
            return follow(follower, path);
        }
    public Command curvetwo(double controlx1, double controly1,double controlx2, double controly2,double x, double y, double heading){
        Pose controlPose1 = poseFactory.of(
                controlx1, controly1, 0
        );
        Pose controlPose2 = poseFactory.of(
                controlx2, controly2, 0
        );
        Pose Pose = poseFactory.of(
                x, y, heading
        );
        Path path = curve(lastPose, controlPose1,controlPose2, Pose)
                .linear(lastPose, Pose);
        lastPose = Pose;
        return follow(follower, path);
    }
    public Command curvethree(double controlx1, double controly1,double controlx2, double controly2,double controlx3, double controly3,double x, double y, double heading){
        Pose controlPose1 = poseFactory.of(
                controlx1, controly1, 0
        );
        Pose controlPose2 = poseFactory.of(
                controlx2, controly2, 0
        );
        Pose controlPose3 = poseFactory.of(
                controlx3, controly3, 0
        );

        Pose Pose = poseFactory.of(
                x, y, heading
        );

        Path path = curve(lastPose, controlPose1,controlPose2,controlPose3, Pose)
                .linear(lastPose, Pose);
        lastPose = Pose;
        return follow(follower, path);
    }


    public void start(Command autoRoutine) {
        schedule(autoRoutine);
    }
    public void update() { follower.update(); Scheduler.execute(); }
    public Object getMode() {
        return follower.mode();
    }
    public double currentX(){return follower.pose().x();}
    public double currentY(){return follower.pose().y();}

    public double currentHeading(){
        return Math.toDegrees(follower.pose().heading());}
}
