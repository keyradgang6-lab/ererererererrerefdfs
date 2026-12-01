@if "%DEBUG%"=="" @echo off
@rem Gradle wrapper script (delegates to bundled Gradle distribution)

setlocal

set "GRADLE_HOME=%GRADLE_HOME%C:\gradle\8.10.2"
set "GRADLE_USER_HOME=%GRADLE_USER_HOME%%USERPROFILE%\.gradle"
set "GRADLE_HOME=%GRADLE_HOME%"
set "GRADLE_USER_HOME=%GRADLE_USER_HOME%"
set "PATH=%GRADLE_HOME%\bin;%PATH%"

if not exist "%GRADLE_HOME%\bin\gradle.bat" (
  echo ERROR: Gradle not found at %GRADLE_HOME%\bin\gradle.bat >&2
  echo Set GRADLE_HOME to your Gradle installation. >&2
  exit /b 1
)

call "%GRADLE_HOME%\bin\gradle.bat" %*
endlocal
