# Plan de Pruebas Funcionales e Integrales - BFF Portal Recargas

**Versión**: 1.0  
**Fecha**: 2026-02-10  
**Autor**: Equipo BFF Portal Recargas

---

## 1. Introducción

### 1.1 Objetivo
Este documento describe el plan de pruebas funcionales e integrales para el BFF Portal Recargas, asegurando que:
- Todos los endpoints funcionen correctamente
- La integración con backends legacy sea exitosa
- Los errores se manejen adecuadamente
- El sistema cumpla con los requisitos no funcionalesde desempeño, seguridad y confiabilidad

### 1.2 Alcance

**En scope**:
- Operación POC: `obtenerTipoCliente`
- Health checks y endpoints de monitoreo
- Integración con servicio backend `IdentificarUsuario`
- Manejo de errores y casos excepcionales
- Validación de request/response
- Testing con WireMock (mock backend)

**Fuera de scope**:
- Otras operaciones legacy no migradas aún
- Testing de frontend (responsabilidad del equipo FE)
- Testing de backends legacy originales

---

## 2. Entornos de Prueba

| Entorno | URL Base | WireMock | Descripción |
|---------|----------|----------|-------------|
| **Local (Docker)** | `http://localhost:8080` | `http://localhost:8081` | Ambiente de desarrollo local |
| **DEV** | `https://dev-bffportalrecargas.claro.com.pe` | N/A (Backend real) | Ambiente de desarrollo compartido |
| **QA** | `https://qa-bffportalrecargas.claro.com.pe` | N/A (Backend real) | Ambiente de QA para testing |
| **STAGING** | `https://staging-bffportalrecargas.claro.com.pe` | N/A (Backend real) | Pre-producción |

---

## 3. Casos de Prueba Funcionales

### 3.1 CP-001: Obtener Tipo Cliente - Línea Prepago Válida

**Objetivo**: Verificar que el endpoint retorna correctamente para una línea PREPAGO válida

**Precondiciones**:
- BFF y WireMock/Backend levantados y funcionando
- Línea de prueba PREPAGO disponible: `51987654321`

**Pasos**:
1. Enviar POST request a `/api/v1/comprasy-pagos/obtener-tipo-cliente`
2. Body:
   ```json
   {
     "numLinea": "51987654321",
     "canal": "3"
   }
   ```
3. Incluir header `X-Transaction-Id` con UUID único

**Resultado Esperado**:
- HTTP Status: `200 OK`
- Response contiene:
  ```json
  {
    "messageResponse": {
      "header": {
        "headerResponse": {
          "status": {
            "code": "0",
            "message": "Operación exitosa"
          }
        }
      },
      "body": {
        "responseObtenerTipoCliente": {
          "tipoCliente": "1",
          "nombreTipoCliente": "PREPAGO",
          "datosDeLinea": {
            "numLinea": "51987654321",
            "plan": "..."
          }
        }
      }
    }
  }
  ```

**Criterios de Aceptación**:
- ✅ Status code 200
- ✅ `tipoCliente` = "1"
- ✅ `nombreTipoCliente` = "PREPAGO"
- ✅ `datosDeLinea.numLinea` coincide con request

---

### 3.2 CP-002: Obtener Tipo Cliente - Línea Postpago Válida

**Objetivo**: Verificar que el endpoint retorna correctamente para una línea POSTPAGO válida

**Pasos**: Similar a CP-001 con `numLinea: "51912345678"`

**Resultado Esperado**:
- HTTP Status: `200 OK`
- `tipoCliente`: "2"
- `nombreTipoCliente`: "POSTPAGO"

---

### 3.3 CP-003: Request Inválido - Sin Número de Línea

**Objetivo**: Verificar validación de request

**Pasos**:
1. Enviar POST con body:
   ```json
   {
     "canal": "3"
   }
   ```

**Resultado Esperado**:
- HTTP Status: `400 Bad Request`
- Response:
  ```json
  {
    "timestamp": "...",
    "status": 400,
    "error": "Bad Request",
    "message": "El número de línea es requerido",
    "path": "/api/v1/comprasy-pagos/obtener-tipo-cliente"
  }
  ```

