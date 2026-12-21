package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import dev.cjomaa.hww.core.Alliance;

@Autonomous (name="AutoRedLaunch")
public class AutoRedLaunch extends AutoMinorTomBase {
    public AutoRedLaunch() {
        super(new Pose(-63.5, 12, 0),
                new Pose(-48, 40.0, 0),
                new Pose(24, 63.5, 0),
                Alliance.RED);
    }
}
