@echo off
rem Compiles src\ and test\ into out\ and runs all tests with the JUnit console launcher.
rem Arguments are passed to the test JVM, e.g. run-tests.bat -Dbridge=Real
rem When started by double-click, the window stays open until a key is pressed.
setlocal
pushd "%~dp0"

rem Double-click check: cmd was started just for this script (not an open console)
rem and the first non-cmd ancestor process is Explorer.
set "PAUSE_AT_END="
echo %cmdcmdline% | find /i "%~nx0" >nul || goto :detected
powershell -NoProfile -NonInteractive -Command "$p = Get-CimInstance Win32_Process -Filter ('ProcessId=' + $PID); do { $p = Get-CimInstance Win32_Process -Filter ('ProcessId=' + $p.ParentProcessId) } while ($p -and $p.Name -eq 'cmd.exe'); if ($p -and $p.Name -eq 'explorer.exe') { exit 0 } else { exit 1 }" >nul 2>&1
if not errorlevel 1 set "PAUSE_AT_END=1"
:detected

set "JAR=lib/junit-platform-console-standalone-1.14.5.jar"

if exist out rmdir /s /q out
mkdir out

rem write every source path quoted and with forward slashes, so spaces in the path are safe
setlocal EnableDelayedExpansion
(for /r src %%f in (*.java) do (set "p=%%f" & echo "!p:\=/!")
 for /r test %%f in (*.java) do (set "p=%%f" & echo "!p:\=/!")) > out\sources.txt
endlocal

javac -encoding UTF-8 --release 11 -d out -cp "%JAR%" @out/sources.txt
if errorlevel 1 (
  echo.
  echo Compilation failed.
  set "RC=1"
  goto :end
)

java %* -jar "%JAR%" execute --class-path out --scan-class-path --disable-ansi-colors
set "RC=%ERRORLEVEL%"

:end
popd
if defined PAUSE_AT_END pause
exit /b %RC%
