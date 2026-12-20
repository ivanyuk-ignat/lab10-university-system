@echo off
chcp 65001 >nul
if not exist out mkdir out
javac -encoding UTF-8 -d out src\main\java\edu\vsu\uis\*.java
if errorlevel 1 exit /b %errorlevel%
if "%1"=="--demo" (
    java -Dfile.encoding=UTF-8 -cp out edu.vsu.uis.Main --demo
) else (
    java -Dfile.encoding=UTF-8 -cp out edu.vsu.uis.Main
)
