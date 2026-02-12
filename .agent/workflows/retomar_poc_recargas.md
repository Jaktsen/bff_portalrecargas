---
description: Retomar contexto completo del POC BFF Portal Recargas
---

// turbo-all

## Pasos para retomar el proyecto

1. Verificar Java 21 instalado:
```bash
java -version
```

2. Compilar el proyecto:
```bash
cd d:\MIO\workpace_all\workspace_bff_portalcompras\bff_portalrecargas
.\gradlew.bat build
```

3. Ejecutar tests:
```bash
cd d:\MIO\workpace_all\workspace_bff_portalcompras\bff_portalrecargas
.\gradlew.bat test
```

4. Levantar con Docker Compose (requiere Docker Desktop):
```bash
cd d:\MIO\workpace_all\workspace_bff_portalcompras\bff_portalrecargas
docker-compose up -d --build
```

5. Verificar health check:
```bash
curl http://localhost:8080/api/actuator/health
```

6. Probar endpoint principal:
```bash
curl -X POST http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente -H "Content-Type: application/json" -d "{\"numLinea\":\"51987654321\",\"canal\":\"3\"}"
```

## Contexto del proyecto

- **Repo**: https://github.com/Jaktsen/bff_portalrecargas.git
- **Stack**: Spring Boot 3.2.2 + Java 21 + Gradle 8.5 + MapStruct + WireMock
- **Estado**: POC completado (1/26 operaciones). Siguiente: Ola 2 (`obtenerCategoria`)
- **Fuentes legacy**: `webapp-portalrecargas-portlet` en el workspace
## Cómo revertir la autonomía
Para desactivar la ejecución automática:
1. Elimina la línea `// turbo-all` al principio de este archivo.
2. Elimina el archivo `.agent/custom-rules.md`.

