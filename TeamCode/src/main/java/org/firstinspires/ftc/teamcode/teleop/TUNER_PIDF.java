package org.firstinspires.ftc.teamcode.teleop;

import static org.firstinspires.ftc.teamcode.robot.hardware.pinpoint;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDCoefficients;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.robot.current;
import org.firstinspires.ftc.teamcode.robot.drive;
import org.firstinspires.ftc.teamcode.robot.functii;
import org.firstinspires.ftc.teamcode.robot.hardware;
import org.firstinspires.ftc.teamcode.robot.last;
import org.firstinspires.ftc.teamcode.robot.tureta;
import org.firstinspires.ftc.teamcode.robot.variabile;


@TeleOp(name="TUNER")

public class TUNER_PIDF extends LinearOpMode {
    public void runOpMode() throws InterruptedException {

        double highVelocity=1150;
        double lowVelocity=1150;
        double currentVelocity = lowVelocity;
        hardware.initializare(hardwareMap);
        double KP=0,KF=0;
        double[] stepSizes={10.0, 1.0, 0.1, 0.01, 0.001, 0.0001};
        int stepIndex=1;
        PIDFCoefficients coeficienti = new PIDFCoefficients(KP,0,0,KF);
        hardware.shooterD.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
        hardware.shooterS.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
        waitForStart();


        while(opModeIsActive() && !isStopRequested())
        {

            if(gamepad1.yWasReleased()){
                if(currentVelocity==highVelocity) currentVelocity=lowVelocity;
                else currentVelocity=highVelocity;
            }


            if(gamepad1.bWasPressed()) stepIndex = (stepIndex+1) % stepSizes.length;

            if(gamepad1.dpadLeftWasPressed()) KF+=stepSizes[stepIndex];
            if(gamepad1.dpadRightWasPressed()) KF-=stepSizes[stepIndex];

            if(gamepad1.dpadUpWasPressed()) KP+=stepSizes[stepIndex];
            if(gamepad1.dpadDownWasPressed()) KP-=stepSizes[stepIndex];

            coeficienti = new PIDFCoefficients(KP,0,0,KF);
            hardware.shooterD.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
            hardware.shooterS.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,coeficienti);
            functii.shooters(currentVelocity);

            double curr = hardware.shooterS.getVelocity();
            double eroare = currentVelocity-curr;


            telemetry.addData("TARGET: ", currentVelocity);
            telemetry.addData("CURRENT: ", curr);
            telemetry.addData("EROARE: ", eroare);
            telemetry.addData("KP: ", "-----------------------");
            telemetry.addData("KP: ", "%.4f",KP);
            telemetry.addData("KF: ", "%.4f",KF);
            telemetry.addData("STEP SIZE: ", "%.4f",stepSizes[stepIndex]);
            telemetry.update();
        }
    }

}
