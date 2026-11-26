package org.firstinspires.ftc.teamcode.core;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import org.firstinspires.ftc.teamcode.components.AimController;
import org.firstinspires.ftc.teamcode.components.Turret;
import org.firstinspires.ftc.teamcode.drive.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.hardware.SmartMotor;
import org.firstinspires.ftc.teamcode.hardware.SmartServo;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

public abstract class MinorTomBase extends TeleOpCore {

    protected Follower follower;

    // Utilities
    protected AllianceColor allianceColor;


    @Override
    protected void onInitialize() {
        super.onInitialize();

        // Hardware

        try {
            follower = Constants.create(hardwareMap);
            follower.setPose(startPose());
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
