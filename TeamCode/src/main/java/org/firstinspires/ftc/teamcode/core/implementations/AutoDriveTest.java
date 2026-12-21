package org.firstinspires.ftc.teamcode.core.implementations;

import com.pedropathing.api.Paths;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.Servo;
import dev.cjomaa.hww.core.Alliance;
import dev.cjomaa.hww.hardware.SmartMotor;
import dev.cjomaa.hww.utilities.Direction;

@Autonomous (name="AutoDriveTest")
public class AutoDriveTest extends MinorTomBase {
    private SmartMotor collectorMotor;
    private Servo turretAim;
    private enum CollectorState{
        NOT_SPUN,
        SPINNING,
        SPUN,
    }
    private CollectorState collectorSpinning = CollectorState.NOT_SPUN;
    private long spinStartTime;
    @Override
    protected void onInitialize() {
        display.log.info("Initializing onInitialize / AutoDriveTest");

        super.onInitialize();

        turretAim = hardware.servo("turretAim");
        collectorMotor = hardware.motor("collectorMotor");

        collectorMotor.setDirection(Direction.FORWARD);
        turretAim.setDirection(Servo.Direction.REVERSE);
        collectorMotor.setBrake(false);
        if (follower == null) {
            throw new RuntimeException("Follower is not initialized.");
        }
    }
    @Override
    protected Pose startPose(){
        return new Pose(39.25,-63.25,Math.PI);
    }

    @Override
    protected Alliance initialAllianceColor() {
        return Alliance.BLUE;
    }
    @Override
    protected void onRun(){
        display.log.info("Got to onRun.");
        Pose currentPose = follower.pose();
        Pose targetPose = new Pose(39.25,-12,Math.PI);
        Path pathToTargetPose = Paths.line(currentPose,targetPose).constant(Math.PI);
        display.log.info("x current: "+currentPose.x()+", y current:"+currentPose.y());
        display.log.info("x target: "+targetPose.x()+", y target:"+targetPose.y());
        follower.follow(pathToTargetPose);
        display.log.info("Got to end of onRun.");
    }
    @Override
    protected void onTick() {
        super.onTick();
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
