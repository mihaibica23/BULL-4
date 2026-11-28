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
        hardware.shooterS.setPower(power);
        hardware.shooterD.setPower(-power);
    }

    public static void bara(double unghi){
        hardware.baraD.setPosition(unghi);
        hardware.baraS.setPosition(unghi);
    }
}
