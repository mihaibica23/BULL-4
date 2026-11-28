package org.firstinspires.ftc.teamcode.robot;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


public class tureta {
    static double RATIE = 1 / 1.37;
    static double TICKS_PER_GRADE = 0.0033;

    public static double calculator_unghi(double X_COS, double Y_COS, double HEADING, double PosX, double PosY) {
        /*double heading_robot = HEADING;
        double x_vector_conector = X_COS - PosX;
        double y_vector_conector = Y_COS - PosY;
        double unghi_tinta_teren = Math.atan2(y_vector_conector, x_vector_conector);
        double unghi_relativ_rad = unghi_tinta_teren - heading_robot;
        unghi_relativ_rad = Math.atan2(Math.sin(unghi_relativ_rad), Math.cos(unghi_relativ_rad));
        double unghi_relativ_grade = Math.toDegrees(unghi_relativ_rad);
        double target_ticks = ((-unghi_relativ_grade * TICKS_PER_GRADE)+0.5)*RATIE;
        return Math.max(0, Math.min(1, target_ticks));*/

        double fieldAngle = Math.atan2(Y_COS - PosY, X_COS - PosX);
        double relativeAngle = AngleUnit.normalizeRadians(fieldAngle - HEADING);
        double clampedTurretAngle = Math.max(-Math.toRadians(150), Math.min(relativeAngle, Math.toRadians(150)));
        double requiredServoAngle = clampedTurretAngle*RATIE;
        double servoPos = 0.5 + (requiredServoAngle/Math.toRadians(300));
        servoPos = Math.max(0.1, Math.min(0.9, servoPos));
        return servoPos;
    }
}