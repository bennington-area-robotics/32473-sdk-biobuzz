# BIOBUZZ robot

This is Bennington Area Robotics' TeamCode on HWW. Start with the active opmode in
`TeamCode/src/main/java/org/firstinspires/ftc/teamcode/core/implementations/` and follow its hardware calls before changing behavior.

- `TeleopDriveTest` owns the current driver controls, including robot-centric mecanum drive, collection, turret servo, launcher and feeders. It drives the four motors directly. Its motor directions and joystick mixing are part of its driver setup.
- `AutoBlueGarden`, `AutoBlueLaunch`, `AutoRedGarden` and `AutoRedLaunch` each supply three waypoints to `AutoMinorTomBase`, which follows two straight paths. `AutoDriveTest` uses `MinorTomBase` and runs the collector after driving. When overriding `MinorTomBase.onInitialize()` or `onTick()`, call the parent hook to initialize or update its Pedro follower.
- These autos create their own Pedro follower and update it once per active loop. The HWW `robot.drive` lifecycle applies when an opmode uses a shared HWW robot. The current opmodes do not use auto-to-teleop handoffs.
- `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/pedro/Constants.java` holds the team's mecanum directions, Pinpoint pod calibration and Foresight tuning. Preserve these settings through HWW updates. The current auto waypoints are direct Pedro poses in inches and radians.

Verify autonomous poses and paths, Pinpoint tracking, driver controls, and launcher and feeder operation on the robot after a framework update.
