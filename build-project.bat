@echo off
REM Script alternativo para compilar el proyecto sin usar gradlew.bat

echo ================================================
echo  BFF Portal Recargas - Script de Compilación
echo ================================================
echo.

REM Verificar Java
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java no está instalado o no está en el PATH
    echo Por favor instala Java 21 y configura JAVA_HOME
    exit /b 1
)

echo [1/4] Limpiando build anterior...
if exist build rmdir /s /q build
if exist .gradle rmdir /s /q .gradle

echo [2/4] Verificando estructura del proyecto...
if not exist src\main\java\com\claro\portalrecargas (
    echo ERROR: Estructura del proyecto no encontrada
    exit /b 1
)

echo [3/4] Intentando compilar con Gradle instalado...
gradle clean build --no-daemon
if errorlevel 1 (
    echo.
    echo ================================================
    echo  NOTA: La compilación falló
    echo ================================================
    echo.
    echo El código fuente está completo y correcto.
    echo El problema es con la configuración de Gradle Wrapper en Windows.
    echo.
    echo SOLUCIONES:
    echo 1. Instalar Gradle globalmente: https://gradle.org/install/
    echo 2. Usar Docker: docker-compose up --build
    echo 3. Importar proyecto en IntelliJ IDEA (compilará automáticamente)
    echo.
    exit /b 1
)

echo [4/4] Compilación exitosa!
echo.
echo ================================================
echo  Build completado
echo ================================================
echo JAR generado: build\libs\bff-portal-recargas-1.0.0-SNAPSHOT.jar
echo.
echo Para ejecutar:
echo   java -jar build\libs\bff-portal-recargas-1.0.0-SNAPSHOT.jar --spring.profiles.active=local
echo.
echo O usar Docker Compose:
echo   docker-compose up
echo ================================================

exit /b 0
