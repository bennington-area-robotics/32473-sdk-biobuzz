package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import org.firstinspires.ftc.teamcode.core.MinorTomBase;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.hardware.SmartMotor;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

@Autonomous (name="AutoDriveTest")
public class AutoDriveTest extends MinorTomBase {
    private SmartMotor collectorMotor, turretAim;
    enum CollectorState{
        NOT_SPUN,
        SPINNING,
        SPUN,
    }
    private CollectorState collectorSpinning = CollectorState.NOT_SPUN;
    private long spinStartTime;
    @Override
    protected void onInitialize() {
        turretAim = hardware.getMotor("turretAim");
        collectorMotor = hardware.getMotor("collectorMotor");

        collectorMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        turretAim.setDirection(DcMotorSimple.Direction.REVERSE);
        collectorMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }
    @Override
    protected Pose startPose(){
        return new Pose(39.25,-63.25,Math.PI);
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
        follower.follow(Paths.line(follower.pose(),new Pose(39.25,-12,Math.PI)).constant(Math.PI));
    }
    @Override
    protected void onTick() {
        if (!follower.following() && collectorSpinning == CollectorState.NOT_SPUN){
            collectorMotor.setPower(0.75);
            collectorSpinning = CollectorState.SPINNING;
            spinStartTime = System.currentTimeMillis();
        }

        if (collectorSpinning == CollectorState.SPINNING){
           if (System.currentTimeMillis() - spinStartTime > 3000){
               collectorMotor.setPower(0);
               collectorSpinning = CollectorState.SPUN;
           }
        }

    }
}

