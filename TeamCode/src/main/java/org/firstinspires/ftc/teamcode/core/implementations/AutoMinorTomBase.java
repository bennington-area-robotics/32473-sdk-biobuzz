package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

public abstract class AutoMinorTomBase extends MinorTomBase {
    public Pose startLocation;
    public Pose pose1;
    public Pose pose2;
    public Pose pose3;
    public Pose parkLocation;
    public boolean collection1;
    public boolean collection2;
    public AllianceColor allianceColor;

    public AutoMinorTomBase (Pose start, Pose park, AllianceColor color){
                             // Pose poseOne, Pose poseTwo, Pose poseThree, boolean collectionOne, boolean collectionTwo) {
        startLocation = start;
        parkLocation = park;
        allianceColor = color;
//        pose1 = poseOne;
//        pose2 = poseTwo;
//        pose3 = poseThree;
//        collection1 = collectionOne;
//        collection2 = collectionTwo;
    }
    @Override
    protected void onInitialize() {
        prettyTelem.info("Initializing onInitialize / AutoDriveTest");

        super.onInitialize();

        if (follower == null) {
            throw new RuntimeException("Follower is not initialized.");
        }
    }

    @Override
    protected Pose startPose() {
        return startLocation;
    }

    @Override
    protected void checkGamepads(SmartGamepad gamepad1, SmartGamepad gamepad2) {
    }

    @Override
    protected AllianceColor initialAllianceColor() {
        return allianceColor;
    }

    @Override
    protected void onRun() {
        Pose currentPose = follower.pose();
        Pose targetPose = parkLocation;
        Path pathToTargetPose = Paths.line(currentPose, targetPose).constant(Math.PI);
        follower.follow(pathToTargetPose);
    }

    @Override
    protected void onTick() {
        follower.update();
        if (follower == null) {
            throw new RuntimeException("Follower Doesn't Exist.");
        }
    }
}