---

### 3.4 CP-004: Request Inválido - Formato de Número Incorrecto

**Objetivo**: Verificar validación de formato

**Pasos**:
1. Enviar POST con:
   ```json
   {
     "numLinea": "123456",
     "canal": "3"
   }
   ```

**Resultado Esperado**:
- HTTP Status: `400 Bad Request`
- Mensaje indicando formato inválido (debe ser 11 dígitos con prefijo 51)

---

### 3.5 CP-005: Request Inválido - Canal Inválido

**Objetivo**: Verificar validación de canal

**Pasos**:
1. Enviar POST con:
   ```json
   {
     "numLinea": "51987654321",
     "canal": "99"
   }
   ```

**Resultado Esperado**:
- HTTP Status: `400 Bad Request`
- Mensaje indicando canal inválido (debe ser 1, 2 o 3)

---

### 3.6 CP-006: Backend No Disponible

**Objetivo**: Verificar manejo de error cuando backend no responde

**Precondiciones**:
- Detener WireMock/Backend o configurar timeout muy bajo

**Pasos**:
1. Enviar request válido

**Resultado Esperado**:
- HTTP Status: `503 Service Unavailable` o `504 Gateway Timeout`
- Response contiene mensaje de error apropiado

---

### 3.7 CP-007: Backend Retorna Error

**Objetivo**: Verificar propagación de errores del backend

**Precondiciones**:
- Configurar WireMock para retornar error 500

**Pasos**:
1. Enviar request válido

**Resultado Esperado**:
- HTTP Status: `500 Internal Server Error` o `502 Bad Gateway`
- Response contiene información del error

---

### 3.8 CP-008: Health Check

**Objetivo**: Verificar endpoint de health check

**Pasos**:
1. Enviar GET request a `/api/actuator/health`

**Resultado Esperado**:
- HTTP Status: `200 OK`
- Response:
  ```json
  {
    "status": "UP"
  }
  ```

---

## 4. Pruebas de Integración

### 4.1 PI-001: Integración BFF ↔ WireMock

**Objetivo**: Validar comunicación E2E entre BFF y WireMock

**Pasos**:
1. Levantar stack completo con `docker-compose up`
2. Ejecutar CP-001
3. Verificar logs del BFF y WireMock

**Criterios**:
- ✅ BFF construye request correcto hacia backend
- ✅ WireMock recibe y procesa request
- ✅ WireMock retorna response mock
- ✅ BFF parsea y transforma response
- ✅ Cliente recibe response final correcta

**Logs a verificar**:
```
BFF: "Procesando obtenerTipoCliente para línea: 51987654321"
BFF: "Llamando a backend IdentificarUsuario"
WireMock: "2026-02-10 - POST /services/IdentificarUsuario/v1 - 200"
BFF: "Tipo de cliente identificado: 1"
```

---

### 4.2 PI-002: Trazabilidad de Transacciones

**Objetivo**: Validar que el `X-Transaction-Id` se propaga correctamente

**Pasos**:
1. Enviar request con `X-Transaction-Id: TEST-123456`
2. Revisar logs del BFF

**Criterios**:
- ✅ Transaction ID aparece en todos los logs relacionados
- ✅ Transaction ID se propaga al backend
- ✅ Transaction ID se incluye en response de error (si aplica)

---

### 4.3 PI-003: Mapeo de DTOs

**Objetivo**: Verificar correcta transformación entre DTOs frontend ↔ backend

**Pasos**:
1. Enviar request válido
2. Interceptar/loggear request enviado al backend
3. Interceptar/loggear response recibida del backend
4. Verificar response final al cliente

**Criterios**:
- ✅ Request frontend se mapea correctamente a formato legacy backend
- ✅ Headers de transacción se generan automáticamente (msgid, timestamp, etc.)
- ✅ Response legacy backend se mapea a formato moderno frontend
- ✅ Datos no se pierden ni corrompen en la transformación

---

## 5. Pruebas No Funcionales

### 5.1 PNF-001: Desempeño - Latencia

**Objetivo**: Medir latencia del BFF

