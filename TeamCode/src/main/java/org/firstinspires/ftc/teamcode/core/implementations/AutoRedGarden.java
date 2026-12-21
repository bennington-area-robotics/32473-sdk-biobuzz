package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

@Autonomous (name="AutoRedGarden")
public class AutoRedGarden extends AutoMinorTomBase {
    public AutoRedGarden() {
        super(new Pose(-48, 63.5, 0),
                new Pose(-48, 36.0, 0),
                new Pose(24, 63.5, 0),
                AllianceColor.RED);
    }
}