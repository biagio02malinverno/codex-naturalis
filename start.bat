@echo off
rem Doppio click = demo (server + 2 client). Da terminale: start.bat [demo|server|gui|cli|build] [ip-server]
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0start.ps1" %*
if errorlevel 1 pause
