Общий проект по лабораторным работам №1-3, вариант 6.

Структура:
- src/lab1/Lab1Variant6.java — лабораторная работа №1;
- src/lab2/Plane.java, MilitaryPlane.java, Lab2Variant6.java — лабораторная работа №2;
- src/lab3/IntervalException.java, Lab3Variant6.java — лабораторная работа №3;
- src/project/Main.java — общий запуск всех лабораторных работ.

Запуск из командной строки:
1) Перейти в папку проекта.
2) Выполнить: ant run

Сборка JAR:
ant jar

Если Ant не установлен, можно выполнить:
javac -encoding UTF-8 -d build/classes src/lab1/*.java src/lab2/*.java src/lab3/*.java src/project/*.java
java -cp build/classes project.Main
