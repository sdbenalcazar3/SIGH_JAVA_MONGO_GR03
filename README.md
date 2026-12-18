# SIGH_JAVA_MONGO_GR03 — Sistema Integral de Gestión Hospitalaria (MongoDB)



## Estructura del Proyecto

- `01. UML/` — ERS, ECUD y diagramas UML del SIGH.
- `02. MER/` — Modelos Conceptual, Lógico y Modelo Físico NoSQL ([03. FISICO/01. MongoDB/SIGH_GR3_Fisico_MongoDB.md](02.%20MER/03.%20FISICO/01.%20MongoDB/SIGH_GR3_Fisico_MongoDB.md)).
- `03. BDD/` — Scripts MongoDB (`01. SCRIPTS/01. MongoDB/01. DDL` y `02. DML`), archivos JSON por colección (`02. IMPORTS`, `03. EXPORTS`) y volcado completo (`04. DUMP/SIGH_GR3_MongoDB_FULL.json`).
- `04. PROTOTIPO/`
  - `LOGIN_JAVA_MONSTER_GR03/` — Módulo de autenticación, bloqueo tras 3 intentos fallidos, control por perfiles/opciones y recuperación de clave sobre MongoDB (`01. APLICATIVO/MONGODB_JAVA_GR03` y `02. DOCUMENTACIÓN/LOGIN_JAVA_GR03.docx`).
  - `CRUD_JAVA_MONSTER_GR03/` — Módulo CRUD de departamentos (`PEDEP_DEPART`) con indicadores, filtros, consulta de personal asignado e integridad referencial sobre MongoDB (`01. APLICATIVO/MONGODB_JAVA_GR03` y `02. DOCUMENTACIÓN/CRUD_JAVA_GR03.docx`).
- `05. DOCUMENTACION/` — Diccionario conceptual y enlaces.

## Ejecución Rápida (Local)

1. Verifica que **MongoDB** esté activo en `mongodb://localhost:27017` (base de datos `SIGH_GR3`).
2. Ejecuta cualquiera de los dos módulos:


3. Abre `http://localhost:8090` e inicia sesión con:
   - **`demo.sigh`** / **`Sigh2026`** (Perfil `ADM` — con permiso `DEP` para CRUD de Departamentos)
   - **`luis.mora`** / **`Sigh2026`** (Perfil `ENF` — sin permiso `DEP`)

> Los datos iniciales se cargan automáticamente de forma idempotente al iniciar la aplicación (`DatosInicialesConfig`), y también puedes ejecutarlos manualmente en `mongosh` con `03. BDD/01. SCRIPTS/01. MongoDB/`.
