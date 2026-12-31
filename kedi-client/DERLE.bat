@echo off
cd /d "%~dp0"
call gradlew.bat build
echo.
echo BUILD SUCCESSFUL yazdiysa mod burada: build\libs\kedi-client-1.0.0.jar
pause
