package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import dev.cjomaa.hww.core.Alliance;

@Autonomous (name="AutoBlueLaunch")
public class AutoBlueLaunch extends AutoMinorTomBase {
    public AutoBlueLaunch() {
        super(new Pose(63.5, -12, Math.PI),
                new Pose(48, -40.0, Math.PI),
                new Pose(-24, -63.5, Math.PI),
                Alliance.BLUE);
    }
}
