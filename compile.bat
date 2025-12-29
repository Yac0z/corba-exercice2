@echo off
REM Compilation script for Exercise 2 - Event Service

REM Set Java 8 (required for CORBA - idlj and orbd)
REM Modify this path to match your Java 8 installation
set JAVA_HOME=C:\Program Files\Java\jdk1.8.0_202
set PATH=%JAVA_HOME%\bin;%PATH%

echo ========================================
echo Exercise 2: Event Service
echo Using Java 8 for CORBA compatibility
echo ========================================
echo.

echo Checking Java version...
java -version
echo.

echo Step 1: Compiling IDL file...
idlj -fall CosEvents.idl
if errorlevel 1 (
    echo ERROR: IDL compilation failed!
    pause
    exit /b 1
)
echo IDL compiled successfully.
echo.

echo Step 2: Compiling CosEvents package...
javac CosEvents\*.java
if errorlevel 1 (
    echo ERROR: CosEvents package compilation failed!
    pause
    exit /b 1
)
echo CosEvents package compiled successfully.
echo.

echo Step 3: Compiling utility classes...
javac Synchronized_String.java Orb_Run.java
if errorlevel 1 (
    echo ERROR: Utility classes compilation failed!
    pause
    exit /b 1
)
echo Utility classes compiled successfully.
echo.

echo Step 4: Compiling CORBA implementation...
javac PullSupplierImpl.java PullConsumerImpl.java
if errorlevel 1 (
    echo ERROR: CORBA implementation compilation failed!
    pause
    exit /b 1
)
echo CORBA implementation compiled successfully.
echo.

echo Step 5: Compiling CORBA Supplier and Consumer...
javac Supplier.java Consumer.java
if errorlevel 1 (
    echo ERROR: Supplier/Consumer compilation failed!
    pause
    exit /b 1
)
echo Supplier and Consumer compiled successfully.
echo.

echo Step 6: Compiling RMI interfaces...
cd RMI
javac RMIPullSupplier.java RMIPullConsumer.java
if errorlevel 1 (
    echo ERROR: RMI interfaces compilation failed!
    cd ..
    pause
    exit /b 1
)
echo RMI interfaces compiled successfully.
echo.

echo Step 7: Compiling RMI implementation...
javac RMIPullSupplierImpl.java RMISupplierServer.java RMIConsumerClient.java
if errorlevel 1 (
    echo ERROR: RMI implementation compilation failed!
    cd ..
    pause
    exit /b 1
)
echo RMI implementation compiled successfully.
cd ..
echo.

echo Step 8: Compiling RMI-CORBA Bridge...
cd Bridge
javac -cp ".;..;..\RMI" RMICorbaBridge.java
if errorlevel 1 (
    echo ERROR: Bridge compilation failed!
    cd ..
    pause
    exit /b 1
)
echo Bridge compiled successfully.
cd ..
echo.

echo ========================================
echo Compilation completed successfully!
echo ========================================
echo.
echo Test scenarios:
echo.
echo 1. CORBA only:
echo    - Start: orbd -ORBInitialPort 1050 -ORBInitialHost localhost
echo    - Start: java Supplier -ORBInitialPort 1050 -ORBInitialHost localhost
echo    - Run: java Consumer -ORBInitialPort 1050 -ORBInitialHost localhost
echo.
echo 2. RMI only:
echo    - Start: cd RMI
echo    - Start: java RMISupplierServer
echo    - Run: java RMIConsumerClient
echo.
echo 3. RMI-CORBA Bridge:
echo    - Start: orbd -ORBInitialPort 1050 -ORBInitialHost localhost
echo    - Start: java Supplier -ORBInitialPort 1050 -ORBInitialHost localhost
echo    - Start: cd Bridge
echo    - Start: java -cp ".;.." RMICorbaBridge -ORBInitialPort 1050 -ORBInitialHost localhost
echo    - Run: cd ..\RMI
echo    - Run: java RMIConsumerClient
echo.
pause