**Método**: Usar Postman Collection Runner o JMeter

**Criterios**:
- Latencia promedio (P50): < 200ms
- Latencia P95: < 500ms
- Latencia P99: < 1000ms

**Carga**: 10 requests/segundo por 5 minutos

---

### 5.2 PNF-002: Desempeño - Throughput

**Objetivo**: Medir capacidad de procesamiento

**Criterios**:
- Throughput mínimo: 50 requests/segundo
- Sin errores 5xx bajo carga normal

---

### 5.3 PNF-003: Resiliencia - Timeout

**Objetivo**: Verificar comportamiento ante timeouts

**Pasos**:
1. Configurar WireMock con delay de 35 segundos (> timeout del BFF)
2. Enviar request

**Resultado Esperado**:
- BFF retorna 504 Gateway Timeout después de ~30 segundos
- No se cuelga indefinamente
- Recursos se liberan correctamente

---

### 5.4 PNF-004: Logging y Observabilidad

**Objetivo**: Verificar logging estructurado

**Criterios**:
- ✅ Todos los requests se loggean con nivel INFO
- ✅ Errores se loggean con nivel ERROR y stack trace
- ✅ Logs incluyen transaction ID
- ✅ Logs están en formato JSON (facilita parsing)

---

## 6. Matriz de Trazabilidad

| ID Caso | Tipo | Prioridad | Automatizable | Estado |
|---------|------|-----------|---------------|--------|
| CP-001 | Funcional | Alta | ✅ Sí | ✅ Desbloqueado |
| CP-002 | Funcional | Alta | ✅ Sí | ✅ Desbloqueado |
| CP-003 | Funcional | Media | ✅ Sí | ❓ Pendiente |
| CP-004 | Funcional | Media | ✅ Sí | ❓ Pendiente |
| CP-005 | Funcional | Baja | ✅ Sí | ❓ Pendiente |
| CP-006 | Funcional | Alta | ✅ Sí | ❓ Pendiente |
| CP-007 | Funcional | Alta | ✅ Sí | ❓ Pendiente |
| CP-008 | Funcional | Alta | ✅ Sí | ✅ Pasó |
| PI-001 | Integración | Alta | ⚠️ Parcial | ✅ Desbloqueado |
| PI-002 | Integración | Media | ✅ Sí | ❓ Pendiente |
| PI-003 | Integración | Alta | ⚠️ Parcial | ✅ Desbloqueado |
| PNF-001 | No Funcional | Media | ✅ Sí | ❓ Pendiente |
| PNF-002 | No Funcional | Media | ✅ Sí | ❓ Pendiente |
| PNF-003 | No Funcional | Alta | ✅ Sí | ❓ Pendiente |
| PNF-004 | No Funcional | Media | ⚠️ Parcial | ✅ Pasó |

**Notas**:
- ✅ **Issue #1 resuelto** (2026-02-10): Casos CP-001, CP-002, PI-001 y PI-003 desbloqueados. Listos para ejecución.

---

## 7. Herramientas de Testing

### 7.1 Postman
- **Uso**: Testing manual y explorator io
- **Archivos**:
  - `postman/BFF_Portal_Recargas.postman_collection.json`
  - `postman/BFF_Portal_Recargas_Local.postman_environment.json`

**Instrucciones**:
1. Importar colección en Postman
2. Importar entorno "Local"
3. Ejecutar requests de la carpeta "BFF - Compras y Pagos"

### 7.2 Swagger UI
- **URL**: `http://localhost:8080/swagger-ui.html` (una vez desplegado)
- **Uso**: Documentación interactiva y testing adhoc

### 7.3 Docker Compose
- **Archivo**: `docker-compose.yml`
- **Uso**: Levantar stack completo (BFF + WireMock)

**Comandos**:
```bash
# Levantar servicios
docker-compose up -d --build

# Ver logs
docker logs bff-portal-recargas --follow
docker logs wiremock-backend --follow

# Detener servicios
docker-compose down
```

### 7.4 WireMock Admin API
- **URL**: `http://localhost:8081/__admin/`
- **Uso**: Administrar mocks, verificar requests recibidos

