@echo off
REM Run RMI-only scenario

REM Set Java 8 for consistency (RMI works with newer versions too)
REM Modify this path to match your Java 8 installation
set JAVA_HOME=C:\Program Files\Java\jdk1.8.0_202
set PATH=%JAVA_HOME%\bin;%PATH%

echo ========================================
echo Scenario 2: RMI Event Service (Java 8)
echo ========================================
echo.
echo This script will start:
echo 1. RMI Supplier Server (in this window)
echo 2. RMI Consumer Client (in a new window after 3 seconds)
echo.
echo Press any key to start...
pause > nul
echo.

cd RMI

echo Starting RMI Supplier Server...
start "RMI Consumer" cmd /c "timeout /t 3 /nobreak > nul && java RMIConsumerClient && pause"

java RMISupplierServer

cd ..
pause
