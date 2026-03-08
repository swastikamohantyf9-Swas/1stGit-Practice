@echo off
REM ============================================================================
REM Orange HRM Playwright BDD Framework - Test Execution Script
REM ============================================================================

cls
echo.
echo *******************************************************************************
echo *                                                                             *
echo *          ORANGE HRM PLAYWRIGHT BDD CUCUMBER FRAMEWORK v1.0                 *
echo *                                                                             *
echo *******************************************************************************
echo.

REM Set Java Home
set JAVA_HOME=C:\jdk-11.0.21+9
set PATH=%JAVA_HOME%\bin;C:\apache-maven-3.8.6\bin;%PATH%

REM Verify Java Installation
echo [INFO] Verifying Java Installation...
java -version
if %errorlevel% neq 0 (
    echo [ERROR] Java is not installed or JAVA_HOME is not set correctly!
    pause
    exit /b 1
)

REM Verify Maven Installation
echo.
echo [INFO] Verifying Maven Installation...
mvn --version
if %errorlevel% neq 0 (
    echo [ERROR] Maven is not installed!
    pause
    exit /b 1
)

REM Navigate to project directory
cd /d "%~dp0"

REM Clean previous test results
echo.
echo [INFO] Cleaning previous build artifacts...
mvn clean

REM Install dependencies and run tests
echo.
echo [INFO] Installing dependencies and running tests...
mvn test

REM Check if tests passed
if %errorlevel% equ 0 (
    echo.
    echo *******************************************************************************
    echo *                                                                             *
    echo *               ✅ ALL TESTS EXECUTED SUCCESSFULLY!                          *
    echo *                                                                             *
    echo *******************************************************************************
    echo.
    echo [SUCCESS] Test execution completed!
    echo.
    echo Reports Generated:
    echo   - Cucumber Report: %cd%\target\cucumber-report.html
    echo   - Extent Report: %cd%\reports\
    echo.
    
    REM Open Extent Report in default browser (optional)
    echo [INFO] Opening Extent Report in browser...
    setlocal enabledelayedexpansion
    for /f "tokens=*" %%A in ('dir "%cd%\reports\*.html" /b /o:-d /s 2^>nul ^| findstr /r "^" ^| head -n 1') do (
        start "" "%cd%\reports\%%A"
    )
    
    REM Alternative method to open latest report
    for /f "tokens=*" %%f in ('dir "%cd%\reports\*.html" /b /o:-d /s 2^>nul') do (
        echo [INFO] Opening report: %%f
        start "" "%cd%\reports\%%f"
        goto :openedReport
    )
    
    :openedReport
    echo.
    echo [INFO] Framework execution completed! Press any key to exit...
    pause
) else (
    echo.
    echo *******************************************************************************
    echo *                                                                             *
    echo *                  ❌ TEST EXECUTION FAILED!                                 *
    echo *                                                                             *
    echo *******************************************************************************
    echo.
    echo [ERROR] Some tests failed. Check the reports for details.
    echo.
    echo Reports:
    echo   - Cucumber Report: %cd%\target\cucumber-report.html
    echo   - Extent Report: %cd%\reports\
    echo.
    echo [INFO] Press any key to exit...
    pause
    exit /b 1
)

endlocal
