# How to Run Tests - Different Methods

## ✅ Quick Reference

### Method 1: Windows File Explorer (RECOMMENDED FOR MOST USERS)
Simply **double-click** any batch file:
- `start-framework.bat`
- `run-tests.bat`
- `run-tests-quick.bat`

**Pros**: 
- ✅ No command line needed
- ✅ Simplest method
- ✅ Works for everyone

**How**: 
1. Double-click `start-framework.bat`
2. Select your option
3. Done!

---

## Method 2: Command Prompt (CMD)

### Running from CMD:
```cmd
cd c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD
run-tests-quick.bat
```

OR just double-click the batch file in file explorer.

**Pros**:
- ✅ Simple syntax
- ✅ Native batch support
- ✅ No extra syntax needed

---

## Method 3: PowerShell (Fix for your current error)

### ❌ INCORRECT (Your current error):
```powershell
./run-tests-quick.bat
```
This doesn't work because PowerShell doesn't execute batch files directly this way.

### ✅ CORRECT Method 1 - Using cmd.exe:
```powershell
cmd /c run-tests-quick.bat
```

### ✅ CORRECT Method 2 - Call operator:
```powershell
& ".\run-tests-quick.bat"
```

### ✅ CORRECT Method 3 - Full path:
```powershell
& "C:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD\run-tests-quick.bat"
```

### ✅ CORRECT Method 4 - Invoke-Expression:
```powershell
Invoke-Expression ".\run-tests-quick.bat"
```

---

## 🎯 Complete Working Examples for PowerShell

### Example 1: Quick Test Run
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
cmd /c run-tests-quick.bat
```

### Example 2: Full Test Run
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
cmd /c run-tests.bat
```

### Example 3: Build Only
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
cmd /c build-project.bat
```

### Example 4: Interactive Menu
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
cmd /c start-framework.bat
```

---

## 📊 Comparison Table

| Method | Syntax | Complexity | Best For |
|--------|--------|-----------|----------|
| Double-click | N/A | Very Easy | Everyone |
| CMD | `run-tests.bat` | Easy | Command line users |
| PowerShell | `cmd /c run-tests.bat` | Medium | PowerShell users |
| File Explorer | Click | Very Easy | First-time users |

---

## 🔍 Why PowerShell Needs Special Syntax

PowerShell is more strict than CMD about execution policies and file formats. Batch files (`.bat`) are designed for CMD, so PowerShell requires:

1. **cmd /c** - Launches CMD and runs the command
2. **&** - Call operator (executes a string as a command)
3. **Full path** - Sometimes needed to find the file

The easiest for PowerShell is: `cmd /c filename.bat`

---

## 📝 PowerShell Profile Setup (Optional - Advanced)

To make it easier, add this to your PowerShell profile:

```powershell
# Add this to Profile
Set-Alias runtest "cmd /c run-tests.bat"
Set-Alias runtestquick "cmd /c run-tests-quick.bat"
```

Then you can just use:
```powershell
runtest
runtestquick
```

---

## ✅ Current Issue - FIXED!

The compilation error you saw has been fixed:
- ✅ Moved ExtentReportListener to test directory
- ✅ Updated testng.xml with correct class reference
- ✅ TestNG dependencies now available
- ✅ Build will succeed now

---

## 🚀 Run Tests Now

### Option A: Simple (Recommended)
```powershell
cmd /c run-tests-quick.bat
```

### Option B: Even Simpler
Double-click `start-framework.bat` in file explorer

### Option C: Full Run
```powershell
cmd /c run-tests.bat
```

---

## 🎓 Tips

| Situation | Command |
|-----------|---------|
| First time user | Double-click `start-framework.bat` |
| Quick test rerun | `cmd /c run-tests-quick.bat` |
| Full test + report | `cmd /c run-tests.bat` |
| View reports | Double-click `view-reports.bat` |
| Build verification | `cmd /c build-project.bat` |
| Install dependencies | `cmd /c install-dependencies.bat` |

---

## ❓ Still Having Issues?

### Issue: "File not found"
**Solution**: Make sure you're in the correct directory:
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
```

### Issue: "Access Denied"
**Solution**: Run PowerShell as Administrator

### Issue: "Command not recognized"
**Solution**: Use `cmd /c` prefix:
```powershell
cmd /c run-tests.bat
```

---

## 📞 Quick Reference Card

**To Run Tests in PowerShell:**
```powershell
cd "c:\Users\LENOVO\1stGit-Practice\OrangeHRM-Playwright-BDD"
cmd /c run-tests-quick.bat
```

**Reports will be generated in:**
- Extent Report: `reports/ExtentReport_*.html`
- Cucumber Report: `target/cucumber-report.html`

**That's it!** 🎉

---

## 🌟 Best Practices

1. **Use CMD** - Simplest for batch files
2. **Use File Explorer** - Most user-friendly (just double-click)
3. **Use PowerShell** - If you must, use `cmd /c` syntax
4. **Set Working Directory** - Always `cd` to project first
5. **Run as Admin** - If permission errors occur

---

**Master Tip**: Always remember: **`cmd /c batch-file.bat`** works in PowerShell! 

Just prepend `cmd /c` to any batch file command and it will work perfectly in PowerShell.

---

For more information, see:
- 📖 SETUP-COMPLETE.md
- 📖 BATCH-SCRIPTS-GUIDE.md
- 📖 README.md
