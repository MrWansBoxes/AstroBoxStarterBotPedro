package org.firstinspires.ftc.teamcode.pedroPathing;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous(name = "Pedro Pathing Autonomous", group = "Autonomous")
@Configurable // Panels
public class AutoBlue extends OpMode {

    private TelemetryManager panelsTelemetry; // Panels Telemetry instance
    public Follower follower; // Pedro Pathing follower instance
    private int pathState; // Current autonomous path state (state machine)
    private Paths paths; // Paths defined in the Paths class

    @Override
    public void init() {
        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();

        follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(new Pose(72, 8, Math.toRadians(90)));

        paths = new Paths(follower); // Build paths

        panelsTelemetry.debug("Status", "Initialized");
        panelsTelemetry.update(telemetry);
    }

    @Override
    public void loop() {
        follower.update(); // Update Pedro Pathing
        pathState = autonomousPathUpdate(); // Update autonomous state machine

        // Log values to Panels and Driver Station
        panelsTelemetry.debug("Path State", pathState);
        panelsTelemetry.debug("X", follower.getPose().getX());
        panelsTelemetry.debug("Y", follower.getPose().getY());
        panelsTelemetry.debug("Heading", follower.getPose().getHeading());
        panelsTelemetry.update(telemetry);
    }

    public static class Paths {

        public PathChain ShootPreload;
        public PathChain IntakePath1;
        public PathChain Intake1;
        public PathChain ShootposiPath1;
        public PathChain IntakePath2;
        public PathChain Intake2;
        public PathChain Empty;
        public PathChain ShootposiPath2;
        public PathChain IntakePath3;
        public PathChain Intake3;
        public PathChain ShootposiPath3;
        public PathChain Park;

        public Paths(Follower follower) {
            ShootPreload = follower
                    .pathBuilder()
                    .addPath(
                            new BezierLine(new Pose(56.000, 8.000), new Pose(58.093, 10.991))
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(110))
                    .build();

            IntakePath1 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(58.093, 10.991),
                                    new Pose(56.972, 29.832),
                                    new Pose(40.374, 35.888)
                            )
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(110), Math.toRadians(180))
                    .build();

            Intake1 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierLine(new Pose(40.374, 35.888), new Pose(8.523, 36.336))
                    )
                    .setTangentHeadingInterpolation()
                    .build();

            ShootposiPath1 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(8.523, 36.336),
                                    new Pose(40.150, 36.561),
                                    new Pose(58.318, 10.991)
                            )
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(110))
                    .build();

            IntakePath2 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(58.318, 10.991),
                                    new Pose(62.804, 39.252),
                                    new Pose(45.757, 59.888)
                            )
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(110), Math.toRadians(180))
                    .build();

            Intake2 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierLine(new Pose(45.757, 59.888), new Pose(8.075, 59.439))
                    )
                    .setTangentHeadingInterpolation()
                    .build();

            Empty = follower
                    .pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(8.075, 59.439),
                                    new Pose(39.477, 59.439),
                                    new Pose(15.477, 65.944)
                            )
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(180))
                    .build();

            ShootposiPath2 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(15.477, 65.944),
                                    new Pose(48.673, 53.383),
                                    new Pose(58.318, 11.215)
                            )
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(110))
                    .build();

            IntakePath3 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(58.318, 11.215),
                                    new Pose(61.234, 48.897),
                                    new Pose(41.495, 84.336)
                            )
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(110), Math.toRadians(180))
                    .build();

            Intake3 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierLine(new Pose(41.495, 84.336), new Pose(15.028, 84.561))
                    )
                    .setTangentHeadingInterpolation()
                    .build();

            ShootposiPath3 = follower
                    .pathBuilder()
                    .addPath(
                            new BezierCurve(
                                    new Pose(15.028, 84.561),
                                    new Pose(67.738, 74.916),
                                    new Pose(58.542, 10.991)
                            )
                    )
                    .setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(110))
                    .build();

            Park = follower
                    .pathBuilder()
                    .addPath(
                            new BezierLine(new Pose(58.542, 10.991), new Pose(37.682, 10.766))
                    )
                    .setTangentHeadingInterpolation()
                    .build();
        }
    }

    public int autonomousPathUpdate() {
        // Add your state machine HereVBNM
        return pathState;
    }
}