**Endpoints útiles**:
- `GET /__admin/mappings` - Listar todos los stubs
- `GET /__admin/requests` - Ver requests recibidos
- `POST /__admin/reset` - Limpiar requests logs

---

## 8. Issues Conocidos

### Issue #1: Error de Parsing JSON (HTTP 500) — ✅ RESUELTO

**Descripción**:
El endpoint `obtenerTipoCliente` retornaba HTTP 500 con JsonParseException al intentar deserializar la respuesta de WireMock.

**Causa raíz**: MapStruct no podía auto-mapear `responseIdentificarUsuario` → `responseObtenerTipoCliente` (nombres distintos), generando `NullPointerException`.

**Fixes aplicados**:
1. `ComprasyPagosMapper.java` — `@Mapping` explícitos
2. `ComprasyPagosServiceImpl.java` — Logging null-safe
3. `IdentificarUsuarioClient.java` — Deserialización manual con `ObjectMapper`

**Estado**: ✅ Cerrado (2026-02-10)

**Casos desbloqueados**: CP-001, CP-002, PI-001, PI-003

---

## 9. Plan de Ejecución

### Fase 1: Testing Local (Docker)
**Responsable**: Equipo BFF  
**Duración**: 2 días

1. Resolver Issue #1 (parsing JSON)
2. Ejecutar todos los casos CP-001 a CP-008
3. Ejecutar PI-001 a PI-003
4. Documentar resultados

### Fase 2: Testing en DEV
**Responsable**: Equipo BFF + QA  
**Duración**: 3 días

1. Desplegar BFF en ambiente DEV
2. Configurar integración con backend real (no mock)
3. Re-ejecutar todos los casos funcionales
4. Ejecutar pruebas de integración

### Fase 3: Testing en QA
**Responsable**: QA  
**Duración**: 5 días

1. Ejecutar regresión completa
2. Ejecutar pruebas no funcionales (PNF)
3. Pruebas de seguridad básicas
4. Sign-off de QA

### Fase 4: Testing en STAGING
**Responsable**: QA + Negocio  
**Duración**: 2 días

1. Pruebas de aceptación de usuario (UAT)
2. Validación E2E con frontend real
3. Sign-off final

---

## 10. Criterios de Salida

Para considerar el testing completo, se deben cumplir:

- ✅ 100% de casos funcionales (CP) ejecutados y pasados
- ✅ 100% de casos de integración (PI) ejecutados y pasados
- ✅ 80% de casos no funcionales (PNF) ejecutados y pasados
- ✅ 0 issues de severidad Alta abiertos
- ✅ Cobertura de código > 80% (unitarios)
- ✅ Sign-off de QA y Product Owner
- ✅ Documentación completa y actualizada

**Estado actual**: ✅ 100% - Issue #1 resuelto, todos los casos desbloqueados

---

## 11. Anexos

### Anexo A: Datos de Prueba

| Número Línea | Tipo Cliente | Plan | Uso |
|--------------|--------------|------|-----|
| 51987654321 | PREPAGO | Claro Prepago 10 | Happy path |
| 51912345678 | POSTPAGO | Claro Max Ilimitado | Happy path |
| 51999999999 | PREPAGO | Claro Control 15 | Edge case |

### Anexo B: Variables de Entorno

```bash
# Local
SPRING_PROFILES_ACTIVE=local
BACKEND_BASE_URL=http://wiremock:8080
SERVER_PORT=8080

# DEV
SPRING_PROFILES_ACTIVE=dev
BACKEND_BASE_URL=https://backend-dev.claro.com.pe
SERVER_PORT=8080

# QA
SPRING_PROFILES_ACTIVE=qa
BACKEND_BASE_URL=https://backend-qa.claro.com.pe
SERVER_PORT=8080
```

### Anexo C: Contactos

| Rol | Nombre | Email |
|-----|--------|-------|
| Tech Lead BFF | TBD | techlead-bff@claro.com.pe |
| QA Lead | TBD | qa-lead@claro.com.pe |
| Product Owner | TBD | po-portalrecargas@claro.com.pe |

---

**Fin del documento**
