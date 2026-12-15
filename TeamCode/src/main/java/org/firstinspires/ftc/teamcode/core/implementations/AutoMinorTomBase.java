package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

public abstract class AutoMinorTomBase extends MinorTomBase {
    private Pose startLocation;
    private Pose parkLocation;
    private AllianceColor allianceColor;

    public AutoMinorTomBase (Pose start, Pose park, AllianceColor color) {
        startLocation = start;
        parkLocation = park;
        allianceColor = color;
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