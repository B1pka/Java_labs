package project;

import lab1.Lab1Variant6;
import lab2.Lab2Variant6;
import lab3.Lab3Variant6;

/**
 * Общий запускной класс проекта по варианту 6.
 */
public class Main {
    public static void main(String[] args) {
        printHeader("Лабораторная работа №1");
        Lab1Variant6.main(new String[0]);

        printHeader("Лабораторная работа №2");
        Lab2Variant6.main(new String[0]);

        printHeader("Лабораторная работа №3");
        Lab3Variant6.main(new String[0]);
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(title);
        System.out.println("==================================================");
    }
}
