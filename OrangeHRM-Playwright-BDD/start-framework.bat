@echo off
REM ============================================================================
REM Orange HRM Playwright BDD Framework - Main Menu
REM ============================================================================

:menu
cls
echo.
echo *******************************************************************************
echo *                                                                             *
echo *          ORANGE HRM PLAYWRIGHT BDD CUCUMBER FRAMEWORK v1.0                 *
echo *                                                                             *
echo *                           MAIN MENU                                        *
echo *                                                                             *
echo *******************************************************************************
echo.
echo Select an option:
echo.
echo    1. Install Dependencies
echo    2. Build Project (Compile)
echo    3. Run All Tests (Full Build ^& Test)
echo    4. Run Tests Quick (Without Clean)
echo    5. View Test Reports
echo    6. Clean Build Artifacts
echo    7. Exit
echo.
echo *******************************************************************************
echo.

setlocal enabledelayedexpansion

set /p choice="Enter your choice [1-7]: "

if "%choice%"=="1" goto install
if "%choice%"=="2" goto build
if "%choice%"=="3" goto runfull
if "%choice%"=="4" goto runquick
if "%choice%"=="5" goto viewreports
if "%choice%"=="6" goto clean
if "%choice%"=="7" exit /b 0

echo.
echo [ERROR] Invalid choice. Please try again.
echo.
pause
goto menu

REM Install Dependencies
:install
echo.
echo [INFO] Installing dependencies...
call install-dependencies.bat
goto menu

REM Build Project
:build
echo.
echo [INFO] Building project...
call build-project.bat
goto menu

REM Run Full Tests
:runfull
echo.
echo [INFO] Running full test suite...
call run-tests.bat
goto menu

REM Run Quick Tests
:runquick
echo.
echo [INFO] Running quick tests...
call run-tests-quick.bat
goto menu

REM View Reports
:viewreports
echo.
echo [INFO] Opening test reports...
call view-reports.bat
goto menu

REM Clean
:clean
cls
echo.
echo [INFO] Cleaning build artifacts...
set JAVA_HOME=C:\jdk-11.0.21+9
set PATH=%JAVA_HOME%\bin;C:\apache-maven-3.8.6\bin;%PATH%
cd /d "%~dp0"
mvn clean
if %errorlevel% equ 0 (
    echo.
    echo ✅ Cleaned successfully!
) else (
    echo.
    echo ❌ Clean failed!
)
echo.
pause
goto menu

endlocal
