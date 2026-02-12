# BFF Portal Recargas - Guía Rápida

## 🚀 Inicio Rápido

### Requisitos Previos
- Docker Desktop (versión 20.10+)
- Postman (opcional, para testing)

### Levantar el Proyecto

```bash
cd d:\MIO\Workspace\workspace_front_back_portalrecargas\bff-portal-recargas

# Levantar servicios (BFF + WireMock)
docker-compose up -d --build

# Verificar estado
docker ps

# Ver logs
docker logs bff-portal-recargas --follow
```

### Endpoints Disponibles

| Endpoint | Método | URL | Descripción |
|----------|--------|-----|-------------|
| **Obtener Tipo Cliente** | POST | `http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente` | Identifica tipo de cliente (PREPAGO/POSTPAGO) |
| **Health Check** | GET | `http://localhost:8080/api/actuator/health` | Verifica estado del BFF |
| **Swagger UI** | GET | `http://localhost:8080/swagger-ui.html` | Documentación interactiva |
| **OpenAPI Spec** | GET | `http://localhost:8080/v3/api-docs` | Especificación OpenAPI JSON |
| **WireMock Admin** | GET | `http://localhost:8081/__admin/` | Admin de mocks |

### Ejemplo de Request

```bash
curl -X POST http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente \
  -H "Content-Type: application/json" \
  -H "X-Transaction-Id: $(uuidgen)" \
  -d '{
    "numLinea": "51987654321",
    "canal": "3"
  }'
```

---

## 📚 Documentación

### Documentos del Proyecto

