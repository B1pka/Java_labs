package lab2;

/**
 * Лабораторная работа №2, вариант 6.
 * Демонстрация наследования: Plane -> MilitaryPlane.
 */
public class Lab2Variant6 {
    public static void main(String[] args) {
        Plane plane = new Plane("Boeing 737", 5600, 0, 0);
        System.out.println("=== Базовый класс Plane ===");
        plane.printInfo();
        System.out.println(plane.checkFlightPossibility(3000, 4000));
        System.out.println(plane.checkFlightPossibility(6000, 6000));

        plane.setCoordinates(1000, 1000);
        plane.setMaxFlightRange(7000);
        System.out.println("\nПосле модификации полей Plane:");
        plane.printInfo();
        System.out.println(plane.checkFlightPossibility(6000, 6000));

        MilitaryPlane fighter = new MilitaryPlane("Су-35", 3600, 100, 200,
                                                  6, 150);
        System.out.println("\n=== Производный класс MilitaryPlane ===");
        fighter.printInfo();
        System.out.println(fighter.checkFlightPossibility(2100, 2200));
        System.out.println(fighter.checkTargetHit(200, 250));
        System.out.println(fighter.checkTargetHit(500, 500));

        fighter.setMissileCount(0);
        fighter.setMaxTargetRange(300);
        System.out.println("\nПосле модификации полей MilitaryPlane:");
        fighter.printInfo();
        System.out.println(fighter.checkTargetHit(200, 250));
    }
}
