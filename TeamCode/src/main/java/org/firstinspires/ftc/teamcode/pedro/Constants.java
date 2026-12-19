package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    // ANTI-SHAKE (2026-12-18): the robot shook in the hold test and on paths. The Foresight tuner computes the
    // feedback kP values for a very fast response (heading ALPHA = 18.25 rad/s), which the real loop cannot keep
    // up with, so the feedback overshoots back and forth. These scales calm the FEEDBACK gains only; the measured
    // velocities, decelerations and braking coefficients are unchanged. Tuner values are kept below.
    // Still shaking -> lower to 0.35 / 0.25. Too soft (drifts, slow to correct, misses the end point) -> raise.
    // 1.0 = exactly what the tuner measured. Backup of the original file: Documents/Ftc Biobuzz/Constants.java.backup-2026-12-18
    public static double HEADING_GAIN_SCALE = 0.5;
    public static double TRANSLATIONAL_GAIN_SCALE = 0.5;

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("fl");
        c.frontRightName.set("fr");
        c.backLeftName.set("bl");
        c.backRightName.set("br");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("Pin");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        c.xPodOffset.set(4.460783530408003);
        c.yPodOffset.set(4.009430051788571);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(TRANSLATIONAL_GAIN_SCALE * 0.4316534791023993);
                Controller secondaryTranslationalForward = Controller.proportional(TRANSLATIONAL_GAIN_SCALE * 0.15948442653495035);
                Controller primaryTranslationalLateral = Controller.proportional(TRANSLATIONAL_GAIN_SCALE * 1.9536076800411086);
                Controller secondaryTranslationalLateral = Controller.proportional(TRANSLATIONAL_GAIN_SCALE * 0.7218058364165727);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.011611522130153864));
                c.brake.set(Controller.proportionalFeedforward(0.009869793810630785));

                c.headingFeedback.set(Controller.proportional(HEADING_GAIN_SCALE * 8.779252878515091));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.07413164189917018, 0.003277803908053272));

                c.linearBrakeCoefficients.set(Matrix.diag(0.11006467261734011, 0.08640817395740603));
                c.quadraticBrakeCoefficients.set(Matrix.diag(8.485876778884586E-4, 8.646231966834049E-4));

                c.maxAchievableForwardVelocity.set(90.109847877156);
                c.maxAchievableStrafeVelocity.set(69.82792254035127);
                c.naturalForwardDeceleration.set(73.38025926154288);
                c.naturalStrafeDeceleration.set(128.6077406831364);
            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}