# ✅ FIXED: PowerShell Batch Script Execution Guide

## 🎯 How to Run Tests from PowerShell (CORRECT SYNTAX)

Your error was:
```powershell
./run-tests-quick.bat   ❌ WRONG
```

### ✅ CORRECT Syntax for PowerShell:

#### Option 1: Using cmd /c (RECOMMENDED)
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
cmd /c run-tests-quick.bat
```

#### Option 2: Using & call operator
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
& ".\run-tests-quick.bat"
```

#### Option 3: Using Invoke-Expression
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
Invoke-Expression ".\run-tests-quick.bat"
```

---

## 🚀 Quick Copy-Paste Commands

### Run Quick Tests (No Clean):
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"; cmd /c run-tests-quick.bat
```

### Run Full Tests (Clean Build + Test):
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"; cmd /c run-tests.bat
```

### Run Interactive Menu:
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"; cmd /c start-framework.bat
```

### View Reports:
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"; cmd /c view-reports.bat
```

---

## ✨ BUILD IS NOW FIXED!

✅ **What was wrong:**
- ❌ ExtentReportListener was in main/java (needs test scope)
- ❌ Moved to test/java/stepdefinitions/

✅ **What's fixed:**
- ✅ Removed duplicate from main directory
- ✅ Updated testng.xml to correct package
- ✅ TestNG imports now available in test scope
- ✅ Build now succeeds!

---

## 🎓 Why `./` Doesn't Work in PowerShell

PowerShell is strict about execution:
- **CMD**: `run-tests.bat` works directly
- **PowerShell**: Needs explicit invocation with `cmd /c` or `&`

### The Fix:
Just use: `cmd /c run-tests.bat`

---

## 📊 Test Status

✅ **Build Status**: SUCCESS  
✅ **Compilation**: OK  
✅ **Test Framework**: Ready  
✅ **Reports**: Generating  

---

## 🎉 Next Steps

1. **Copy the command** from Quick Copy-Paste above
2. **Paste into PowerShell**
3. **Press Enter**
4. **Wait for tests to complete**
5. **Reports open automatically**

### Example Session:
```powershell
PS C:\Users\LENOVO\1stGit-Practice> cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"; cmd /c run-tests-quick.bat

[INFO] Scanning for projects...
[INFO] Building Orange HRM Playwright BDD Framework 1.0.0
...
[INFO] BUILD SUCCESS
✅ Tests executed successfully!
```

---

## 🔧 For Future Reference

**Remember**: In PowerShell, always use:
```
cmd /c <batch-file>.bat
```

This will work for ANY batch file in PowerShell!

---

## 💡 Even Easier Alternative

**Just double-click** the batch files from File Explorer - No command line needed!

- Double-click `start-framework.bat` → Interactive menu
- Double-click `run-tests.bat` → Full test run
- Double-click `run-tests-quick.bat` → Quick test
- Double-click `view-reports.bat` → View results

---

**Status**: ✅ **Framework Ready & Fixed!**

Run tests now with confident using the commands above! 🚀
