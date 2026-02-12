# Alcance del Proyecto — BFF Portal Recargas

**Proyecto**: BFF Portal Recargas (Backend For Frontend)  
**Versión**: 1.0.0-POC  
**Fecha**: 2026-02-11  
**Estado**: ✅ POC Completado al 100%

---

## 1. Contexto del Proyecto

### Problema
El Portal de Recargas de Claro Perú opera sobre una arquitectura legacy basada en **IBM WebSphere Portal** con portlets **WEF (Web Experience Factory)**. Esta tecnología:
- Está en fin de vida (EOL)
- Dificulta el mantenimiento y evolución
- Limita la escalabilidad y rendimiento
- Tiene alto acoplamiento entre frontend y backend

### Solución
Migrar progresivamente las **26 operaciones** del portlet WEF a un microservicio **BFF (Backend For Frontend)** en **Spring Boot 3.2.2**, que actúa como capa intermedia entre el frontend moderno (Angular) y los backends legacy (OSB/SOAP).

### Arquitectura

```
┌──────────────┐    REST/JSON     ┌───────────────────────┐    REST/JSON    ┌─────────────────┐
│   Frontend   │ ───────────────▶ │  BFF Portal Recargas  │ ─────────────▶ │  Backend Legacy  │
│   Angular    │                  │  Spring Boot 3.2.2    │                │  OSB / SOAP      │
│              │ ◀─────────────── │  Java 21              │ ◀───────────── │                  │
└──────────────┘    JSON moderno  │  MapStruct + Jackson  │   JSON legacy  └─────────────────┘
                                  └───────────────────────┘
```

---

## 2. Alcance del POC (Ola 1) — ✅ COMPLETADO

### Operación Implementada: `obtenerTipoCliente`

| Aspecto | Detalle |
|---------|---------|
| **Endpoint** | `POST /api/v1/comprasy-pagos/obtener-tipo-cliente` |
| **Función** | Identifica si una línea móvil es PREPAGO o POSTPAGO |
| **Backend** | Consume servicio `IdentificarUsuario/v1` |
| **Request** | `{ "numLinea": "51987654321", "canal": "3" }` |
| **Response** | `{ messageResponse: { header: {...}, body: { responseObtenerTipoCliente: { tipoCliente, nombreTipoCliente, datosDeLinea } } } }` |

### Componentes Desarrollados

| Capa | Archivo | Descripción |
|------|---------|-------------|
| **Controller** | `ComprasyPagosController.java` | Endpoint REST con validación y Swagger |
| **Service** | `ComprasyPagosService.java` / `ComprasyPagosServiceImpl.java` | Lógica de negocio y orquestación |
| **Client** | `IdentificarUsuarioClient.java` | Cliente HTTP con RestClient, manejo de errores, deserialización manual |
| **Mapper** | `ComprasyPagosMapper.java` | MapStruct con @Mapping explícitos (backend ↔ frontend) |
| **DTOs** | `request/`, `response/`, `backend/` | Modelos de datos para cada capa |
| **Config** | `BackendConfig`, `JacksonConfig`, `RestClientConfig`, `SwaggerConfig`, `MdcFilter` | Configuración centralizada |
| **Exceptions** | `GlobalExceptionHandler`, `Backend4xxException`, `Backend5xxException`, `BackendTimeoutException` | Manejo global de errores |
| **Tests** | 4 archivos de test + 2 WireMock mappings | Unitarios e integración |

### Infraestructura Entregada

| Componente | Detalle |
|------------|---------|
| **Docker** | `Dockerfile` multi-stage + `docker-compose.yml` (BFF + WireMock) |
| **OpenAPI** | `openapi.yaml` (343 líneas, especificación completa) |
| **Swagger UI** | Documentación interactiva en `/swagger-ui.html` |
| **Postman** | Colección con 8 requests + entorno local |
| **Observabilidad** | Actuator + Prometheus + Micrometer + MDC logging |
| **21 endpoints backend** | Configurados en `application.yml` (solo 1 implementado) |

---

## 3. Status Actual

### ✅ Completado (POC)

- [x] Arquitectura BFF definida (Controller → Service → Client → Mapper)
- [x] Endpoint `obtenerTipoCliente` funcional (HTTP 200)
- [x] Integración con WireMock como mock de backend legacy
- [x] Manejo de errores (4xx, 5xx, timeout)
- [x] Validación de request (`@Valid`, Bean Validation)
- [x] Logging estructurado con trazabilidad (`X-Transaction-Id`, MDC)
- [x] Documentación OpenAPI/Swagger
- [x] Colección Postman lista
- [x] Docker Compose operativo
- [x] Issue HTTP 500 resuelto (MapStruct + ObjectMapper)
- [x] Documentación técnica completa (5 documentos)
- [x] Tests unitarios e integración escritos
- [x] Guía de pruebas funcionales (15 casos documentados)
- [x] Plan de integración con frontend (Feature Flags)

### 🔧 Stack Tecnológico

