# Guía de Pruebas — BFF Portal Recargas

**Fecha**: 2026-02-11  
**Estado**: ✅ Proyecto desplegado y operativo

---

## 1. ¿Qué se ha desplegado?

| Componente | Imagen/Tecnología | Puerto | Estado |
|------------|-------------------|--------|--------|
| **BFF Portal Recargas** | Spring Boot 3.2.2 (Java 21) | `localhost:8080` | ✅ UP |
| **WireMock Backend** | wiremock/wiremock:3.3.1 | `localhost:8081` | ✅ UP |

### Endpoints Disponibles

| # | Endpoint | Método | URL | Descripción |
|---|----------|--------|-----|-------------|
| 1 | **Health Check** | GET | `http://localhost:8080/api/actuator/health` | Estado del BFF |
| 2 | **Obtener Tipo Cliente** | POST | `http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente` | Endpoint de negocio principal |
| 3 | **Swagger UI** | GET | `http://localhost:8080/swagger-ui.html` | Documentación interactiva |
| 4 | **OpenAPI Spec** | GET | `http://localhost:8080/api/api-docs` | Especificación JSON |
| 5 | **WireMock Admin** | GET | `http://localhost:8081/__admin/` | Administración de mocks |
| 6 | **WireMock Mappings** | GET | `http://localhost:8081/__admin/mappings` | Stubs configurados |

### Stubs de WireMock (2 configurados)

| Stub | Ruta | Response |
|------|------|----------|
| **Identificar Usuario - Success** | `POST /services/IdentificarUsuario/v1` | HTTP 200, cliente PREPAGO |
| **Identificar Usuario - Error** | `POST /services/IdentificarUsuario/v1` (condiciones de error) | HTTP 500 |

---

## 2. Flujo Funcional Cubierto

### Operación: `obtenerTipoCliente`

Este es el **primer endpoint migrado** (POC) del portlet WEF legacy. Cubre el flujo de **identificación de tipo de cliente** antes de realizar una recarga o compra.

```
┌─────────────┐     POST /obtener-tipo-cliente     ┌─────────────────────┐
│   Frontend   │ ──────────────────────────────────▶ │   BFF Spring Boot   │
│ (Angular)    │     { numLinea, canal }             │                     │
└─────────────┘                                     │  1. Valida request  │
       ▲                                            │  2. Mapea a formato │
       │                                            │     backend (legacy)│
       │         HTTP 200                           │  3. Llama backend   │
       │         { messageResponse: {               │  4. Deserializa     │
       │           tipoCliente: "1",                │  5. Mapea a formato │
       │           nombreTipoCliente: "PREPAGO",    │     frontend        │
       │           datosDeLinea: {...}               │                     │
       │         }}                                 └────────┬────────────┘
       │                                                     │
       └─────────────────────────────────────────────────────┘
                                                     │
                                            POST /services/
                                            IdentificarUsuario/v1
                                                     │
                                                     ▼
                                            ┌────────────────┐
                                            │   WireMock      │
                                            │   (Mock Backend)│
                                            └────────────────┘
```

### Capas involucradas

| Capa | Archivo | Responsabilidad |
|------|---------|-----------------|
| Controller | `ComprasyPagosController.java` | Recibe request, valida `@Valid`, retorna response |
| Service | `ComprasyPagosServiceImpl.java` | Orquesta: mapper → client → mapper |
| Mapper | `ComprasyPagosMapper.java` | Transforma DTOs: `ObtenerTipoCliente` ↔ `IdentificarUsuario` |
| Client | `IdentificarUsuarioClient.java` | Llama backend con `RestClient`, deserializa con `ObjectMapper` |
| Config | `BackendConfig.java` | URLs, credenciales, timeouts |

---

## 3. Orden de Pruebas

### Fase 1: Verificación de Infraestructura

Ejecutar estas pruebas **primero** para confirmar que el stack está levantado:

```powershell
# Prueba 1.1: Health Check del BFF
Invoke-RestMethod -Uri http://localhost:8080/api/actuator/health -Method Get
# Esperado: { "status": "UP" }

# Prueba 1.2: WireMock activo
Invoke-RestMethod -Uri http://localhost:8081/__admin/mappings -Method Get
# Esperado: JSON con 2 mappings
```

---

### Fase 2: Happy Path — Endpoint de Negocio

```powershell
# Prueba 2.1 (CP-001): Obtener Tipo Cliente - PREPAGO
$body = '{"numLinea":"51987654321","canal":"3"}'
$headers = @{
    "Content-Type" = "application/json"
    "X-Transaction-Id" = [guid]::NewGuid().ToString()
}
Invoke-RestMethod -Uri http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente `
    -Method Post -Body $body -Headers $headers | ConvertTo-Json -Depth 10

