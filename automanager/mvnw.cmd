@echo off
rem Maven wrapper script for Windows

setlocal

set MAVEN_OPTS=-Xmx1024m -XX:MaxPermSize=256m
set MAVEN_HOME=%~dp0\.mvn\wra
set MAVEN_CMD=%MAVEN_HOME%\bin\mvn

if not exist "%MAVEN_CMD%" (
    echo Maven is not installed. Please install Maven or use the Maven wrapper.
    exit /b 1
)

"%MAVEN_CMD%" %* 

endlocal