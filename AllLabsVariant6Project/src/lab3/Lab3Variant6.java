package lab3;

import java.util.Arrays;
import java.util.Locale;

/**
 * Лабораторная работа №3, вариант 6.
 * Обработка стандартных и пользовательских исключений.
 */
public class Lab3Variant6 {
    public static double calculateFunction(double a, double b, double x) {
        double argument = a * a + b * b;

        if (a == 0 || argument <= 1) {
            throw new ArithmeticException(
                    "Вычисление невозможно: a = 0 или a^2 + b^2 <= 1");
        }

        return (a * Math.exp(b * x)) / (a * Math.sqrt(Math.log(argument)));
    }

    public static double[] processArray(double[] array, double min, double max)
            throws IntervalException {
        double sum = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] < min || array[i] > max) {
                throw new IntervalException(i, array[i], min, max);
            }
            sum += array[i];
        }

        double average = sum / array.length;
        return new double[] { sum, average };
    }

    public static double getArrayElement(double[] array, int index) {
        return array[index];
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double a = 2;
        double b = 3;
        double x = 1;

        System.out.println("1. Вычисление функции при a = 2, b = 3, x = 1");
        try {
            double y = calculateFunction(a, b, x);
            System.out.printf("y = %.15f%n", y);
        } catch (ArithmeticException e) {
            System.out.println("Перехвачено ArithmeticException: " + e.getMessage());
        }

        System.out.println();
        System.out.println("2. Проверка невозможности вычисления при a = 0");
        try {
            double y = calculateFunction(0, 3, 1);
            System.out.printf("y = %.15f%n", y);
        } catch (ArithmeticException e) {
            System.out.println("Перехвачено ArithmeticException: " + e.getMessage());
        }

        double[] correctArray = { 2.0, -1.5, 4.0, 0.5, 3.0 };
        double[] incorrectArray = { 2.0, -1.5, 25.0, 0.5, 3.0 };
        double min = -10;
        double max = 10;

        System.out.println();
        System.out.println("3. Обработка корректного массива");
        try {
            double[] result = processArray(correctArray, min, max);
            System.out.println("Массив: " + Arrays.toString(correctArray));
            System.out.printf("Сумма = %.1f%n", result[0]);
            System.out.printf("Среднее значение = %.1f%n", result[1]);
        } catch (IntervalException e) {
            System.out.println("Перехвачено пользовательское исключение: " + e.getMessage());
        }

        System.out.println();
        System.out.println("4. Проверка пользовательского исключения");
        try {
            double[] result = processArray(incorrectArray, min, max);
            System.out.println("Массив: " + Arrays.toString(incorrectArray));
            System.out.printf("Сумма = %.1f%n", result[0]);
            System.out.printf("Среднее значение = %.1f%n", result[1]);
        } catch (IntervalException e) {
            System.out.println("Перехвачено пользовательское исключение: " + e.getMessage());
        }

        System.out.println();
        System.out.println("5. Проверка ArrayIndexOutOfBoundsException");
        try {
            int index = 10;
            double element = getArrayElement(correctArray, index);
            System.out.println("Элемент с индексом " + index + " = " + element);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Перехвачено ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}
