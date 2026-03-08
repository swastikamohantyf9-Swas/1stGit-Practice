@echo off
REM ============================================================================
REM Orange HRM Playwright BDD Framework - Build Script
REM ============================================================================

cls
echo.
echo [INFO] Building Orange HRM Playwright BDD Framework...
echo.

REM Set Java Home
set JAVA_HOME=C:\jdk-11.0.21+9
set PATH=%JAVA_HOME%\bin;C:\apache-maven-3.8.6\bin;%PATH%

REM Navigate to project directory
cd /d "%~dp0"

REM Clean and compile
echo [INFO] Cleaning and compiling project...
mvn clean compile test-compile

REM Check result
if %errorlevel% equ 0 (
    echo.
    echo ✅ Build completed successfully!
    echo.
    echo Project is ready for testing.
) else (
    echo.
    echo ❌ Build failed! Check the logs above for errors.
)

pause
