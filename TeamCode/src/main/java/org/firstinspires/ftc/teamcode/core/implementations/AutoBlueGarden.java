package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

@Autonomous (name="AutoBlueGarden")
public class AutoBlueGarden extends AutoMinorTomBase {
    public AutoBlueGarden() {
        super(new Pose(48, -63.5, Math.PI),
                new Pose(48, -36.0, Math.PI),
                new Pose(-24, -63.5, Math.PI),
                AllianceColor.BLUE);
    }
}