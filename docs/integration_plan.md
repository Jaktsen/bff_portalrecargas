# Plan de Integración Frontend - BFF Portal Recargas

**Fase**: 4 - Integración Frontend y Verificación  
**Fecha**: 2026-02-10

---

## 🎯 Objetivo

Integrar el BFF Spring Boot con el frontend Angular existente, permitiendo una **migración incremental** de operaciones desde el portlet WEF legacy al nuevo BFF, sin afectar la experiencia del usuario.

---

## 📊 Contexto Actual

### Frontend Angular
- **Tecnología**: Angular (versión a confirmar)
- **URL base actual**: Apunta al portlet WEF en WebSphere
- **Patrón de request**: `requestJson` con estructura `MessageRequest`
- **Endpoint example**: `/webapp-portalrecargas/urlComprasyPAgos`

### Backend Legacy (WEF)
- **Servidor**: IBM WebSphere Portal
- **Portlet**: `webapp-portalrecargas-portlet`
- **Operaciones**: 26 operaciones identificadas (ver [matriz de trazabilidad](file:///C:/Users/HP/.gemini/antigravity/brain/377d2929-500f-4820-b846-56d2661d3a5e/traceability_table.md))

### BFF (Nuevo)
- **Tecnología**: Spring Boot 3.2.2
- **Base URL**: `/api/v1/comprasy-pagos`
- **Operación implementada**: `obtenerTipoCliente` ✅
- **Operaciones restantes**: 25

---

## 🔀 Estrategias de Integración

Analizamos dos estrategias principales:

### **Opción 1: Feature Flags (Recomendada)** ⭐

**Descripción**: El frontend decide dinámicamente si llama al BFF o al legacy basándose en flags de configuración.

**Ventajas**:
- ✅ Control granular por operación
- ✅ Rollback inmediato si hay problemas
- ✅ Testing A/B en producción
- ✅ No requiere infraestructura adicional
- ✅ Migración operación por operación

**Desventajas**:
- ❌ Requiere cambios en código frontend
- ❌ Lógica condicional en la aplicación

**Implementación**:

```typescript
// src/app/config/feature-flags.ts
export const FEATURE_FLAGS = {
  useBffObtenerTipoCliente: true,   // ✅ Migrada
  useBffObtenerCategorias: false,   // ❌ Pendiente
  useBffObtenerOfertas: false,      // ❌ Pendiente
  // ... resto de operaciones
};

// src/app/services/comprasy-pagos.service.ts
import { FEATURE_FLAGS } from '../config/feature-flags';

export class ComprasyPagosService {
  
  obtenerTipoCliente(request: ObtenerTipoClienteRequest): Observable<ObtenerTipoClienteResponse> {
    const endpoint = FEATURE_FLAGS.useBffObtenerTipoCliente
      ? '/api/v1/comprasy-pagos/obtener-tipo-cliente'  // BFF
      : '/webapp-portalrecargas/urlComprasyPAgos';     // Legacy
    
    return this.http.post<ObtenerTipoClienteResponse>(endpoint, request);
  }
}
```

**Configuración por entorno**:

```typescript
// src/environments/environment.prod.ts
export const environment = {
  production: true,
  featureFlags: {
    useBffObtenerTipoCliente: true,
    // Habilitar gradualmente en producción
  }
};

// src/environments/environment.dev.ts
export const environment = {
  production: false,
  featureFlags: {
    useBffObtenerTipoCliente: true,
    useBffObtenerCategorias: true,  // Pruebas en dev
    // Todas las flags habilitadas para testing
  }
};
```

---

### **Opción 2: Proxy Reverso (Nginx)**

**Descripción**: Nginx intercepta requests y rutea al BFF o legacy según reglas de URL.

**Ventajas**:
- ✅ No requiere cambios en frontend
- ✅ Centraliza lógica de ruteo
- ✅ Fácil rollback cambiando configuración nginx

**Desventajas**:
- ❌ Requiere infraestructura adicional
- ❌ Menos granularidad (por URL, no por operación)
- ❌ Debugging más complejo

**Implementación**:

```nginx
# /etc/nginx/conf.d/portal-recargas.conf

upstream legacy_backend {
    server websphere.claro.internal:9080;
}

upstream bff_backend {
    server bff-service:8080;
}

server {
    listen 80;
    server_name portal.claro.pe;

    # Operaciones migradas al BFF
    location ~ ^/api/v1/comprasy-pagos/(obtener-tipo-cliente) {
        proxy_pass http://bff_backend;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Transaction-Id $request_id;
    }

    # Operaciones legacy (todo lo demás)
    location /webapp-portalrecargas/ {
        proxy_pass http://legacy_backend;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }

    # Health checks
    location /health {
        access_log off;
        return 200 "OK";
    }
}
```

**Migración incremental**:

```nginx
# Fase 1: Solo obtenerTipoCliente
location ~ ^/api/v1/comprasy-pagos/(obtener-tipo-cliente)$ {
    proxy_pass http://bff_backend;
}

# Fase 2: Agregar más operaciones
location ~ ^/api/v1/comprasy-pagos/(obtener-tipo-cliente|obtener-categorias|obtener-ofertas)$ {
    proxy_pass http://bff_backend;
}

# Fase N: Todas las operaciones migradas
location /api/v1/comprasy-pagos/ {
    proxy_pass http://bff_backend;
}
```

---

## ✅ Estrategia Recomendada: **Feature Flags**

**Razones**:
1. **Control granular**: Podemos migrar operación por operación
2. **Rollback rápido**: Cambiar un flag en `environment.ts` y redesplegar frontend
3. **Testing flexible**: Diferentes flags en dev/qa/prod
4. **Visibilidad**: El frontend sabe exactamente qué operaciones usa
5. **Sin infraestructura extra**: No necesitamos nginx adicional

---

## 🚀 Plan de Migración Incremental

### Ola 1: Operación POC (Completada) ✅
- **Operación**: `obtenerTipoCliente`
- **Estado**: Implementada en BFF
- **Prioridad**: P0

### Ola 2: Operaciones Críticas (P0)
Migrar operaciones esenciales del flujo de compra:

| Operación | Endpoint Backend | Complejidad |
|-----------|------------------|-------------|
| `obtenerCategoria` | `categorias` | Media |
| `obtenerOfertas` | `productos` | Media |
| `obtenerMetodosdePago` | `metodospagos` | Media |
| `pagarProductoCompra` | `pagarcompra` | Alta |
| `registrarRecargaTC` | `registra.recarga.tc` | Alta |
| `finalizarRecargaTC` | `finalizar.recarga.tc` | Alta |

**Estimación**: 3-4 semanas (2 operaciones/semana)

### Ola 3: Operaciones Secundarias (P1)
Funcionalidades auxiliares:

| Operación | Endpoint Backend | Complejidad |
|-----------|------------------|-------------|
| `obtenerCaptcha` | N/A (Local Mock) | Baja |
| `validarProductoCompra` | `validarcompra` | Media |
| `enviarTokenxSMS` | `enviartoken` | Media |
| `validarTokenIngresado` | `validartoken` | Media |
| `obtenerTipoClienteNoAutenticado` | `identificarUsuario` | Baja |
| `obtenerCreditoSaldoProducto` | `creditosaldo` | Media |

**Estimación**: 2-3 semanas

### Ola 4: Operaciones Terciarias (P2)
Funcionalidades opcionales:

- `enviarNotificaciones`
- `validarRoaming`
- `obtenerPaquetesSugeridos`
- `confirmarAdelanto`
- `mantenimientoFavoritos`
- etc.

**Estimación**: 2 semanas

---

## 📋 Checklist de Integración Frontend

### 1. Preparación Frontend

- [ ] **Crear archivo de feature flags**
  - [ ] Crear `src/app/config/feature-flags.ts`
  - [ ] Definir flag para cada operación
  - [ ] Crear environments por entorno (dev/qa/prod)

- [ ] **Actualizar servicio Angular**
  - [ ] Modificar `ComprasyPagosService`
  - [ ] Agregar lógica condicional por flag
  - [ ] Mantener compatibilidad con estructura `MessageRequest`

- [ ] **Configurar base URLs**
  - [ ] BFF: `http://localhost:8080/api` (local)
  - [ ] BFF: `https://api-dev.claro.pe/portal-recargas/api` (dev)
  - [ ] BFF: `https://api.claro.pe/portal-recargas/api` (prod)

### 2. Testing Local

- [ ] **Configurar proxy de desarrollo**
  ```json
  // angular-proxy.conf.json
  {
    "/api": {
      "target": "http://localhost:8080",
      "secure": false,
      "changeOrigin": true
    },
    "/webapp-portalrecargas": {
      "target": "http://legacy-websphere:9080",
      "secure": false
    }
  }
  ```

- [ ] **Ejecutar frontend con proxy**
  ```bash
  ng serve --proxy-config angular-proxy.conf.json
  ```

- [ ] **Ejecutar BFF localmente**
  ```bash
  docker-compose up bff wiremock
  ```

### 3. Validación E2E

- [ ] **Flujo completo usuario**:
  1. Login/autenticación
  2. Llamar a `obtenerTipoCliente` (BFF)
  3. Obtener categorías (legacy o BFF según flag)
  4. Seleccionar producto
  5. Pagar (legacy inicialmente)

- [ ] **Verificar headers propagados**:
  - `X-Transaction-Id`
  - `X-User-Id`
  - `X-Channel`

- [ ] **Validar respuestas**:
  - Estructura `MessageResponse` idéntica
  - Códigos de error compatibles
  - Tiempos de respuesta aceptables

---

## 🧪 Estrategia de Testing E2E

### Herramientas

1. **Cypress** (Recomendado para Angular):
   ```typescript
   // cypress/e2e/obtener-tipo-cliente.cy.ts
   describe('Obtener Tipo Cliente - BFF', () => {
     it('Debe identificar cliente prepago', () => {
       cy.intercept('POST', '/api/v1/comprasy-pagos/obtener-tipo-cliente').as('getTipoCliente');
       
       cy.visit('/portal/compras');
       cy.get('#numLinea').type('51987654321');
       cy.get('#btnContinuar').click();
       
       cy.wait('@getTipoCliente').its('response.statusCode').should('eq', 200);
       cy.get('.tipo-cliente').should('contain', 'PREPAGO');
     });
   });
   ```

2. **Postman/Newman** (Tests de API):
   - Colección de requests para todas las operaciones
   - Scripts de validación de responses
   - Ejecución automática en CI/CD

### Escenarios de Testing

#### **Escenario 1: Happy Path**
- Usuario autenticado
- Número de línea válido
- Backend responde correctamente
- Frontend muestra datos correctos

#### **Escenario 2: Validación de Request**
- Número de línea inválido → HTTP 400
- Canal faltante → HTTP 400
- Formato incorrecto → HTTP 400

#### **Escenario 3: Errores de Backend**
- Backend timeout → HTTP 504
- Backend 5xx → HTTP 502
- Backend 4xx → Propagar código

#### **Escenario 4: Rollback**
- Deshabilitar flag `useBffObtenerTipoCliente`
- Verificar que request va al legacy
- Verificar respuesta idéntica

---

## 🔧 Configuración de Despliegue

### Kubernetes (Producción)

```yaml
# k8s/bff-deployment.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: bff-portal-recargas
spec:
  replicas: 3
  selector:
    matchLabels:
      app: bff-portal-recargas
  template:
    metadata:
      labels:
        app: bff-portal-recargas
    spec:
      containers:
      - name: bff
        image: registry.claro.pe/bff-portal-recargas:1.0.0
        ports:
        - containerPort: 8080
        env:
        - name: SPRING_PROFILES_ACTIVE
          value: "prod"
        - name: BACKEND_BASE_URL
          valueFrom:
            configMapKeyRef:
              name: bff-config
              key: backend-base-url
        - name: BACKEND_AUTHORIZATION
          valueFrom:
            secretKeyRef:
              name: bff-secrets
              key: backend-authorization
        livenessProbe:
          httpGet:
            path: /actuator/health/liveness
            port: 8080
          initialDelaySeconds: 60
          periodSeconds: 10
        readinessProbe:
          httpGet:
            path: /actuator/health/readiness
            port: 8080
          initialDelaySeconds: 30
          periodSeconds: 5
        resources:
          requests:
            memory: "512Mi"
            cpu: "500m"
          limits:
            memory: "1Gi"
            cpu: "1000m"
---
apiVersion: v1
kind: Service
metadata:
  name: bff-service
spec:
  selector:
    app: bff-portal-recargas
  ports:
  - protocol: TCP
    port: 8080
    targetPort: 8080
  type: ClusterIP
```

### ConfigMap

```yaml
# k8s/bff-configmap.yaml
apiVersion: v1
kind: ConfigMap
metadata:
  name: bff-config
data:
  backend-base-url: "http://osb-gateway.default.svc.cluster.local:8080"
  # Endpoints individuales se definen en application.yml del JAR
```

### Secrets

```yaml
# k8s/bff-secrets.yaml (aplicar con kubectl)
apiVersion: v1
kind: Secret
metadata:
  name: bff-secrets
type: Opaque
stringData:
  backend-authorization: "Basic <base64-encoded-credentials>"
  backend-authorization-portal: "Bearer <jwt-token>"
  backend-authorization-portal-recarga: "Bearer <jwt-recarga-token>"
```

---

## 📈 Métricas y Monitoreo

### Prometheus Metrics

El BFF ya expone métricas en `/actuator/prometheus`:

**Métricas clave a monitorear**:
- `http_server_requests_seconds` (latencia por endpoint)
- `http_client_requests_seconds` (latencia a backend)
- `jvm_memory_used_bytes` (uso de memoria)
- `resilience4j_circuitbreaker_state` (estado de circuit breakers)

### Dashboards Grafana

**Dashboard recomendado**:
1. **Panel 1**: Request rate (req/seg) por endpoint
2. **Panel 2**: Latencia P50, P95, P99
3. **Panel 3**: Error rate (%) por tipo
4. **Panel 4**: Comparación BFF vs Legacy (latencia)

### Alertas

```yaml
# prometheus-alerts.yaml
groups:
- name: bff-portal-recargas
  rules:
  - alert: BffHighErrorRate
    expr: rate(http_server_requests_seconds_count{status=~"5.."}[5m]) > 0.05
    for: 2m
    labels:
      severity: warning
    annotations:
      summary: "BFF tiene tasa de errores alta"
      
  - alert: BffHighLatency
    expr: histogram_quantile(0.95, rate(http_server_requests_seconds_bucket[5m])) > 2
    for: 5m
    labels:
      severity: warning
    annotations:
      summary: "BFF P95 latencia > 2s"
```

---

## 🎯 Criterios de Éxito

### Por Operación Migrada

- ✅ **Funcionalidad**: Response idéntico al legacy
- ✅ **Performance**: Latencia P95 < 2s
- ✅ **Confiabilidad**: Error rate < 0.5%
- ✅ **Cobertura**: Tests unitarios + integración + E2E
- ✅ **Documentación**: OpenAPI actualizado

### Por Ola de Migración

- ✅ **Testing**: 100% de operaciones validadas E2E
- ✅ **Rollback**: Plan de rollback documentado y probado
- ✅ **Monitoring**: Dashboards y alertas configurados
- ✅ **Training**: Equipo capacitado en debugging

### Decommission Legacy

- ✅ **26 operaciones** migradas al BFF
- ✅ **0 requests** al portlet WEF en 30 días
- ✅ **Métricas estables** por 60 días
- ✅ **Aprobación** del equipo de arquitectura

---

## 📝 Próximos Pasos Inmediatos

1. **Coordinar con equipo frontend**:
   - Reunión para presentar BFF
   - Definir estructura de feature flags
   - Acordar calendario de migración

2. **Configurar entornos**:
   - DEV: BFF + WireMock
   - QA: BFF + backend real
   - PROD: BFF (deploy canary inicialmente)

3. **Implementar primera integración**:
   - Feature flag `useBffObtenerTipoCliente = true` en DEV
   - Testing E2E

4. **Planificar Ola 2**:
   - Seleccionar próximas 3 operaciones P0
   - Estimar esfuerzo de desarrollo

---

## 🎓 Conclusión

> [!IMPORTANT]
> **Estrategia recomendada**: Feature Flags en el frontend Angular
> 
> **Ventajas clave**:
> - Control granular por operación
> - Rollback inmediato
> - Sin infraestructura adicional
> - Migración incremental segura

**Estado actual**: 
- ✅ BFF operativo con 1 operación POC
- ⚪ Integración frontend pendiente
- ⚪ 25 operaciones restantes por migrar

**Siguiente hito**: Integrar `obtenerTipoCliente` con frontend Angular usando feature flags
