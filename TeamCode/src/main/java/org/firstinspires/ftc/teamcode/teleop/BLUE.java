package org.firstinspires.ftc.teamcode.teleop;

import static org.firstinspires.ftc.teamcode.robot.hardware.pinpoint;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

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
    private double X_COS=1.635;
    private double Y_COS=0;
    public void runOpMode() throws InterruptedException {

        hardware.initializare(hardwareMap);

        pinpoint.resetPosAndIMU();
        pinpoint.recalibrateIMU();hardware.ring.setPosition(1);

        double bara_pos = 0.325;

        variabile.stare stare= variabile.stare.IDLE;
        waitForStart();

        while(opModeIsActive() && !isStopRequested())
        {
            pinpoint.update();
            //DRIVE
            drive.drive_RC(-gamepad1.right_stick_x,gamepad1.right_stick_y,-gamepad1.left_stick_x, hardware.fs, hardware.fd, hardware.ss, hardware.sd);
            hardware.ring.setPosition(tureta.calculator_unghi(X_COS,Y_COS, pinpoint.getHeading(AngleUnit.RADIANS), pinpoint.getPosX(DistanceUnit.METER),pinpoint.getPosY(DistanceUnit.METER)));


            //LOGICA STARI
            /*switch(stare){
                case IDLE:

                    break;
                case variabile.stare.PREP:
                    break;
                case variabile.stare.SHOOT:
                    break;
            }*/
            //functii.transfer(1);
            //functii.shooters(1);

            last.bumper_left = current.bumper_left;
            current.bumper_left = gamepad1.left_bumper;
            if(current.bumper_left && !last.bumper_left){
                if(bara_pos==0.325)bara_pos=1;
                else bara_pos=0.325;
            }

            functii.bara(bara_pos);
            functii.shooters(0.8);
            functii.transfer(1);
            functii.intake(gamepad1.right_trigger-gamepad1.left_trigger);

            telemetry.addData("X: ", pinpoint.getPosX(DistanceUnit.METER));
            telemetry.addData("Y: ", pinpoint.getPosY(DistanceUnit.METER));
            telemetry.addData("HEADING: ", pinpoint.getHeading(AngleUnit.RADIANS));
            telemetry.update();


        }
    }

}
