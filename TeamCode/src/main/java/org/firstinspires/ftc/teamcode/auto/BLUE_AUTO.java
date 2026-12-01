package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.robot.functii;
import org.firstinspires.ftc.teamcode.robot.functii_auto;
import org.firstinspires.ftc.teamcode.robot.hardware;
import org.firstinspires.ftc.teamcode.robot.hardware_auto;


@Autonomous(name="BLUE_AUTO")

public class BLUE_AUTO extends LinearOpMode {
    //INITIALIZARE FOLLOWER
    private Follower follower;
    private int pathState;

    //INITIALIZARE POZITII RUTINA
    private final Pose startPose = new Pose(0,0, 0);
    private final Pose int_bar_1 = new Pose(-12.51,8.849, 0);
    private final Pose flower1 = new Pose(-4.816,8.731, 0);
    private final Pose interimar_mers_1 = new Pose(-24.32,-4.24, 0);
    private final Pose shoot = new Pose(-125.18,-2.043, 0);
    private final Pose int_bar_2 = new Pose(-91,32.530, 1.57);
    private final Pose flower2 = new Pose(-91,36, 1.57);
    private final Pose interimar_mers_2 = new Pose(-111.1,18.70, 0.785);
    private final Pose parking = new Pose(-33.54,50.520, 0);
    ElapsedTime timpJOC = new ElapsedTime();
    public ElapsedTime timer = new ElapsedTime();

    public void buildPaths()
    {
        floare_1 = Paths.path(
                Paths.line(startPose, int_bar_1)
                        .linear(startPose.heading(), int_bar_1.heading()),

                Paths.line(int_bar_1, flower1)
                        .linear(int_bar_1.heading(), flower1.heading())
        );
        migrare = Paths.path(
                Paths.line(flower1, interimar_mers_1)
                        .linear(flower1.heading(), interimar_mers_1.heading()),

                Paths.line(interimar_mers_1, shoot)
                        .linear(interimar_mers_1.heading(), shoot.heading())
        );
        floare_2 = Paths.path(
                Paths.line(shoot, int_bar_2)
                        .linear(shoot.heading(), int_bar_2.heading()),

                Paths.line(int_bar_2, flower2)
                        .linear(int_bar_2.heading(), flower2.heading())
        );
        trage = Paths.path(
                Paths.line(flower2, shoot)
                        .linear(flower2.heading(), shoot.heading())
        );
        park = Paths.path(
                Paths.line(shoot, interimar_mers_2)
                        .linear(shoot.heading(), interimar_mers_2.heading()),

                Paths.line(interimar_mers_2, parking)
                        .linear(interimar_mers_2.heading(), parking.heading())
        );

    }

    private Path floare_1, migrare, floare_2, park,trage;



    public void autonomousSequence(ElapsedTime timpJoc) {

        switch (pathState) {

            case 0:
                functii_auto.shooters(1530);
                woosh1();
                functii_auto.shooters(1200);
                follower.follow(floare_1);
                pathState = 1;
                break;

            case 1:
                functii_auto.bara(0.325);
                if (!follower.isBusy()) {
                    follower.stop();
                    functii_auto.sasiu(0);
                    timer.reset();
                    while(timer.seconds()<2 && !isStopRequested()) functii_auto.intake(1);
                    functii_auto.intake(0);
                    hardware_auto.ring.setPosition(0.5);
                    functii_auto.bara(1);
                    follower.follow(migrare);
                    pathState = 2;
                }
                break;

            case 2:
                if (!follower.isBusy()) {
                    follower.stop();
                    functii_auto.sasiu(0);
                    woosh();
                    functii_auto.bara(0.325);
                    follower.follow(floare_2);
                    pathState = 3;
                }
                break;

            case 3:
                if (!follower.isBusy()) {
                    follower.stop();
                    functii_auto.sasiu(0);
                    timer.reset();
                    while(timer.seconds()<2 && !isStopRequested()) functii_auto.intake(1);
                    functii_auto.intake(0);
                    functii_auto.bara(1);
                    follower.follow(trage);
                    pathState = 4;
                }
                break;

            case 4:
                if (!follower.isBusy()) {
                    // Autonomous finished
                    follower.stop();
                    functii_auto.sasiu(0);
                    woosh();
                    follower.follow(park);
                    pathState = 5;
                }
                break;
        }
    }


    @Override
    public void runOpMode() throws InterruptedException {

        follower = Constants.create(hardwareMap);

        follower.setPose(startPose);

        buildPaths();

        telemetry.addLine("BLUE READY");
        telemetry.update();
        hardware_auto.initializare(hardwareMap);
        PIDFCoefficients coeficienti = new PIDFCoefficients(410,0,0,15.9);
        hardware_auto.shooterD.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
        hardware_auto.shooterS.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
        waitForStart();

        if (isStopRequested()) return;

        pathState = 0;
        timpJOC.reset();
        timer.reset();
        while (opModeIsActive()) {

            follower.update();
            autonomousSequence(timpJOC);

            telemetry.addData("Path State", pathState);
            telemetry.addData("X:", follower.pose().x());
            telemetry.addData("Y:", follower.pose().y());
            telemetry.addData("HEADING:", follower.pose().heading());
            telemetry.addData("Busy", follower.isBusy());
            telemetry.update();
        }
    }

    public void woosh()
    {
        timer.reset();
        functii_auto.consent(0);
        while(!isStopRequested() && timer.seconds()<1.8)
        {
            telemetry.addData("VELOCITY:", hardware_auto.shooterS.getVelocity());
            if(timer.seconds()>0.4){
            functii_auto.shooters(1210); //
            functii_auto.intake(1);
            functii_auto.transfer(1);}
            telemetry.update();
        }
        functii_auto.intake(0);
        functii_auto.transfer(0);
        functii_auto.consent(1);

    }
    public void woosh1()
    {
        timer.reset();
        functii_auto.consent(0);
        while(!isStopRequested() && timer.seconds()<6 )
        {
            telemetry.addData("VELOCITY:", hardware_auto.shooterS.getVelocity());
            if(timer.seconds()>5){
            functii_auto.shooters(1545);
            functii_auto.intake(1);
            functii_auto.transfer(1);}
            telemetry.update();
        }
        functii_auto.intake(0);
        functii_auto.transfer(0);
        functii_auto.consent(1);

    }
}
