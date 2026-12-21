package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import dev.cjomaa.hww.core.Alliance;
import dev.cjomaa.hww.core.TeleOpCore;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public abstract class AutoMinorTomBase extends TeleOpCore {
    protected Follower follower;
    public Pose startLocation;
    public Pose middleLocation;
    public Pose parkLocation;
    public Alliance allianceColor;
    int step;

    public AutoMinorTomBase (Pose start, Pose mid, Pose park, Alliance color){
        startLocation = start;
        middleLocation = mid;
        parkLocation = park;
        allianceColor = color;
        step = 0;
    }
    @Override
    protected void onInitialize() {
        super.onInitialize();

        try {
            display.log.info("Initializing Follower...");
            follower = Constants.create(hardware.getHardwareMap());
            follower.setPose(startLocation);
            display.log.info("Succeeded.");
        } catch (Exception e) {
            display.log.error("Follower subsystem failed to initialize with message: " + e.getMessage());
        }
    }

    @Override
    protected void onRun() {
        step = 0;
        Pose currentPose = follower.pose();
        Pose targetPose = middleLocation;
        display.log.info("ONRUN!");
        display.show("Pos:", ()->"x current: "+follower.pose().x()+", y current:"+follower.pose().y());
        Path pathToTargetPose = Paths.line(currentPose, targetPose).constant(targetPose.heading());
        follower.follow(pathToTargetPose);
    }

    @Override
    protected void onTick() {
        follower.update();
        if (!follower.following() && step == 0) {
            step = 1;
            display.log.info("STEP 1!");
            Pose currentPose = follower.pose();
            Pose targetPose = parkLocation;
            Path pathToTargetPose = Paths.line(currentPose, targetPose).constant(targetPose.heading());
            follower.follow(pathToTargetPose);
        }
    }
}
