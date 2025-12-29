@echo off
REM Run RMI-CORBA Bridge scenario

REM Set Java 8 (required for CORBA)
REM Modify this path to match your Java 8 installation
set JAVA_HOME=C:\Program Files\Java\jdk1.8.0_202
set PATH=%JAVA_HOME%\bin;%PATH%

echo ========================================
echo Scenario 3: RMI-CORBA Bridge (Java 8)
echo ========================================
echo.
echo This scenario demonstrates RMI client communicating with CORBA server.
echo.
echo Required services (must be started first):
echo 1. ORB Name Server (start-nameserver.bat)
echo 2. CORBA Supplier (see below)
echo.
echo This script will start:
echo 1. CORBA Supplier (in a new window)
echo 2. RMI-CORBA Bridge (in a new window after 3 seconds)
echo 3. RMI Consumer Client (in a new window after 6 seconds)
echo.
echo Press any key to start...
pause > nul
echo.

echo Starting CORBA Supplier...
start "CORBA Supplier" cmd /c "java Supplier -ORBInitialPort 1050 -ORBInitialHost localhost"

echo Waiting 3 seconds for CORBA Supplier to initialize...
timeout /t 3 /nobreak > nul

echo Starting RMI-CORBA Bridge...
start "RMI-CORBA Bridge" cmd /c "cd Bridge && java -cp "".;.."" RMICorbaBridge -ORBInitialPort 1050 -ORBInitialHost localhost"

echo Waiting 3 seconds for Bridge to initialize...
timeout /t 3 /nobreak > nul

echo Starting RMI Consumer Client...
start "RMI Consumer" cmd /c "cd RMI && java RMIConsumerClient && pause"

echo.
echo ========================================
echo All services started!
echo ========================================
echo.
echo Watch the other windows for output.
echo Close this window to keep services running.
echo.
pause