# Resultado esperado:
# - HTTP 200
# - tipoCliente: "1"
# - nombreTipoCliente: "PREPAGO"
# - datosDeLinea.numLinea: "51987654321"
# - datosDeLinea.plan: "Claro Prepago 10"
```

---

### Fase 3: Validación de Errores

```powershell
# Prueba 3.1 (CP-003): Sin número de línea → HTTP 400
$body = '{"canal":"3"}'
$headers = @{"Content-Type" = "application/json"}
try {
    Invoke-RestMethod -Uri http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente `
        -Method Post -Body $body -Headers $headers
} catch {
    $_.Exception.Response.StatusCode  # Esperado: 400 BadRequest
}

# Prueba 3.2 (CP-004): Número inválido → HTTP 400
$body = '{"numLinea":"123456","canal":"3"}'
$headers = @{"Content-Type" = "application/json"}
try {
    Invoke-RestMethod -Uri http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente `
        -Method Post -Body $body -Headers $headers
} catch {
    $_.Exception.Response.StatusCode  # Esperado: 400 BadRequest
}

# Prueba 3.3 (CP-005): Canal inválido → HTTP 400
$body = '{"numLinea":"51987654321","canal":"99"}'
$headers = @{"Content-Type" = "application/json"}
try {
    Invoke-RestMethod -Uri http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente `
        -Method Post -Body $body -Headers $headers
} catch {
    $_.Exception.Response.StatusCode  # Esperado: 400 BadRequest
}
```

---

### Fase 4: Swagger UI (Visual)

1. Abrir en navegador: **http://localhost:8080/swagger-ui.html**
2. Expandir endpoint `POST /v1/comprasy-pagos/obtener-tipo-cliente`
3. Click "Try it out"
4. Pegar request:
   ```json
   {"numLinea": "51987654321", "canal": "3"}
   ```
5. Click "Execute"
6. Verificar response HTTP 200

---

### Fase 5: Postman (Opcional)

1. Importar: `postman/BFF_Portal_Recargas.postman_collection.json`
2. Importar: `postman/BFF_Portal_Recargas_Local.postman_environment.json`
3. Seleccionar entorno "BFF Portal Recargas - Local (Docker)"
4. Ejecutar en este orden:
   - **BFF - Health Check** → HTTP 200
   - **Obtener Tipo Cliente - Prepago** → HTTP 200
   - **Obtener Tipo Cliente - Postpago** → HTTP 200 *(depende del mapping en WireMock)*
   - **Obtener Tipo Cliente - Request Inválido** → HTTP 400
   - **WireMock - Admin - List Mappings** → HTTP 200

---

### Fase 6: Verificar Logs

```powershell
# Ver logs del BFF
docker logs bff-portal-recargas --tail 30

# Buscar en logs estas líneas clave:
# - "POST /v1/comprasy-pagos/obtener-tipo-cliente"
# - "Procesando obtenerTipoCliente para línea: 51987654321"
# - "Llamando a backend: IdentificarUsuario"
# - "Respuesta exitosa de backend IdentificarUsuario"
# - "Tipo de cliente identificado: 1"

# Ver logs del WireMock
docker logs wiremock-backend --tail 20
```

---

## 4. Resumen de Casos de Prueba

| Orden | ID | Prueba | Request | Resultado Esperado |
|-------|-----|--------|---------|-------------------|
| 1 | CP-008 | Health Check | `GET /api/actuator/health` | `{"status":"UP"}` |
| 2 | CP-001 | Prepago válido | `POST` con `numLinea: 51987654321` | HTTP 200, PREPAGO |
| 3 | CP-002 | Postpago válido | `POST` con `numLinea: 51912345678` | HTTP 200, POSTPAGO |
| 4 | CP-003 | Sin numLinea | `POST` sin `numLinea` | HTTP 400 |
| 5 | CP-004 | Formato inválido | `POST` con `numLinea: 123456` | HTTP 400 |
| 6 | CP-005 | Canal inválido | `POST` con `canal: 99` | HTTP 400 |
| 7 | PI-001 | Integración E2E | `POST` completo | HTTP 200 + logs BFF + WireMock |
| 8 | PI-002 | Trazabilidad | `POST` con `X-Transaction-Id` | ID en logs |
| 9 | Swagger | UI visual | Navegador | Interfaz funcional |

---

## 5. Comandos Útiles

```powershell
# Levantar servicios
docker-compose up -d --build

# Detener servicios
docker-compose down

# Reiniciar solo BFF
docker-compose restart bff

# Ver logs en tiempo real
docker logs bff-portal-recargas --follow
docker logs wiremock-backend --follow
```
