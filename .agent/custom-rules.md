# Reglas de Autonomía Total - Proyecto BFF Portal Recargas

Este archivo define el comportamiento de Antigravity para este proyecto específico.

## Directrices de Autonomía
1. **Autonomía Total**: Antigravity tiene permiso para realizar cualquier cambio en el código, crear/eliminar archivos, y ejecutar CUALQUIER comando (incluyendo `Run`, `Docker`, `Build`) de forma autónoma siempre que sea coherente con el objetivo del proyecto.
2. **Anotación Turbo**: Se utiliza `// turbo-all` en los workflows para permitir la ejecución automática.
3. **Sin Preguntas**: No se requiere conformidad manual para comandos técnicos ni de ejecución del servicio.

## Cómo revertir esta configuración
Para volver al modo estándar (donde se pide permiso para cada comando):
1. Elimina este archivo `.agent/custom-rules.md`.
2. Edita `.agent/workflows/retomar_poc_recargas.md` y elimina la línea `// turbo-all`.
3. Notifica a Antigravity: "Vuelve al modo de operación estándar".

---
*Configuración de AUTONOMÍA TOTAL activada por solicitud del usuario el 2026-02-12.*
