package org.firstinspires.ftc.teamcode.teleop;

import static org.firstinspires.ftc.teamcode.robot.hardware.pinpoint;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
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

        hardware.initializare(hardwareMap);

        pinpoint.resetPosAndIMU();
        pinpoint.recalibrateIMU();hardware.ring.setPosition(0.5);
        PIDFCoefficients coeficienti = new PIDFCoefficients(410,0,0,15.9);
        hardware.shooterD.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
        hardware.shooterS.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
        variabile.stare stare= variabile.stare.IDLE;
        waitForStart();

        while(opModeIsActive() && !isStopRequested())
        {
            hardware.shooterD.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
            hardware.shooterS.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
            pinpoint.update();
            //DRIVE
            drive.drive_RC(-gamepad1.right_stick_x,gamepad1.right_stick_y,-gamepad1.left_stick_x, hardware.fs, hardware.fd, hardware.ss, hardware.sd);
            hardware.ring.setPosition(tureta.calculator_unghi(X_COS,Y_COS, pinpoint.getHeading(AngleUnit.RADIANS), pinpoint.getPosX(DistanceUnit.METER),pinpoint.getPosY(DistanceUnit.METER)));

            last.bumper_left = current.bumper_left;
            current.bumper_left = gamepad1.left_bumper;
            if(current.bumper_left && !last.bumper_left){
                if(bara_pos==0.325)bara_pos=1;
                else bara_pos=0.325;
            }

            functii.bara(bara_pos);
            functii.intake(gamepad1.right_trigger-gamepad1.left_trigger);
            functii.transfer(gamepad1.right_trigger);
            //LOGICA STARI
            switch(stare){
                case IDLE:
                    //functii.intake(gamepad1.right_trigger-gamepad1.left_trigger);
                    //functii.transfer(gamepad1.right_trigger);
                    //functii.consent(1);
                    //functii.shooters(1100);
                    break;
                case PREP:
                    //functii.shooters(1400);
                    break;
                case SHOOT:
                    break;
            }

            functii.shooters(variabile.lansare);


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



            telemetry.addData("X: ", pinpoint.getPosX(DistanceUnit.METER));
            telemetry.addData("Y: ", pinpoint.getPosY(DistanceUnit.METER));
            telemetry.addData("HEADING: ", pinpoint.getHeading(AngleUnit.RADIANS));
            telemetry.addData("VELOCITY: ", hardware.shooterS.getVelocity());
            telemetry.addData("ASKED: ", variabile.lansare);
            telemetry.update();


        }
    }

}
