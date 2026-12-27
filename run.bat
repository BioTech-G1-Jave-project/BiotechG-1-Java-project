@echo off
cd /d "%~dp0"
if not exist build mkdir build
javac -d build backend\*.java
if errorlevel 1 exit /b 1
java -cp build LabWeb 8080 data/lab-state.dat
