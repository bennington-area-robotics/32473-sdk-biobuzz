package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.core.MinorTomBase;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

@Autonomous (name="AutoDriveTest")
public class AutoDriveTest extends MinorTomBase {
    @Override
    protected Pose startPose(){
        return new Pose(63.25,-63.25,Math.PI);
    }

    @Override
    protected AllianceColor initialAllianceColor() {
        return AllianceColor.RED;
    }
// 50,0 from start
    @Override
    protected void checkGamepads(SmartGamepad gamepad1, SmartGamepad gamepad2) {

    }
    @Override
    protected void onRun(){
        follower.follow(Paths.line(follower.pose(),new Pose(50,0,Math.PI)));
    }
}

