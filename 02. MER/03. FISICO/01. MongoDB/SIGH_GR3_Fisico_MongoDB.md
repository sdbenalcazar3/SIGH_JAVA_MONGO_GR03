# Modelo Físico NoSQL (MongoDB) — SIGH_GR3

**Base de datos:** `SIGH_GR3`  
**Motor:** MongoDB 8.0 (`mongodb://localhost:27017/SIGH_GR3`)  
**ODM:** Spring Data MongoDB (Spring Boot 4.0.6, `@Document` + `@DocumentReference`)  
**Subsistemas implementados:** Personal (`PE*`) y Seguridad (`SE*`) para los módulos **Login** y **CRUD de Departamentos**.

## 1. Estrategia de Mapeo Relacional a Documentos

Se conserva la nomenclatura oficial del SIGH (`<SUBSISTEMA><ENTIDAD>_<NOMBRE>`) utilizando los códigos de negocio como identificador `_id` de cada colección y referencias manuales (`@DocumentReference`) que almacenan únicamente el código escalar en MongoDB (evitando el sobrecosto de `DBRef` y manteniendo integridad referencial en la capa de servicios Java).

## 2. Diagrama de Colecciones y Referencias

```mermaid
erDiagram
    PEDEP_DEPART ||--o{ PEPER_PERSON : "PEDEP_CODIGO"
    PECAR_CARGO ||--o{ PEPER_PERSON : "PECAR_CODIGO"
    PEGEN_GENERO ||--o{ PEPER_PERSON : "PEGEN_CODIGO"
    PEEST_ESTADO ||--o{ PEPER_PERSON : "PEEST_CODIGO"
    PEPER_PERSON ||--o| SEUSU_USUARI : "PEPER_CODIGO (unique)"
    SEEST_ESTADO ||--o{ SEUSU_USUARI : "SEEST_CODIGO"
    SEEST_ESTADO ||--o{ SEPER_PERFIL : "SEEST_CODIGO"
    SEEST_ESTADO ||--o{ SEOPC_OPCION : "SEEST_CODIGO"
    SESIS_SISTEM ||--o{ SEOPC_OPCION : "SESIS_CODIGO"
    SEUSU_USUARI ||--o{ SEUXP_USUPER : "SEUSU_CODIGO"
    SEPER_PERFIL ||--o{ SEUXP_USUPER : "SEPER_CODIGO"
    SEPER_PERFIL ||--o{ SEOXP_OPCPER : "SEPER_CODIGO"
    SEOPC_OPCION ||--o{ SEOXP_OPCPER : "SEOPC_CODIGO"
    SEUSU_USUARI ||--o{ SETOK_RECUPE : "SEUSU_CODIGO"
```

## 3. Catálogo de Colecciones e Índices

| Colección | Entidad Java | `_id` | Índices y Restricciones |
|---|---|---|---|
| `PEDEP_DEPART` | `Departamento` | `PEDEP_CODIGO` (`D01..D05`) | PK `_id` |
| `PECAR_CARGO` | `Cargo` | `PECAR_CODIGO` (`C01..C03`) | PK `_id` |
| `PEGEN_GENERO` | `Genero` | `PEGEN_CODIGO` (`F`, `M`) | PK `_id` |
| `PEEST_ESTADO` | `EstadoCivil` | `PEEST_CODIGO` (`S`, `C`, `D`, `V`) | PK `_id` |
| `SEEST_ESTADO` | `Estado` | `SEEST_CODIGO` (`A`, `I`) | PK `_id` |
| `SESIS_SISTEM` | `Sistema` | `SESIS_CODIGO` (`SG`) | PK `_id` |
| `PEPER_PERSON` | `Persona` | `PEPER_CODIGO` (`P00001..`) | `IX_PEPER_DEPART`, `IX_PEPER_CARGO`, `IX_PEPER_CORREO` |
| `SEUSU_USUARI` | `Usuario` | `SEUSU_CODIGO` (`U00001..`) | `UK_SEUSU_USUARI` (unique), `UK_SEUSU_PERSONA` (unique) |
| `SEPER_PERFIL` | `Perfil` | `SEPER_CODIGO` (`ADM`, `ENF`) | PK `_id` |
| `SEOPC_OPCION` | `Opcion` | `SEOPC_CODIGO` (`USU`, `AGE`, `DEP`) | PK `_id` |
| `SEUXP_USUPER` | `UsuPer` | `SEUXP_CODIGO` (`UP0001..`) | `IX_SEUXP_USUARIO`, `IX_SEUXP_PERFIL` |
| `SEOXP_OPCPER` | `OpcPer` | `SEOXP_CODIGO` (`OP0001..`, `OPL001`) | `IX_SEOXP_PERFIL`, `IX_SEOXP_OPCION` |
| `SETOK_RECUPE` | `TokenRecuperacion` | ObjectId automático | `UK_SETOK_TOKEN` (unique), `SEUSU_CODIGO` |