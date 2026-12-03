package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import org.firstinspires.ftc.teamcode.core.TeleOpCore;
import org.firstinspires.ftc.teamcode.drive.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

public abstract class MinorTomBase extends TeleOpCore {

    protected Follower follower;

    // Utilities
    protected AllianceColor allianceColor;


    @Override
    protected void onInitialize() {
        prettyTelem.info("Initializing...");
        // This does nothing, it is a no-op.
        super.onInitialize();

        // Hardware

        try {
            prettyTelem.info("Initializing Follower...");
            follower = Constants.create(hardwareMap);
            follower.setPose(startPose());
            prettyTelem.info("Succeeded.");
        } catch (Exception e) {
            prettyTelem.error("Follower subsystem failed to initialize with message: " + e.getMessage());
        }

        // Utilities
        allianceColor = initialAllianceColor();
    }

    protected abstract Pose startPose();
    protected abstract AllianceColor initialAllianceColor();

    @Override
    protected void onTick() {
        super.onTick();

        follower.update();
    }
}
