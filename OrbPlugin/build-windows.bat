@echo off
echo =====================================
echo    OrbPlugin Windows Build Script
echo =====================================
echo.

REM Check if Maven path is set
if "%MAVEN_HOME%"=="" (
    echo Maven path not found. Please enter the full path to your Maven folder.
    echo Example: C:\Program Files\apache-maven-3.9.12
    echo.
    set /p MAVEN_HOME="Enter Maven path: "
)

REM Verify Maven exists
if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo.
    echo ERROR: Maven not found at %MAVEN_HOME%
    echo Please check the path and try again.
    pause
    exit /b 1
)

echo Maven found at: %MAVEN_HOME%
echo.
echo Building plugin...
echo.

REM Run Maven build
"%MAVEN_HOME%\bin\mvn.cmd" clean package

if %ERRORLEVEL% EQU 0 (
    echo.
    echo =====================================
    echo Build Successful!
    echo =====================================
    echo.
    echo Your plugin JAR is located at:
    echo   target\OrbPlugin-1.0.jar
    echo.
    echo To install:
    echo   1. Copy target\OrbPlugin-1.0.jar to your server's plugins folder
    echo   2. Restart your Minecraft server
    echo.
) else (
    echo.
    echo =====================================
    echo Build Failed!
    echo =====================================
    echo Check the errors above for details.
    echo.
)

pause
