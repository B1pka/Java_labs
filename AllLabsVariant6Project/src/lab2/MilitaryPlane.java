package lab2;

import java.util.Locale;

/**
 * Производный класс «Военный самолет».
 */
public class MilitaryPlane extends Plane {
    private int missileCount;
    private double maxTargetRange;

    public MilitaryPlane(String model, double maxFlightRange, double x, double y,
                         int missileCount, double maxTargetRange) {
        super(model, maxFlightRange, x, y);
        this.missileCount = missileCount;
        this.maxTargetRange = maxTargetRange;
    }

    public void setMissileCount(int missileCount) {
        this.missileCount = missileCount;
    }

    public void setMaxTargetRange(double maxTargetRange) {
        this.maxTargetRange = maxTargetRange;
    }

    public String checkTargetHit(double targetX, double targetY) {
        if (missileCount <= 0) {
            return "Поражение невозможно: ракет нет.";
        }

        double distance = distanceTo(targetX, targetY);
        String result = distance <= maxTargetRange ? "возможно" : "невозможно";
        return String.format(Locale.US,
                "Поражение %s: distance = %.2f км, range = %.2f км.",
                result, distance, maxTargetRange);
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Количество ракет: " + missileCount);
        System.out.printf(Locale.US, "Дальность поражения: %.2f км%n",
                          maxTargetRange);
    }
}
