package org.firstinspires.ftc.teamcode.robot;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
public class hardware {
    //DECLARARE MOTOARE DC - FATA_STANGA, FATA_DREAPTA, SPATE_STANGA, SPATE_DREAPTA
    public static DcMotor fs,
            fd,
            ss,
            sd;

    public static DcMotorEx shooterD,
    shooterS,
    transfer1,
    transfer2;


    //DECLARARE MOTOARE SEVO
    public static Servo
            camera,
            baraS,
            baraD,
            ring,
            consent;

    public static GoBildaPinpointDriver pinpoint;
    public static void initializare(HardwareMap hardwareMap)
    {
        //INITIALIZARE MOTOARE DC
        fs=hardwareMap.get(DcMotor.class,"motor_fs");
        fd=hardwareMap.get(DcMotor.class,"motor_fd");
        ss=hardwareMap.get(DcMotor.class,"motor_ss");
        sd=hardwareMap.get(DcMotor.class,"motor_sd");

        shooterD=hardwareMap.get(DcMotorEx.class,"motor_shooterdreapta");
        shooterS=hardwareMap.get(DcMotorEx.class,"motor_shooterstanga");

        transfer1=hardwareMap.get(DcMotorEx.class,"motor_transfer1");
        transfer2=hardwareMap.get(DcMotorEx.class,"motor_transfer2");

        //INITIALIZARE MOTOARE SERVO
        camera = hardwareMap.get(Servo.class, "servo_limelight_susjos");
        baraS = hardwareMap.get(Servo.class, "servo_barafs");
        baraD = hardwareMap.get(Servo.class, "servo_barafd");
        consent = hardwareMap.get(Servo.class, "servo_consent");
        ring = hardwareMap.get(Servo.class, "servo_rotatie_tureta");


        //INVERSARE MOTOARE
        fd.setDirection(DcMotorSimple.Direction.REVERSE);
        sd.setDirection(DcMotorSimple.Direction.REVERSE);
        ring.setDirection(Servo.Direction.REVERSE);
        baraD.setDirection(Servo.Direction.REVERSE);

        //RULARE PE ENCODER
        shooterD.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooterS.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pin");
        pinpoint.setOffsets(-85.427,-66.596, DistanceUnit.MM);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.FORWARD);
    }
}
