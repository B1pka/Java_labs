#!/bin/sh
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes src/lab1/*.java src/lab2/*.java src/lab3/*.java src/project/*.java
LC_ALL=C.UTF-8 java -cp build/classes project.Main
