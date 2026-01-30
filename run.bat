@echo off
echo ============================================
echo    TP Flyweight - Script d'execution
echo ============================================
echo.

REM Changement vers le repertoire du projet
cd /d "%~dp0"

REM Verification de Java
java -version >nul 2>&1
if errorlevel 1 (
    echo ERREUR: Java n'est pas installe ou pas dans le PATH
    echo Veuillez installer Java JDK 11 ou superieur
    pause
    exit /b 1
)

echo [Etape 1/4] Generation des images...
echo.
cd src\main\java
javac ImageGenerator.java
if errorlevel 1 (
    echo ERREUR: Echec de la compilation de ImageGenerator
    cd ..\..\..
    pause
    exit /b 1
)

java ImageGenerator
if errorlevel 1 (
    echo ERREUR: Echec de la generation des images
    cd ..\..\..
    pause
    exit /b 1
)
cd ..\..\..

echo.
echo [Etape 2/4] Compilation du projet...
echo.

REM Creation du dossier bin s'il n'existe pas
if not exist "bin" mkdir bin

REM Compilation de tous les fichiers Java
javac -d bin -sourcepath src\main\java src\main\java\*.java
if errorlevel 1 (
    echo ERREUR: Echec de la compilation du projet
    pause
    exit /b 1
)

echo.
echo [Etape 3/4] Lancement de la version Flyweight...
echo.
cd bin
java -cp ".;..\src\main\resources" TD_FlyWeight
cd ..

echo.
echo ============================================
echo Voulez-vous aussi lancer la version naive?
echo (Version SANS Flyweight pour comparaison)
echo ============================================
echo.
set /p choice="Lancer la version naive? (O/N): "

if /i "%choice%"=="O" (
    echo.
    echo [Etape 4/4] Lancement de la version naive...
    echo.
    cd bin
    java -cp ".;..\src\main\resources" TD_Naive
    cd ..
) else (
    echo.
    echo Version naive ignoree.
)

echo.
echo ============================================
echo    Execution terminee!
echo ============================================
echo.
pause
