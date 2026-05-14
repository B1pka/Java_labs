@echo off
chcp 65001 > nul
if not exist build\classes mkdir build\classes
javac -encoding UTF-8 -d build\classes src\lab1\*.java src\lab2\*.java src\lab3\*.java src\project\*.java
java -cp build\classes project.Main
pause
