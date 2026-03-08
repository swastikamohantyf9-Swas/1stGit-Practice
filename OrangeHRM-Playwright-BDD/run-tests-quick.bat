@echo off
REM ============================================================================
REM Orange HRM Playwright BDD Framework - Quick Test Execution Script
REM ============================================================================

cls
echo.
echo [INFO] Starting Quick Test Run (without clean)...
echo.

REM Set Java Home
set JAVA_HOME=C:\jdk-11.0.21+9
set PATH=%JAVA_HOME%\bin;C:\apache-maven-3.8.6\bin;%PATH%

REM Navigate to project directory
cd /d "%~dp0"

REM Run tests without clean
echo [INFO] Running tests...
mvn test

REM Check result
if %errorlevel% equ 0 (
    echo.
    echo ✅ Tests executed successfully!
    echo.
    echo Reports:
    echo   - Cucumber: target\cucumber-report.html
    echo   - Extent: reports\
) else (
    echo.
    echo ❌ Tests failed! Check the reports for details.
)

pause
