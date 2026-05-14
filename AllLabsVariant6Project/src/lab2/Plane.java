package lab2;

import java.util.Locale;

/**
 * Базовый класс «Самолет».
 */
public class Plane {
    protected String model;
    protected double maxFlightRange;
    protected double x;
    protected double y;

    public Plane(String model, double maxFlightRange, double x, double y) {
        this.model = model;
        this.maxFlightRange = maxFlightRange;
        this.x = x;
        this.y = y;
    }

    public void setCoordinates(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setMaxFlightRange(double maxFlightRange) {
        this.maxFlightRange = maxFlightRange;
    }

    public double distanceTo(double targetX, double targetY) {
        return Math.sqrt(Math.pow(targetX - x, 2) +
                         Math.pow(targetY - y, 2));
    }

    public String checkFlightPossibility(double targetX, double targetY) {
        double distance = distanceTo(targetX, targetY);
        String result = distance <= maxFlightRange ? "возможен" : "невозможен";
        return String.format(Locale.US,
                "Долет %s: distance = %.2f км, range = %.2f км.",
                result, distance, maxFlightRange);
    }

    public void printInfo() {
        System.out.println("Самолет: " + model);
        System.out.printf(Locale.US, "Координаты: (%.2f; %.2f)%n", x, y);
        System.out.printf(Locale.US, "Дальность полета: %.2f км%n", maxFlightRange);
    }
}
