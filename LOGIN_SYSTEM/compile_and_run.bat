@echo off
echo ==== COMPILING LOGIN SYSTEM ====
javac -cp . model/*.java dao/*.java service/*.java main/*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Compilation successful!
echo.
echo ==== RUNNING APPLICATION ====
java -cp . main.LoginApp
pause