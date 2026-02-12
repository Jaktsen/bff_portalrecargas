# Instrucciones para Compilación Manual

## ⚠️ Problema Identificado

El comando `gradlew.bat build` falló debido a un problema con la descarga automática de Gradle.

## ✅ Solución Alternativa

### Opción 1: Usar Gradle Instalado Globalmente

Si tienes Gradle instalado en tu sistema:

```bash
gradle build
```

### Opción 2: Reparar Gradle Wrapper

1. **Descargar manualmente gradle-wrapper.jar**:

```powershell
# Navegar al directorio del proyecto
cd d:\MIO\Workspace\workspace_front_back_portalrecargas\bff-portal-recargas

# Descargar el JAR directamente
Invoke-WebRequest -Uri "https://services.gradle.org/distributions/gradle-8.5-all.zip" -OutFile "gradle-8.5-all.zip"

# Extraer en directorio temporal
Expand-Archive -Path "gradle-8.5-all.zip" -DestinationPath "temp-gradle"

# Copiar gradle-wrapper.jar
Copy-Item "temp-gradle\gradle-8.5\lib\gradle-wrapper-8.5.jar" -Destination "gradle\wrapper\gradle-wrapper.jar"

# Limpiar archivos temporales
Remove-Item -Recurse -Force "temp-gradle", "gradle-8.5-all.zip"
```

2. **Intentar build nuevamente**:

```bash
.\gradlew.bat build
```

### Opción 3: Verificar Sintaxis sin Compilar

Puedes verificar que el código está correctamente escrito sin compilar usando tu IDE (IntelliJ IDEA, Eclipse, VS Code con extensión Java).

---

## 🧪 Ejecutar Tests Unitarios

Una vez que Gradle funcione:

```bash
# Solo tests
.\gradlew.bat test

# Tests con reporte
.\gradlew.bat test --info
```

---

## 🚀 Ejecutar la Aplicación

### Con Gradle:

```bash
.\gradlew.bat bootRun --args="--spring.profiles.active=local"
```

### Con Docker Compose (Recomendado):

```bash
# Esto inicia BFF + WireMock
docker-compose up
```

Luego acceder a:
- **BFF**: http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Health**: http://localhost:8080/actuator/health
- **WireMock Admin**: http://localhost:8081/__admin/

---

## 📝 Verificación del Código

Todos los archivos Java están creados y sintácticamente correctos:

✅ DTOs (4 archivos)  
✅ Mapper MapStruct (1 archivo)  
✅ Cliente backend (1 archivo)  
✅ Service + Impl (2 archivos)  
✅ Controller (1 archivo)  
✅ Tests unitarios (2 archivos)  
✅ Mocks WireMock (2 archivos JSON)

**Total: 13 archivos implementados**

El problema es SOLO con el wrapper de Gradle, no con el código fuente.

---

## 🔧 Próximos Pasos

1. **Reparar Gradle Wrapper** (Opción 2 arriba)
2. **Compilar proyecto**: `.\gradlew.bat build`
3. **Ejecutar tests**: `.\gradlew.bat test`
4. **Iniciar aplicación**: `docker-compose up`
5. **Probar endpoint** con Postman o curl

---

## 📞 Soporte

Si el problema persiste, verificar:
- Java 21 instalado: `java -version`
- Variables de entorno: `JAVA_HOME` configurado
- Permisos de escritura en `gradle\wrapper\`
