package org.firstinspires.ftc.teamcode.robot;

public class functii {
    public static void intake(double power){
        hardware.transfer1.setPower(-power);
    }
    public static void transfer(double power)
    {
        hardware.transfer2.setPower(power);
    }

    public static void shooters(double power)
    {
        hardware.shooterS.setVelocity(power);
        hardware.shooterD.setVelocity(-power);
    }

    public static void bara(double unghi){
        hardware.baraD.setPosition(unghi);
        hardware.baraS.setPosition(unghi);
    }
    public static void consent(double unghi)
    {
        hardware.consent.setPosition(unghi);
    }
}
