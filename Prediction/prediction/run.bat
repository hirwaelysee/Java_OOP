@echo off
rem Compiles all packages into the "out" folder and starts the RRA Tax Management System
cd /d "%~dp0"

javac -d out src\rw\rra\model\*.java src\rw\rra\exception\*.java src\rw\rra\service\*.java src\rw\rra\main\*.java
if errorlevel 1 (
    echo.
    echo Compilation failed. Fix the errors above and try again.
    pause
    exit /b 1
)

java -cp out rw.rra.main.Main
