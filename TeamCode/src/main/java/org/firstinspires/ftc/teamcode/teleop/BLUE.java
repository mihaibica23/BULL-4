package org.firstinspires.ftc.teamcode.teleop;

import static org.firstinspires.ftc.teamcode.robot.hardware.pinpoint;

import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.robot.current;
import org.firstinspires.ftc.teamcode.robot.functii;
import org.firstinspires.ftc.teamcode.robot.hardware;
import org.firstinspires.ftc.teamcode.robot.drive;
import org.firstinspires.ftc.teamcode.robot.last;
import org.firstinspires.ftc.teamcode.robot.tureta;
import org.firstinspires.ftc.teamcode.robot.variabile;


@TeleOp(name="BLUE")

public class BLUE extends LinearOpMode {
    public void runOpMode() throws InterruptedException {

        double X_COS=1.635;
        double Y_COS=0;
        double VITEZA_LANSARE=0;
        double bara_pos = 0.325;
        Follower follower;

        hardware.initializare(hardwareMap);
        follower = Constants.create(hardwareMap);
        pinpoint.resetPosAndIMU();
        pinpoint.recalibrateIMU();

        hardware.ring.setPosition(0.5);
        PIDFCoefficients coeficienti = new PIDFCoefficients(410,0,0,15.9);
        hardware.shooterD.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
        hardware.shooterS.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
        variabile.stare stare= variabile.stare.IDLE;

        waitForStart();

        final Pose startPose = new Pose(0,0, 0);
        final Pose far = new Pose(125.18,0, 3.14);
        Path shoot_close, shoot_far;

        follower.setPose(startPose);

        boolean PREGATIT=false, LANSAT=false, NUCLEAR_CONSENT=false;
        ElapsedTime timer_tras = new ElapsedTime();
        while(opModeIsActive() && !isStopRequested())
        {
            hardware.shooterD.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
            hardware.shooterS.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
            pinpoint.update();
            //DRIVE
            if(!follower.isBusy()) drive.drive_RC(-gamepad1.right_stick_x,gamepad1.right_stick_y,-gamepad1.left_stick_x, hardware.fs, hardware.fd, hardware.ss, hardware.sd);
            hardware.ring.setPosition(tureta.calculator_unghi(X_COS,Y_COS, pinpoint.getHeading(AngleUnit.RADIANS), pinpoint.getPosX(DistanceUnit.METER),pinpoint.getPosY(DistanceUnit.METER)));

            last.bumper_left = current.bumper_left;
            current.bumper_left = gamepad1.left_bumper;
            if(current.bumper_left && !last.bumper_left){
                if(bara_pos==0.325)bara_pos=1;
                else bara_pos=0.325;
            }



            //LOGICA STARI
            switch(stare){
                case IDLE:
                    functii.intake(gamepad1.right_trigger-gamepad1.left_trigger);
                    functii.transfer(gamepad1.right_trigger);
                    functii.consent(1);
                    functii.shooters(1200);
                    functii.bara(bara_pos);
                    break;
                case PREP:
                    functii.shooters(1600);
                    functii.bara(bara_pos);

                    break;
                case SHOOT:
                    follower.hold(follower.pose());
                    if(hardware.shooterS.getVelocity()>1550) PREGATIT=true;
                    if(PREGATIT && !NUCLEAR_CONSENT){NUCLEAR_CONSENT=true; timer_tras.reset();}
                    if(NUCLEAR_CONSENT)
                    {
                        functii.consent(0);
                        if(timer_tras.seconds()>0.1){functii.intake(1);functii.transfer(1);}
                        if(timer_tras.seconds()>0.8){stare = variabile.stare.IDLE; PREGATIT=false; NUCLEAR_CONSENT=false; follower.stop();}
                    }
                    break;
            }

            //functii.shooters(variabile.lansare);


            //SCHIMBARE STARI
            last.cross= current.cross;
            current.cross = gamepad1.cross;
            if(current.cross && !last.cross)
            {
                switch (stare){
                    case IDLE:
                        stare = variabile.stare.PREP;
                        break;
                    case PREP:
                        stare = variabile.stare.SHOOT;
                }
            }

            //ANULARE STARE
            last.circle = current.circle;
            current.circle = gamepad1.circle;
            if(current.circle && !last.circle) stare = variabile.stare.IDLE;


            //RECALIBRARE ODOMETRIE
            last.ps = current.ps;
            current.ps = gamepad1.ps;
            if(current.ps && !last.ps)
            {
                pinpoint.resetPosAndIMU();
                pinpoint.recalibrateIMU();
                follower.setPose(startPose);
            }

            // PATH BUILDER




            //AUTOMATIZARE POZ APROPIATA = POZ DE RESET
            if(follower.pose().x()!=startPose.x() || follower.pose().y()!=startPose.y() || follower.pose().heading()!=startPose.heading()) {
                shoot_close = Paths.path(
                        Paths.line(follower.pose(), startPose)
                                .linear(follower.pose().heading(), startPose.heading())
                );
                last.down = current.down;
                current.down = gamepad1.dpad_down;
                if (current.down && !last.down) {
                    follower.follow(shoot_close);
                    stare = variabile.stare.PREP;
                }
            }

            //AUTOMATIZARE POZ DEPARTATA = POZITIA OPUSA DE RESET
            if(follower.pose().x()!=far.x() || follower.pose().y()!=far.y() || follower.pose().heading() !=far.heading()) {
                shoot_far = Paths.path(
                        Paths.line(follower.pose(), far)
                                .linear(follower.pose().heading(), far.heading())
                );

                last.up = current.up;
                current.up = gamepad1.dpad_up;
                if (current.up && !last.up) {
                    follower.follow(shoot_far);
                    stare = variabile.stare.PREP;
                }
            }
            //AUTOMATIZARE POZ DEPARTATA = POZITIA OPUSA DE RESET
            last.left = current.left;
            current.left = gamepad1.dpad_left;
            if(current.left && !last.left)
            {
                stare = variabile.stare.PREP;
                follower.stop();
            }


            telemetry.addData("X: ", pinpoint.getPosX(DistanceUnit.METER));
            telemetry.addData("Y: ", pinpoint.getPosY(DistanceUnit.METER));
            telemetry.addData("X(in): ", follower.pose().x());
            telemetry.addData("Y(in): ", follower.pose().y());
            telemetry.addData("HEADING: ", pinpoint.getHeading(AngleUnit.RADIANS));
            telemetry.addData("VELOCITY: ", hardware.shooterS.getVelocity());
            telemetry.addData("ASKED: ", variabile.lansare);
            telemetry.update();

            follower.update();

        }
    }

}
