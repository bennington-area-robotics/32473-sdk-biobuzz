package org.firstinspires.ftc.teamcode.core.implementations;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import dev.cjomaa.hww.core.TeleOpCore;
import dev.cjomaa.hww.hardware.SmartMotor;
import dev.cjomaa.hww.hardware.SmartServo;
import dev.cjomaa.hww.utilities.Direction;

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
    private SmartServo turretAim;
    private int power;
    private long releasedTime;
    private enum LaunchingState{
        IDLE,
        LAUNCH_RUNNING,
        RUNNING,
        RELEASED,
    }
    private LaunchingState launchingState = LaunchingState.IDLE;
    private static final double LAUNCHER_TARGET_VELOCITY = 700;
    @Override
    protected void onInitialize() {
        leftFront = hardware.motor("LFront");
        // turretEncoder = hardwareMap.dcMotor.get("turretEncoder");
        rightFront = hardware.motor("RFront");
        leftRear = hardware.motor("LRear");
        rightRear = hardware.motor("RRear");
        turretAim = hardware.servo("turretAim");
        launchMotor = hardware.motor("launchMotor");
        collectorMotor = hardware.motor("collectorMotor");
        feederLeft = hardware.motor("feederLeft");
        feederRight = hardware.motor("feederRight");
        power = 0;

        leftFront.setDirection(Direction.REVERSE);
        rightFront.setDirection(Direction.FORWARD);
        leftRear.setDirection(Direction.FORWARD);
        rightRear.setDirection(Direction.REVERSE);
        feederLeft.setDirection(Direction.REVERSE);
        feederRight.setDirection(Direction.REVERSE);
        collectorMotor.setDirection(Direction.REVERSE);
        turretAim.setDirection(Servo.Direction.REVERSE);
        leftFront.setBrake(true);
        rightFront.setBrake(true);
        leftRear.setBrake(true);
        rightRear.setBrake(true);
        feederLeft.setBrake(true);
        feederRight.setBrake(true);
        collectorMotor.setBrake(false);
        launchMotor.setBrake(true);
        launchMotor.setDirection(Direction.REVERSE);
        launchMotor.getRaw().setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        display.show("Flywheel Vel", launchMotor::getVelocity);
        // turretEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // turretEncoder.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    @Override
    protected void onTick() {
        moveUsingPower(gamepad1.leftStickX,gamepad1.leftStickY,gamepad1.rightStickX,1);
        collection(gamepad1.xPressed(),gamepad1.aPressed());
        turretControl(gamepad1.dpadLeft,gamepad1.dpadRight);
        launch(gamepad1.b);
        feeders();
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
                collectorMotor.setDirection(Direction.REVERSE);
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
                collectorMotor.setDirection(Direction.FORWARD);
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


    private double launcherPower() {
        // Preserve the original velocity loop's feedforward and 50-tick/s feedback deadband.
        double error = LAUNCHER_TARGET_VELOCITY - launchMotor.getVelocity();
        double feedforward = 0.0005 * LAUNCHER_TARGET_VELOCITY;
        return Math.abs(error) > 50 ? feedforward + 0.0001 * error : feedforward;
    }

    public void launchRun(boolean b){
        if (b){
            launchMotor.setPower(launcherPower());
            if (launchMotor.getVelocity() >= LAUNCHER_TARGET_VELOCITY){
                launchingState = LaunchingState.RUNNING;
            }
        }
        else {
            launchingState = LaunchingState.IDLE;
            collectorMotor.setPower(0);
            launchMotor.setPower(0);
        }
    }

    public void run(boolean b){
        if (b){
            launchMotor.setPower(launcherPower());
            collectorMotor.setDirection(Direction.FORWARD);
            collectorMotor.setPower(0.8);
            feederLeft.setPower(0.95);
            feederRight.setPower(0.95);
        }
        else {
            launchingState = LaunchingState.RELEASED;
            releasedTime = System.currentTimeMillis();
        }
    }

    public void released(boolean b){
        if (b){
            launchMotor.setPower(launcherPower());
            launchingState = LaunchingState.RUNNING;
        }
        else {
            if (System.currentTimeMillis() - releasedTime > 1500){
                launchMotor.setPower(launcherPower());
                launchingState = LaunchingState.IDLE;
                collectorMotor.setPower(0);
                launchMotor.setPower(0);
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

        display.put("LFront", leftFront);
    }
    public void feeders (){
        if (launchingState == LaunchingState.IDLE){
            feederLeft.setDirection(Direction.FORWARD);
            feederRight.setDirection(Direction.FORWARD);
            feederLeft.setPower(0.5);
            feederRight.setPower(0.5);
        }
        else {
            feederLeft.setDirection(Direction.REVERSE);
            feederRight.setDirection(Direction.REVERSE);
        }
    }
}
