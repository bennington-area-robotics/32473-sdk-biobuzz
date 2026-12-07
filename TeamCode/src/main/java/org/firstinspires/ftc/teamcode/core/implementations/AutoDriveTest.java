package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.hardware.SmartMotor;
import org.firstinspires.ftc.teamcode.utilities.AllianceColor;

@Autonomous (name="AutoDriveTest")
public class AutoDriveTest extends MinorTomBase {
    private SmartMotor collectorMotor;
            private Servo turretAim;
    enum CollectorState{
        NOT_SPUN,
        SPINNING,
        SPUN,
    }
    private CollectorState collectorSpinning = CollectorState.NOT_SPUN;
    private long spinStartTime;
    @Override
    protected void onInitialize() {
        prettyTelem.info("Initializing onInitialize / AutoDriveTest");

        super.onInitialize();

        turretAim = hardware.getServo("turretAim");
        collectorMotor = hardware.getMotor("collectorMotor");

        collectorMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        turretAim.setDirection(Servo.Direction.REVERSE);
        collectorMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        if (follower == null) {
            throw new RuntimeException("Follower is not initialized.");
        }
    }
    @Override
    protected Pose startPose(){
        return new Pose(39.25,-63.25,Math.PI);
    }

    @Override
    protected AllianceColor initialAllianceColor() {
        return AllianceColor.BLUE;
    }
// 50,0 from start
    @Override
    protected void checkGamepads(SmartGamepad gamepad1, SmartGamepad gamepad2) {

    }
    @Override
    protected void onRun(){
        prettyTelem.info("Got to onRun.");
        Pose currentPose = follower.pose();
        Pose targetPose = new Pose(39.25,-12,Math.PI);
        Path pathToTargetPose = Paths.line(currentPose,targetPose).constant(Math.PI);
        prettyTelem.info("x current: "+currentPose.x()+", y current:"+currentPose.y());
        prettyTelem.info("x target: "+targetPose.x()+", y target:"+targetPose.y());
        follower.follow(pathToTargetPose);
        prettyTelem.info("Got to end of onRun.");
    }
    @Override
    protected void onTick() {
        follower.update();
        if (follower == null) {
            throw new RuntimeException("Follower Doesn't Exist.");
        }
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