| Documento | Ubicación | Descripción |
|-----------|-----------|-------------|
| **OpenAPI Spec** | [`src/main/resources/static/openapi.yaml`](file:///d:/MIO/Workspace/workspace_front_back_portalrecargas/bff-portal-recargas/src/main/resources/static/openapi.yaml) | Especificación completa de la API |
| **Colección Postman** | [`postman/BFF_Portal_Recargas.postman_collection.json`](file:///d:/MIO/Workspace/workspace_front_back_portalrecargas/bff-portal-recargas/postman/BFF_Portal_Recargas.postman_collection.json) | Colección con 8 requests de prueba |
| **Entorno Postman** | [`postman/BFF_Portal_Recargas_Local.postman_environment.json`](file:///d:/MIO/Workspace/workspace_front_back_portalrecargas/bff-portal-recargas/postman/BFF_Portal_Recargas_Local.postman_environment.json) | Variables de entorno para local |
| **Plan de Pruebas** | [`plan_pruebas_funcionales.md`](file:///C:/Users/HP/.gemini/antigravity/brain/f669ab50-784e-4285-9d02-0996ac70d842/plan_pruebas_funcionales.md) | 15 casos de prueba (funcionales, integrales, no funcionales) |
| **Estado del Proyecto** | [`estado_final.md`](file:///C:/Users/HP/.gemini/antigravity/brain/f669ab50-784e-4285-9d02-0996ac70d842/estado_final.md) | Resumen completo al 98% + issue conocido |
| **Task List** | [`task.md`](file:///C:/Users/HP/.gemini/antigravity/brain/f669ab50-784e-4285-9d02-0996ac70d842/task.md) | Lista de tareas con progreso |

### Arquitectura del Proyecto

```
bff-portal-recargas/
├── src/main/java/com/claro/portalrecargas/
│   ├── config/              # Configuraciones (Backend, RestClient, Jackson, Swagger)
│   ├── controller/          # Controllers REST
│   ├── service/             # Lógica de negocio
│   ├── client/              # Clientes HTTP para backends
│   ├── mapper/              # MapStruct mappers
│   ├── dto/                 # DTOs (request/response/backend)
│   └── exception/           # Excepciones custom y handler global
├── src/main/resources/
│   ├── application.yml      # Configuración base
│   ├── application-local.yml
│   └── static/
│       └── openapi.yaml     # Especificación OpenAPI
├── src/test/
│   ├── java/                # Tests unitarios e integración
│   └── resources/wiremock/
│       └── mappings/        # Mocks de WireMock
├── postman/                 # Colecciones y entornos Postman
├── Dockerfile               # Multi-stage build
└── docker-compose.yml       # BFF + WireMock
```

---

## 🧪 Testing con Postman

### 1. Importar Colección y Entorno

1. Abrir Postman
2. Importar `postman/BFF_Portal_Recargas.postman_collection.json`
3. Importar `postman/BFF_Portal_Recargas_Local.postman_environment.json`
4. Seleccionar entorno "BFF Portal Recargas - Local (Docker)"

### 2. Ejecutar Pruebas

**Carpeta "BFF - Compras y Pagos"**:
- `Obtener Tipo Cliente - Prepago`
- `Obtener Tipo Cliente - Postpago`
- `Obtener Tipo Cliente - Request Inválido`

**Carpeta "BFF - Health Check"**:
- `Health Check` (debe retornar HTTP 200)

**Carpeta "WireMock - Backend Mock"**:
- `Identificar Usuario Success` (prueba directa a WireMock)
- `WireMock - Admin - List Mappings`

---

## 🐛 Issues Conocidos

### ✅ Issue #1: Error de Parsing JSON (HTTP 500) — RESUELTO

**Estado**: ✅ Cerrado (2026-02-10)

**Causa raíz**: MapStruct no auto-mapea campos con nombres distintos (`responseIdentificarUsuario` → `responseObtenerTipoCliente`), resultando en `NullPointerException`.

**Fixes aplicados**:
1. `ComprasyPagosMapper.java` — `@Mapping` explícitos campo por campo
2. `ComprasyPagosServiceImpl.java` — Logging null-safe
3. `IdentificarUsuarioClient.java` — Deserialización manual con `ObjectMapper`

**Verificación**:
- ✅ Health check funciona (HTTP 200)
- ✅ Build Docker exitoso
- ✅ Contenedores corriendo
- ✅ Endpoint `obtenerTipoCliente` retorna HTTP 200 con datos correctos

---

## 📦 Swagger UI

Una vez levantado el proyecto, acceder a:

**URL**: `http://localhost:8080/swagger-ui.html`

Desde Swagger UI puedes:
- ✅ Ver documentación completa de endpoints
- ✅ Probar endpoints interactivamente
- ✅ Ver schemas de request/response
- ✅ Descargar OpenAPI spec

---

## 🛠️ Comandos Útiles

### Docker

```bash
# Levantar servicios
docker-compose up -d --build

# Ver logs en tiempo real
docker logs bff-portal-recargas --follow
docker logs wiremock-backend --follow

# Reiniciar servicio específico
docker-compose restart bff

# Detener todo
docker-compose down

# Limpiarlogs
docker-compose down -v
```

### Gradle (local, sin Docker)

```bash
# Compilar
./gradlew build

# Ejecutar tests
./gradlew test

# Ejecutar aplicación
./gradlew bootRun
```

---

## 📞 Soporte

Para más información, consultar:
- **Plan de Pruebas**: [`docs/plan_pruebas_funcionales.md`](file:///d:/MIO/Workspace/workspace_front_back_portalrecargas/bff-portal-recargas/docs/plan_pruebas_funcionales.md)
- **Walkthrough**: [`docs/walkthrough.md`](file:///d:/MIO/Workspace/workspace_front_back_portalrecargas/bff-portal-recargas/docs/walkthrough.md)
- **Integration Plan**: [`docs/integration_plan.md`](file:///d:/MIO/Workspace/workspace_front_back_portalrecargas/bff-portal-recargas/docs/integration_plan.md)
- **Índice Completo**: [`docs/README.md`](file:///d:/MIO/Workspace/workspace_front_back_portalrecargas/bff-portal-recargas/docs/README.md)

---

**Versión del Proyecto**: 1.0.0-POC  
**Última Actualización**: 2026-02-11  
**Progreso**: 100% ✅
