package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

@Autonomous (name="AutoRedLaunch")
public class AutoRedLaunch extends AutoMinorTomBase {
    public AutoRedLaunch() {
        super(new Pose(-48, 63.5, 0), new Pose(24, 63.5, 0), AllianceColor.RED);
    }
}