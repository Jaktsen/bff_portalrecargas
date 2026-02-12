# Documentación BFF Portal Recargas

Este directorio contiene toda la documentación técnica del proyecto.

## 📁 Estructura

```
docs/
├── README.md (este archivo)
├── plan_pruebas_funcionales.md   # Plan completo de testing (15 casos)
├── integration_plan.md            # Estrategia de integración con frontend
└── walkthrough.md                 # Walkthrough técnico del proyecto
```

## 📚 Documentos

### 1. [Plan de Pruebas Funcionales](./plan_pruebas_funcionales.md)
Plan exhaustivo de pruebas con:
- 8 casos funcionales (CP)
- 3 pruebas de integración (PI)
- 4 pruebas no funcionales (PNF)
- Matriz de trazabilidad
- Plan de ejecución en 4 fases
- Issues conocidos documentados

### 2. [Integration Plan](./integration_plan.md)
Estrategia de integración del BFF con:
- Frontend (React/Angular)
- Backend legacy (SOAP/REST)
- Feature flags y estrategia de despliegue
- Rollback plan

### 3. [Walkthrough Técnico](./walkthrough.md)
Documentación técnica detallada:
- Arquitectura completa
- Componentes implementados
- Endpoints y ejemplos
- Métricas del proyecto
- Lecciones aprendidas

## 🚀 Otras Documentaciones

- **[README.md raíz](../README.md)**: Guía rápida de inicio
- **[OpenAPI Spec](../src/main/resources/static/openapi.yaml)**: Especificación API completa
- **[Colección Postman](../postman/)**: Requests de prueba listos para importar

## ✅ Estado Actual

**Progreso**: 100%  
**Issue resuelto**: Error de parsing JSON corregido (MapStruct + ObjectMapper)  
**Ver detalles**: [plan_pruebas_funcionales.md#8-issues-conocidos](./plan_pruebas_funcionales.md)

---

**Última actualización**: 2026-02-11
