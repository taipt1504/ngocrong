@echo off
rem Control Manager (Windows): nhap dup de chay. Heap: sua -Xmx neu chay nhieu slot (Cai dat - Heap va JVM).
cd /d "%~dp0"
where java >nul 2>nul
if errorlevel 1 (
  echo Khong tim thay Java. Cai Java 21 tro len ^(vi du Temurin: https://adoptium.net^) roi chay lai.
  pause
  exit /b 1
)
start "" javaw -Xmx2g -jar manager.jar game.jar
