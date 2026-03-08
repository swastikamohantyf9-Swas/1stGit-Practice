@echo off
REM ============================================================================
REM Orange HRM Playwright BDD Framework - View Reports Script
REM ============================================================================

cls
echo.
echo [INFO] Opening Test Reports...
echo.

cd /d "%~dp0"

REM Open Extent Report
for /f "tokens=*" %%f in ('dir "reports\*.html" /b /o:-d /s 2^>nul ^| findstr /r "ExtentReport"') do (
    echo [INFO] Opening Extent Report: %%f
    start "" "%cd%\reports\%%f"
    timeout /t 2 /nobreak
    goto :openedExtent
)

:openedExtent

REM Open Cucumber Report
if exist "target\cucumber-report.html" (
    echo [INFO] Opening Cucumber Report...
    start "" "%cd%\target\cucumber-report.html"
) else (
    echo [WARNING] Cucumber report not found!
)

echo.
echo [INFO] Reports opened in your default browser.
echo.
pause
