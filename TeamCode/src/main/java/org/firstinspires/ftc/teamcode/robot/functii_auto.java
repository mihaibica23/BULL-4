package org.firstinspires.ftc.teamcode.robot;

public class functii_auto {
    public static void intake(double power){
        hardware_auto.transfer1.setPower(-power);
    }
    public static void transfer(double power)
    {
        hardware_auto.transfer2.setPower(power);
    }

    public static void shooters(double power)
    {
        hardware_auto.shooterS.setVelocity(power);
        hardware_auto.shooterD.setVelocity(-power);
    }

    public static void bara(double unghi){
        hardware_auto.baraD.setPosition(unghi);
        hardware_auto.baraS.setPosition(unghi);
    }
    public static void consent(double unghi)
    {
        hardware_auto.consent.setPosition(unghi);
    }

    public static void sasiu(double power)
    {
        hardware_auto.fs.setPower(power);
        hardware_auto.fd.setPower(power);
        hardware_auto.ss.setPower(power);
        hardware_auto.sd.setPower(power);
    }

}


