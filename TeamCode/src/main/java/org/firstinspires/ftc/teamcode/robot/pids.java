package org.firstinspires.ftc.teamcode.robot;

public class pids {
    public static double PF(double eroare, double KP, double KF, double speed)
    {
        double out = eroare*KP + KF*speed;
        return Math.min(1, Math.max(-1, out));
    }
}
