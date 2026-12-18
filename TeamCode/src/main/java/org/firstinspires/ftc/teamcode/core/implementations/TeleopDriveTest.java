package org.firstinspires.ftc.teamcode.core.implementations;

import androidx.annotation.NonNull;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import org.firstinspires.ftc.teamcode.core.SmartGamepad;
import org.firstinspires.ftc.teamcode.core.TeleOpCore;
import org.firstinspires.ftc.teamcode.hardware.SmartMotor;
import org.firstinspires.ftc.teamcode.hardware.controllers.VelocityPID;

@TeleOp(name = "TeleopDriveTest")
public class TeleopDriveTest extends TeleOpCore {
    private SmartMotor leftFront;
    private SmartMotor leftRear;
    private SmartMotor rightFront;
    private SmartMotor rightRear;
    private SmartMotor feederLeft;
    private SmartMotor feederRight;
    private SmartMotor collectorMotor;
    private SmartMotor launchMotor;
    private DcMotor turretEncoder;
    private Servo turretAim;
    private int power;
    private long releasedTime;
    private enum LaunchingState{
        IDLE,
        LAUNCH_RUNNING,
        RUNNING,
        RELEASED,
    }
    private LaunchingState launchingState = LaunchingState.IDLE;
    private VelocityPID launcherPID;
    private double launcherTargetVelocity;
    @Override
    protected void onInitialize() {
        leftFront = hardware.getMotor("LFront");
        // turretEncoder = hardwareMap.dcMotor.get("turretEncoder");
        rightFront = hardware.getMotor("RFront");
        leftRear = hardware.getMotor("LRear");
        rightRear = hardware.getMotor("RRear");
        turretAim = hardware.getServo("turretAim");
        launchMotor = hardware.getMotor("launchMotor");
        collectorMotor = hardware.getMotor("collectorMotor");
        feederLeft = hardware.getMotor("feederLeft");
        feederRight = hardware.getMotor("feederRight");
        power = 0;
        launcherTargetVelocity = 1650;
        launcherPID = VelocityPID.builder()
                        .setKP(0.01)
                        .setKF(0.004)
                        .setTolerance(50)
                        .build();

        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        rightFront.setDirection(DcMotorSimple.Direction.FORWARD);
        leftRear.setDirection(DcMotorSimple.Direction.FORWARD);
        rightRear.setDirection(DcMotorSimple.Direction.REVERSE);
        feederLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        feederRight.setDirection(DcMotorSimple.Direction.REVERSE);
        collectorMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        turretAim.setDirection(Servo.Direction.REVERSE);
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftRear.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightRear.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        feederLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        feederRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        collectorMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        launchMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        launchMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        // turretEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // turretEncoder.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    @Override
    protected void checkGamepads(@NonNull SmartGamepad gamepad1, SmartGamepad gamepad2) {
        moveUsingPower(gamepad1.leftStickX,gamepad1.leftStickY,gamepad1.rightStickX,1);
        collection(gamepad1.xPressed(),gamepad1.aPressed());
        turretControl(gamepad1.dpadLeft,gamepad1.dpadRight);
        launch(gamepad1.b);
        feeders(gamepad1.b);
    }

    public void collection(boolean x, boolean a){
        if (launchingState != LaunchingState.IDLE){
            power = 0;
            return;
        }
        if (x) {
            if (power != 0) {
                collectorMotor.setPower(0);
                power = 0;
            }
            else {
                collectorMotor.setDirection(DcMotorSimple.Direction.REVERSE);
                collectorMotor.setPower(0.5);
                power = 1;
            }
        }
        if (a) {
            if (power != 0) {
                collectorMotor.setPower(0);
                power = 0;
            }
            else {
                collectorMotor.setDirection(DcMotorSimple.Direction.FORWARD);
                collectorMotor.setPower(0.8);
                power = -1;
            }
        }
    }


    public void turretControl(boolean dpadLeft, boolean dpadRight){
        if (dpadLeft){ // && turretEncoder.getCurrentPosition() <= 100){
            turretAim.setPosition(1);
        }
        else if (dpadRight){ // && turretEncoder.getCurrentPosition() >= -100) {
            turretAim.setPosition(0);
        }
        else {
            turretAim.setPosition(0.5);
        }
    }

    public void launch(boolean b){
        if (launchingState == LaunchingState.IDLE){
            idle(b);
        }
        if (launchingState == LaunchingState.LAUNCH_RUNNING){
            launchRun(b);
        }
        if (launchingState == LaunchingState.RUNNING){
            run(b);
        }
        if (launchingState == LaunchingState.RELEASED){
            released(b);
        }
    }

    public void idle(boolean b){
        if (b){
            launchingState = LaunchingState.RUNNING;
        }
    }


    public void launchRun(boolean b){
        if (b){
            launchMotor.setPower(launcherPID.calcVelocity(launcherTargetVelocity, launchMotor.getVelocity()));
            if (launchMotor.getVelocity() >= launcherTargetVelocity-50){
                launchingState = LaunchingState.RUNNING;
            }
        }
        else {
            launchingState = LaunchingState.IDLE;
            collectorMotor.setPower(0);
            launchMotor.setPower(0);
            feederLeft.setPower(0);
            feederRight.setPower(0);
        }
    }

    public void run(boolean b){
        if (b){
            launchMotor.setPower(launcherPID.calcVelocity(launcherTargetVelocity, launchMotor.getVelocity()));
            collectorMotor.setDirection(DcMotorSimple.Direction.FORWARD);
            collectorMotor.setPower(0.8);
            feederLeft.setPower(0.8);
            feederRight.setPower(0.8);
        }
        else {
            launchingState = LaunchingState.RELEASED;
            releasedTime = System.currentTimeMillis();
        }
    }

    public void released(boolean b){
        if (b){
            launchMotor.setPower(launcherPID.calcVelocity(launcherTargetVelocity, launchMotor.getVelocity()));
            launchingState = LaunchingState.RUNNING;
        }
        else {
            if (System.currentTimeMillis() - releasedTime > 1500){
                launchMotor.setPower(launcherPID.calcVelocity(launcherTargetVelocity, launchMotor.getVelocity()));
                launchingState = LaunchingState.IDLE;
                collectorMotor.setPower(0);
                launchMotor.setPower(0);
                feederLeft.setPower(0);
                feederRight.setPower(0);
            }
        }
    }

    public void moveUsingPower(double x, double y, double turn, double powerFactor){
        // Denominator is the largest motor power (absolute value) or
        // This ensures all the powers maintain the correct ratio, but only when
        // at least one is out of the range [-1, 1]
        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(turn), 1);
        double leftFront = ((y - x - turn) / denominator) * powerFactor;
        double leftRear = ((y + x - turn) / denominator) * powerFactor;
        double rightFront = ((y + x + turn) / denominator) * powerFactor;
        double rightRear = ((y - x + turn) / denominator) * powerFactor;

        this.leftFront.setPower(leftFront);
        this.rightFront.setPower(rightFront);
        this.rightRear.setPower(rightRear);
        this.leftRear.setPower(leftRear);

        telemetry.clear();
        telemetry.addData("Flywheel Velocity", launchMotor.getPower());
        telemetry.addData("LFront",leftFront);
        telemetry.update();
    }
    public void feeders (boolean b){
        if (launchingState == LaunchingState.IDLE){
            feederLeft.setDirection(DcMotorSimple.Direction.FORWARD);
            feederRight.setDirection(DcMotorSimple.Direction.FORWARD);
            feederLeft.setPower(0.5);
            feederRight.setPower(0.5);
        }
        else {
            feederLeft.setDirection(DcMotorSimple.Direction.REVERSE);
            feederRight.setDirection(DcMotorSimple.Direction.REVERSE);
        }
    }
}