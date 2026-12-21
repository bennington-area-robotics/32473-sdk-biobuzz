package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.core.TeleOpCore;
import org.firstinspires.ftc.teamcode.drive.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

public abstract class AutoMinorTomBase extends TeleOpCore {
    protected Follower follower;
    public Pose startLocation;
    public Pose middleLocation;
    public Pose parkLocation;
    public AllianceColor allianceColor;
    int step;

    public AutoMinorTomBase (Pose start, Pose mid, Pose park, AllianceColor color){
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
            prettyTelem.info("Initializing Follower...");
            follower = Constants.create(hardwareMap);
            follower.setPose(startLocation);
            prettyTelem.info("Succeeded.");
        } catch (Exception e) {
            prettyTelem.error("Follower subsystem failed to initialize with message: " + e.getMessage());
        }
    }

    @Override
    protected void checkGamepads(SmartGamepad gamepad1, SmartGamepad gamepad2) {
    }

    @Override
    protected void onRun() {
        step = 0;
        Pose currentPose = follower.pose();
        Pose targetPose = middleLocation;
        prettyTelem.info("ONRUN!");
        prettyTelem.addData("Pos:", ()->"x current: "+follower.pose().x()+", y current:"+follower.pose().y());
        Path pathToTargetPose = Paths.line(currentPose, targetPose).constant(targetPose.heading());
        follower.follow(pathToTargetPose);
    }

    @Override
    protected void onTick() {
        follower.update();
        if (!follower.following() && step == 0) {
            step = 1;
            prettyTelem.info("STEP 1!");
            Pose currentPose = follower.pose();
            Pose targetPose = parkLocation;
            Path pathToTargetPose = Paths.line(currentPose, targetPose).constant(targetPose.heading());
            follower.follow(pathToTargetPose);
        }
    }
}