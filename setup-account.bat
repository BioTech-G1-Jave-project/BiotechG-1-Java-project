@echo off
cd /d "%~dp0"
if not exist build mkdir build
javac -d build backend\*.java
if errorlevel 1 goto end
java -cp build AccountSetup data/lab-state.dat
:end
pause