| Tecnología | Versión |
|------------|---------|
| Java | 21 (Eclipse Adoptium) |
| Spring Boot | 3.2.2 |
| Gradle | 8.5 |
| MapStruct | 1.5.5.Final |
| Lombok | (Spring Boot managed) |
| Jackson | (Spring Boot managed) |
| SpringDoc OpenAPI | 2.3.0 |
| Micrometer | (Spring Boot managed) |
| WireMock | 3.3.1 |
| Docker | Multi-stage build |

---

## 4. Actividades Pendientes

### Ola 2: Operaciones Críticas (P0) — ~3-4 semanas

Migrar las operaciones esenciales del flujo de compra/recarga:

| # | Operación | Endpoint Backend | Complejidad | Estado |
|---|-----------|------------------|-------------|--------|
| 1 | `obtenerCategoria` | `/services/Categorias/v1` | Media | ⬜ Pendiente |
| 2 | `obtenerOfertas` | `/services/Productos/v1` | Media | ⬜ Pendiente |
| 3 | `obtenerMetodosdePago` | `/services/MetodosPago/v1` | Media | ⬜ Pendiente |
| 4 | `pagarProductoCompra` | `/services/PagarCompra/v1` | Alta | ⬜ Pendiente |
| 5 | `registrarRecargaTC` | `/services/RegistrarRecargaTC/v1` | Alta | ⬜ Pendiente |
| 6 | `finalizarRecargaTC` | `/services/FinalizarRecargaTC/v1` | Alta | ⬜ Pendiente |

### Ola 3: Operaciones Secundarias (P1) — ~2-3 semanas

| # | Operación | Endpoint Backend | Complejidad | Estado |
|---|-----------|------------------|-------------|--------|
| 7 | `obtenerCaptcha` | N/A (Local Mock) | Baja | ⬜ Pendiente |
| 8 | `validarProductoCompra` | `/services/ValidarCompra/v1` | Media | ⬜ Pendiente |
| 9 | `enviarTokenxSMS` | `/services/EnviarToken/v1` | Media | ⬜ Pendiente |
| 10 | `validarTokenIngresado` | `/services/ValidarToken/v1` | Media | ⬜ Pendiente |
| 11 | `obtenerTipoClienteNoAutenticado` | `/services/IdentificarUsuario/v1` | Baja | ⬜ Pendiente |
| 12 | `obtenerCreditoSaldoProducto` | `/services/CreditoSaldo/v1` | Media | ⬜ Pendiente |

### Ola 4: Operaciones Terciarias (P2) — ~2 semanas

| # | Operación | Estado |
|---|-----------|--------|
| 13-26 | `enviarNotificaciones`, `validarRoaming`, `obtenerPaquetesSugeridos`, `confirmarAdelanto`, `mantenimientoFavoritos`, `validarDegradacion`, `obtenerSaldo`, etc. | ⬜ Pendiente |

### Integración y Despliegue

| # | Actividad | Prioridad | Estado |
|---|-----------|-----------|--------|
| 1 | Integrar BFF con frontend Angular (Feature Flags) | P0 | ⬜ Pendiente |
| 2 | Conectar con backend real (reemplazar WireMock) | P0 | ⬜ Pendiente |
| 3 | Ejecutar suite completa de 15 pruebas funcionales | P0 | ⬜ Pendiente |
| 4 | Deploy a ambiente DEV | P0 | ⬜ Pendiente |
| 5 | Deploy a ambiente QA + Testing QA | P1 | ⬜ Pendiente |
| 6 | Deploy a STAGING + UAT | P1 | ⬜ Pendiente |
| 7 | Deploy a Producción (canary) | P2 | ⬜ Pendiente |
| 8 | Configurar CI/CD pipeline | P1 | ⬜ Pendiente |
| 9 | Configurar monitoring (Grafana/Prometheus) | P1 | ⬜ Pendiente |
| 10 | Decommission portlet WEF legacy | P2 | ⬜ Pendiente |

---

## 5. Riesgos y Consideraciones

| Riesgo | Mitigación |
|--------|------------|
| Backend legacy con contratos SOAP no documentados | Analizar portlet WEF para descubrir contratos |
| Diferencias de formato entre frontend y backend | MapStruct con @Mapping explícito (patrón probado) |
| Timeouts del backend legacy | Circuit Breaker + configuración de timeouts |
| Rollback en producción | Feature Flags permiten desactivar BFF por operación |
| Credenciales y seguridad | Variables de entorno, nunca en código |

---

## 6. Métricas del POC

| Métrica | Valor |
|---------|-------|
| Archivos Java creados | 13 |
| Líneas de código (aprox.) | ~800 |
| Documentación (archivos) | 6 |
| Casos de prueba documentados | 15 |
| Tests unitarios/integración | 4 archivos |
| WireMock stubs | 2 |
| Endpoints configurados | 21 (1 implementado) |
| Tiempo POC → Producción estimado | 8-12 semanas |
