package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import dev.cjomaa.hww.core.Alliance;
import dev.cjomaa.hww.core.OpModeCore;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public abstract class MinorTomBase extends OpModeCore {

    protected Follower follower;

    protected Alliance allianceColor;

    @Override
    protected void onInitialize() {
        display.log.info("Initializing Follower...");
        follower = Constants.create(hardware.getHardwareMap());
        follower.setPose(startPose());
        display.log.info("Succeeded.");

        allianceColor = initialAlliance();
    }

    protected abstract Pose startPose();
    protected abstract Alliance initialAlliance();

    @Override
    protected void onTick() {
        follower.update();
    }
}
