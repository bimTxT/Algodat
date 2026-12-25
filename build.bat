@echo off
setlocal enabledelayedexpansion

echo ==============================================
echo   ALGODAT-LIB BUILD, PACKAGE, TEST ^& JAVADOC
echo ==============================================

if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" (
    set "JAVAC_CMD=%JAVA_HOME%\bin\javac.exe"
    set "JAVA_CMD=%JAVA_HOME%\bin\java.exe"
    set "JAR_CMD=%JAVA_HOME%\bin\jar.exe"
    set "JAVADOC_CMD=%JAVA_HOME%\bin\javadoc.exe"
) else (
    set "JAVAC_CMD=javac"
    set "JAVA_CMD=java"
    set "JAR_CMD=jar"
    set "JAVADOC_CMD=javadoc"
)

if not exist bin mkdir bin
if not exist dist mkdir dist
if not exist docs mkdir docs

echo.
echo [1/4] Compiling library sources to bin\ ...
"%JAVAC_CMD%" -d bin src\linkedlist\*.java src\stack\*.java src\queue\*.java src\sorting\*.java src\searching\*.java src\tree\*.java src\graph\*.java
if errorlevel 1 (
    echo [ERROR] Compilation failed!
    exit /b 1
)
echo [OK] Source compilation succeeded.

echo.
echo [2/4] Packaging dist\algodat-lib.jar ...
"%JAR_CMD%" cf dist\algodat-lib.jar -C bin .
if errorlevel 1 (
    echo [ERROR] JAR packaging failed!
    exit /b 1
)
echo [OK] Created dist\algodat-lib.jar.

echo.
echo [3/4] Compiling and running test\LibraryTestRunner.java against JAR ...
"%JAVAC_CMD%" -cp dist\algodat-lib.jar -d test test\LibraryTestRunner.java
if errorlevel 1 (
    echo [ERROR] Test compilation failed!
    exit /b 1
)
"%JAVA_CMD%" -cp "dist\algodat-lib.jar;test" LibraryTestRunner
if errorlevel 1 (
    echo [ERROR] Unit tests failed!
    exit /b 1
)
echo [OK] All unit tests passed using dist\algodat-lib.jar.

echo.
echo [4/4] Generating Javadoc to docs\javadoc ...
if exist docs\javadoc rmdir /s /q docs\javadoc
"%JAVADOC_CMD%" -d docs\javadoc -sourcepath src -subpackages linkedlist:stack:queue:sorting:searching:tree:graph
if errorlevel 1 (
    echo [ERROR] Javadoc generation failed!
    exit /b 1
)
echo [OK] Javadoc generated in docs\javadoc.

echo.
echo ==============================================
echo   BUILD COMPLETED SUCCESSFULLY!
echo ==============================================
exit /b 0
