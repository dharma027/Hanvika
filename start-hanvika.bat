@echo off
setlocal
cd /d "%~dp0"

if exist "C:\Users\Dharma\AppData\Local\Programs\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe" (
  set "JAVA_HOME=C:\Users\Dharma\AppData\Local\Programs\Eclipse Adoptium\jdk-17.0.19.10-hotspot"
  set "JAVA=C:\Users\Dharma\AppData\Local\Programs\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\java.exe"
)

if not defined JAVA (
  if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" (
    "%JAVA_HOME%\bin\java.exe" -version 2>&1 | findstr /R /C:"version.*17" >nul
    if not errorlevel 1 set "JAVA=%JAVA_HOME%\bin\java.exe"
  )
)

if not defined JAVA for /d %%J in ("%LOCALAPPDATA%\Programs\Eclipse Adoptium\jdk-17*") do if exist "%%~fJ\bin\java.exe" set "JAVA=%%~fJ\bin\java.exe"
if not defined JAVA for /d %%J in ("C:\Program Files\Eclipse Adoptium\jdk-17*") do if exist "%%~fJ\bin\java.exe" set "JAVA=%%~fJ\bin\java.exe"
if not defined JAVA set "JAVA=java"

set "PATH=C:\Maven\apache-maven-3.9.16\bin;%JAVA_HOME%\bin;%PATH%"

if not exist "C:\logs" mkdir "C:\logs"
set "HANVIKA_LOG_FILE=C:\logs\hanvikaLog.log"

if not exist "appConfig.properties" copy /Y "appConfig.properties.example" "appConfig.properties" >nul
if not exist "target\HanvikaServerApplication.war" (
  echo Building application with Maven...
  call mvn clean package -DskipTests
  if errorlevel 1 (
    echo Maven build failed.
    pause
    exit /b 1
  )
)

echo ======================================================================
echo Starting Hanvika Server Application on port 8085 (Apache Tomcat 9)...
echo Java runtime: %JAVA%
echo Database: localhost:3307/synergycodegen (MySQL 8)
echo Login URL: http://localhost:8085/login
echo Log File: C:\logs\hanvika-console.log
echo ======================================================================

"%JAVA%" -jar "target\HanvikaServerApplication.war" --logging.file.name=
