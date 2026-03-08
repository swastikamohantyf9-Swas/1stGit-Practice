@echo off
REM ============================================================================
REM Orange HRM Playwright BDD Framework - Install Dependencies Script
REM ============================================================================

cls
echo.
echo [INFO] Installing Orange HRM Playwright BDD Framework Dependencies...
echo.

REM Set Java Home
set JAVA_HOME=C:\jdk-11.0.21+9
set PATH=%JAVA_HOME%\bin;C:\apache-maven-3.8.6\bin;%PATH%

REM Verify Java Installation
echo [INFO] Verifying Java Installation...
java -version 2>&1 | find "version" >nul
if %errorlevel% neq 0 (
    echo [ERROR] Java is not installed or JAVA_HOME is not set correctly!
    pause
    exit /b 1
)

REM Navigate to project directory
cd /d "%~dp0"

REM Install dependencies
echo.
echo [INFO] Downloading and installing Maven dependencies...
echo [INFO] This may take a few minutes on first run...
echo.

mvn dependency:resolve

REM Check result
if %errorlevel% equ 0 (
    echo.
    echo ✅ Dependencies installed successfully!
    echo.
    echo You can now run the tests using:
    echo   - run-tests.bat (Full test run)
    echo   - run-tests-quick.bat (Quick test run)
    echo.
) else (
    echo.
    echo ❌ Failed to install dependencies! Check internet connection.
    echo.
)

pause
