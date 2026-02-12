# Walkthrough Técnico - BFF Portal Recargas

## Estado: 100% Completado ✅

---

## 1. Resumen del Proyecto

Microservicio BFF (Backend For Frontend) en Spring Boot 3.2.2 que reemplaza el portlet WEF legacy del Portal de Recargas. Expone APIs REST para el frontend y traduce las peticiones al backend SOAP/REST existente.

## 2. Arquitectura

```
Frontend (React/Angular)
    ↓ REST/JSON
[BFF Portal Recargas] (Spring Boot 3.2.2)
    ├── Controller → Service → Client
    ├── MapStruct Mapper (DTO conversion)
    └── RestClient (HTTP)
    ↓ REST/JSON 
Backend Legacy (OSB/SOAP)
```

## 3. Endpoint Implementado

### POST `/api/v1/comprasy-pagos/obtener-tipo-cliente`

**Request:**
```json
{"numLinea": "51987654321", "canal": "3"}
```

**Response (HTTP 200):**
```json
{
  "messageResponse": {
    "header": {
      "headerResponse": {
        "consumer": { "country": "PE", "operation": "obtenerTipoCliente" },
        "status": { "code": "0", "message": "OK" }
      }
    },
    "body": {
      "responseObtenerTipoCliente": {
        "tipoCliente": "1",
        "nombreTipoCliente": "PREPAGO",
        "datosDeLinea": { "numLinea": "51987654321", "plan": "Claro Prepago 10" }
      }
    }
  }
}
```

## 4. Issue Resuelto: HTTP 500 → HTTP 200

### Causa Raíz
El mapper MapStruct copiaba `messageResponse` directamente del backend al frontend. Pero los DTOs tienen campos con nombres diferentes:

| Backend DTO | Frontend DTO |
|-------------|--------------|
| `responseIdentificarUsuario` | `responseObtenerTipoCliente` |

MapStruct no puede auto-mapear campos con nombres distintos, resultando en `null`, y el logging en el service lanzaba `NullPointerException`.

### Solución Aplicada

**1. `ComprasyPagosMapper.java`** — @Mapping explícitos:
```java
@Mapping(target = "messageResponse.body.responseObtenerTipoCliente.tipoCliente",
         source = "messageResponse.body.responseIdentificarUsuario.tipoCliente")
@Mapping(target = "messageResponse.body.responseObtenerTipoCliente.nombreTipoCliente",
         source = "messageResponse.body.responseIdentificarUsuario.nombreTipoCliente")
@Mapping(target = "messageResponse.body.responseObtenerTipoCliente.datosDeLinea",
         source = "messageResponse.body.responseIdentificarUsuario.datosDeLinea")
```

**2. `ComprasyPagosServiceImpl.java`** — Logging null-safe

**3. `IdentificarUsuarioClient.java`** — Deserialización manual con ObjectMapper

### Verificación
- ✅ `POST /obtener-tipo-cliente` → HTTP 200 con datos correctos
- ✅ Logs: "Tipo de cliente identificado: 1"
- ✅ WireMock respondiendo correctamente

## 5. Stack Tecnológico

| Componente | Versión |
|------------|---------|
| Java | 21 |
| Spring Boot | 3.2.2 |
| Gradle | 8.5 |
| MapStruct | 1.5.5 |
| Jackson | (Spring Boot managed) |
| Docker | Multi-stage build |
| WireMock | 3.3.1 |

## 6. Ejecución

```bash
# Levantar
docker-compose up -d --build

# Probar endpoint
curl -X POST http://localhost:8080/api/v1/comprasy-pagos/obtener-tipo-cliente \
  -H "Content-Type: application/json" \
  -d '{"numLinea":"51987654321","canal":"3"}'

# Swagger UI
http://localhost:8080/swagger-ui.html

# Ver logs
docker logs bff-portal-recargas --follow
```

---

**Última actualización**: 2026-02-10
