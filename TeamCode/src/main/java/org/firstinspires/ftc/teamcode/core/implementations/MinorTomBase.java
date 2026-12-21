package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import dev.cjomaa.hww.core.Alliance;
import dev.cjomaa.hww.core.TeleOpCore;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public abstract class MinorTomBase extends TeleOpCore {

    protected Follower follower;

    // Utilities
    protected Alliance allianceColor;


    @Override
    protected void onInitialize() {
        display.log.info("Initializing...");
        // This does nothing, it is a no-op.
        super.onInitialize();

        // Hardware

        try {
            display.log.info("Initializing Follower...");
            follower = Constants.create(hardware.getHardwareMap());
            follower.setPose(startPose());
            display.log.info("Succeeded.");
        } catch (Exception e) {
            display.log.error("Follower subsystem failed to initialize with message: " + e.getMessage());
        }

        // Utilities
        allianceColor = initialAllianceColor();
    }

    protected abstract Pose startPose();
    protected abstract Alliance initialAllianceColor();

    @Override
    protected void onTick() {
        super.onTick();

        follower.update();
    }
}
