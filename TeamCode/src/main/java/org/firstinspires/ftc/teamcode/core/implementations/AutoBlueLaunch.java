package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.hardware.SmartMotor;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

@Autonomous (name="AutoBlueLaunch")
public class AutoBlueLaunch extends MinorTomBase {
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
        return new Pose(63.5, -12, Math.PI);
    }

    @Override
    protected void checkGamepads(SmartGamepad gamepad1, SmartGamepad gamepad2) {
    }

    @Override
    protected AllianceColor initialAllianceColor() {
        return AllianceColor.BLUE;
    }

    @Override
    protected void onRun() {
        Pose currentPose = follower.pose();
        Pose targetPose = new Pose(-24, -63.5, Math.PI);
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