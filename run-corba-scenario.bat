@echo off
REM Run CORBA-only scenario

REM Set Java 8 (required for CORBA)
REM Modify this path to match your Java 8 installation
set JAVA_HOME=C:\Program Files\Java\jdk1.8.0_202
set PATH=%JAVA_HOME%\bin;%PATH%

echo ========================================
echo Scenario 1: CORBA Event Service (Java 8)
echo ========================================
echo.
echo This script will start:
echo 1. CORBA Supplier (in this window)
echo 2. CORBA Consumer (in a new window after 3 seconds)
echo.
echo Make sure the ORB Name Server is running!
echo Press any key to start...
pause > nul
echo.

echo Starting CORBA Supplier...
start "CORBA Consumer" cmd /c "timeout /t 3 /nobreak > nul && java Consumer -ORBInitialPort 1050 -ORBInitialHost localhost && pause"

java Supplier -ORBInitialPort 1050 -ORBInitialHost localhost
