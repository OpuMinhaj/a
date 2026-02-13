@echo off
REM Compile Java files for Yo project
setlocal enabledelayedexpansion

set srcDir=WEB-INF\src
set outDir=WEB-INF\classes
set libDir=WEB-INF\lib

REM Create output directory if it doesn't exist
if not exist "%outDir%" (
    mkdir "%outDir%"
)

REM Build classpath
set classpath=%libDir%\jakarta.servlet.jsp.jstl-3.0.1.jar;%libDir%\jakarta.servlet.jsp.jstl-api-3.0.0.jar;%libDir%\ojdbc7.jar

REM Compile all Java files
echo Compiling Java files from %srcDir%...
javac -cp "%classpath%" -d "%outDir%" "%srcDir%\*.java"

if %ERRORLEVEL% == 0 (
    echo Compilation successful! Classes are in %outDir%
) else (
    echo Compilation failed with error code %ERRORLEVEL%
    exit /b %ERRORLEVEL%
)

endlocal
pause
