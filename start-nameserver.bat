@echo off
REM Start ORB Name Server for Exercise 2

REM Set Java 8 (required for CORBA - orbd)
REM Modify this path to match your Java 8 installation
set JAVA_HOME=C:\Program Files\Java\jdk1.8.0_202
set PATH=%JAVA_HOME%\bin;%PATH%

echo ========================================
echo Starting ORB Name Server (Java 8)
echo ========================================
echo.
echo Port: 1050
echo Host: localhost
echo.
echo Keep this window open while running the services.
echo Press Ctrl+C to stop the Name Server.
echo.

orbd -ORBInitialPort 1050 -ORBInitialHost localhost
