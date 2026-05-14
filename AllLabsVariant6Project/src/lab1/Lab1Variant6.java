package lab1;

/**
 * Лабораторная работа №1, вариант 6.
 * Вычисление математической функции с проверкой невозможности вычисления.
 */
public class Lab1Variant6 {
    public static double calculate(double a, double b, double x) {
        if ((a == 0) || (a * a + b * b <= 1)) {
            throw new ArithmeticException(
                    "Вычисления невозможны: a = 0 или a^2 + b^2 <= 1");
        }

        return (a * Math.exp(b * x)) /
                (a * Math.sqrt(Math.log(a * a + b * b)));
    }

    public static void main(String[] args) {
        double a = 2;
        double b = 3;
        double x = 1;

        if ((a == 0) || (a * a + b * b <= 1)) {
            System.out.println("Вычисления невозможны.");
        } else {
            double y = calculate(a, b, x);
            System.out.println("y = " + y);
        }
    }
}
