package frc.robot.utils;


/**
 * author @Shourya Patel
 */

 public class RectToPolar {

    // Returns r (distance from origin)
    public static double getLength(double x, double y) {
        return Math.hypot(x, y); // sqrt(x^2 + y^2)
    }

    // (Optional) Returns theta in radians
    public static double getAngle(double x, double y) {
        return Math.atan2(y, x);
    }

    public static void main(String[] args) {
        double xMeters = 3.0;
        double yMeters = 4.0;

        double length = RectToPolar.getLength(xMeters, yMeters);
        double angle = RectToPolar.getAngle(xMeters, yMeters);

        System.out.println("length = " + length);
        System.out.println("angle (radians) = " + angle);
    }
}
