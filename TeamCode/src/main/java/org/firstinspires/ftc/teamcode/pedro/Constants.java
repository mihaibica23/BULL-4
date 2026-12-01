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
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h,localizerConfig),
                new Mecanum(h,drivetrainConfig),
                new Foresight(foresightConfig)
        );

    }
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("motor_fs");
        c.frontRightName.set("motor_fd");
        c.backLeftName.set("motor_ss");
        c.backRightName.set("motor_sd");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pin");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(1.0523531756063147);
        c.yPodOffset.set(-2.4104553883469952);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.42903051299954226);
                Controller secondaryTranslationalForward = Controller.proportional(0.15851531064688973);
                Controller primaryTranslationalLateral = Controller.proportional(0.8257838090798715);
                Controller secondaryTranslationalLateral = Controller.proportional(0.3051050521052505);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.014169565411500345));
                c.brake.set(Controller.proportionalFeedforward(0.012044130599775292));

                c.headingFeedback.set(Controller.proportional(6.286541058009869));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04469737581499234, 0.008947663042945385));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08422101203770348, 0.04936002762274863));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.001755444214550296, 0.0023797202318557717));

                c.maxAchievableForwardVelocity.set(72.02863954249491);
                c.maxAchievableStrafeVelocity.set(56.74008321045254);
                c.naturalForwardDeceleration.set(38.10056848167188);
                c.naturalStrafeDeceleration.set(72.41634666020624);
            }
    );
}