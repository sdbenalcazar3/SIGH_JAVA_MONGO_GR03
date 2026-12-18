// =====================================================================
// Nombre del SGBD:  MongoDB 7.x / 8.x
// Proyecto:         SIGH_GR3 - Sistema Integral de Gestion Hospitalaria
// Modelo fisico:    02. MER/03. FISICO/01. MongoDB/SIGH_GR3_Fisico_MongoDB.md
// Script:           DDL - Creacion de colecciones, validadores JSON Schema e indices
// Uso:              mongosh mongodb://localhost:27017/SIGH_GR3 SIGH_GR3_DDL_MongoDB.js
// =====================================================================

const dbSigh = db.getSiblingDB("SIGH_GR3");

function crearColeccion(nombre, schema) {
    const existentes = dbSigh.getCollectionNames();
    if (!existentes.includes(nombre)) {
        dbSigh.createCollection(nombre, {
            validator: { $jsonSchema: schema },
            validationLevel: "moderate"
        });
    } else {
        dbSigh.runCommand({
            collMod: nombre,
            validator: { $jsonSchema: schema },
            validationLevel: "moderate"
        });
    }
}

crearColeccion("SEEST_ESTADO", {
    bsonType: "object",
    required: ["_id", "SEEST_NOMBRE", "SEEST_ACTIVO"],
    properties: {
        _id: { bsonType: "string", maxLength: 1 },
        SEEST_NOMBRE: { bsonType: "string", maxLength: 100 },
        SEEST_ACTIVO: { bsonType: "bool" }
    }
});

crearColeccion("SESIS_SISTEM", {
    bsonType: "object",
    required: ["_id", "SESIS_NOMBRE", "SESIS_ACTIVO"],
    properties: {
        _id: { bsonType: "string", maxLength: 2 },
        SESIS_NOMBRE: { bsonType: "string", maxLength: 100 },
        SESIS_ACTIVO: { bsonType: "bool" }
    }
});

crearColeccion("PEGEN_GENERO", {
    bsonType: "object",
    required: ["_id", "PEGEN_NOMBRE", "PEGEN_ACTIVO"],
    properties: {
        _id: { bsonType: "string", maxLength: 1 },
        PEGEN_NOMBRE: { bsonType: "string", maxLength: 100 },
        PEGEN_ACTIVO: { bsonType: "bool" }
    }
});

crearColeccion("PEEST_ESTADO", {
    bsonType: "object",
    required: ["_id", "PEEST_NOMBRE", "PEEST_ACTIVO"],
    properties: {
        _id: { bsonType: "string", maxLength: 1 },
        PEEST_NOMBRE: { bsonType: "string", maxLength: 100 },
        PEEST_ACTIVO: { bsonType: "bool" }
    }
});

crearColeccion("PEDEP_DEPART", {
    bsonType: "object",
    required: ["_id", "PEDEP_NOMBRE", "PEDEP_ACTIVO"],
    properties: {
        _id: { bsonType: "string", maxLength: 3 },
        PEDEP_NOMBRE: { bsonType: "string", maxLength: 100 },
        PEDEP_ACTIVO: { bsonType: "bool" }
    }
});

crearColeccion("PECAR_CARGO", {
    bsonType: "object",
    required: ["_id", "PECAR_NOMBRE", "PECAR_ACTIVO"],
    properties: {
        _id: { bsonType: "string", maxLength: 3 },
        PECAR_NOMBRE: { bsonType: "string", maxLength: 100 },
        PECAR_ACTIVO: { bsonType: "bool" }
    }
});

crearColeccion("PEPER_PERSON", {
    bsonType: "object",
    required: ["_id", "PEPER_CODEXT", "PEPER_NOMBRE", "PEPER_APELLI", "PEPER_FUNCIO", "PEPER_ACTIVO", "PEDEP_CODIGO", "PECAR_CODIGO"],
    properties: {
        _id: { bsonType: "string", maxLength: 6 },
        PEPER_CODEXT: { bsonType: "string", maxLength: 10 },
        PEPER_NOMBRE: { bsonType: "string", maxLength: 255 },
        PEPER_APELLI: { bsonType: "string", maxLength: 150 },
        PEPER_FUNCIO: { bsonType: "string", maxLength: 255 },
        PEPER_ACTIVO: { bsonType: "bool" },
        PEPER_CORREO: { bsonType: ["string", "null"], maxLength: 150 },
        PEDEP_CODIGO: { bsonType: "string", maxLength: 3 },
        PECAR_CODIGO: { bsonType: "string", maxLength: 3 }
    }
});

crearColeccion("SEUSU_USUARI", {
    bsonType: "object",
    required: ["_id", "SEUSU_USUARI", "SEUSU_HASHCL", "SEUSU_INTFAL", "SEUSU_FECCRE", "PEPER_CODIGO", "SEEST_CODIGO"],
    properties: {
        _id: { bsonType: "string", maxLength: 6 },
        SEUSU_USUARI: { bsonType: "string", maxLength: 255 },
        SEUSU_HASHCL: { bsonType: "string", maxLength: 255 },
        SEUSU_INTFAL: { bsonType: "int" },
        SEUSU_FECCRE: { bsonType: "date" },
        PEPER_CODIGO: { bsonType: "string", maxLength: 6 },
        SEEST_CODIGO: { bsonType: "string", maxLength: 1 }
    }
});

crearColeccion("SEPER_PERFIL", {
    bsonType: "object",
    required: ["_id", "SEPER_NOMBRE", "SEPER_ACTIVO", "SEEST_CODIGO"],
    properties: {
        _id: { bsonType: "string", maxLength: 3 },
        SEPER_NOMBRE: { bsonType: "string", maxLength: 255 },
        SEPER_ACTIVO: { bsonType: "bool" },
        SEEST_CODIGO: { bsonType: "string", maxLength: 1 }
    }
});

crearColeccion("SEOPC_OPCION", {
    bsonType: "object",
    required: ["_id", "SEOPC_NOMBRE", "SEOPC_MODULO", "SEOPC_OPERAC", "SEOPC_ACTIVO", "SESIS_CODIGO", "SEEST_CODIGO"],
    properties: {
        _id: { bsonType: "string", maxLength: 3 },
        SEOPC_NOMBRE: { bsonType: "string", maxLength: 100 },
        SEOPC_MODULO: { bsonType: "string", maxLength: 255 },
        SEOPC_OPERAC: { bsonType: "string", maxLength: 255 },
        SEOPC_ACTIVO: { bsonType: "bool" },
        SESIS_CODIGO: { bsonType: "string", maxLength: 2 },
        SEEST_CODIGO: { bsonType: "string", maxLength: 1 }
    }
});

crearColeccion("SEUXP_USUPER", {
    bsonType: "object",
    required: ["_id", "SEUXP_DESDE", "SEUXP_AMBITO", "SEUXP_VIGENT", "SEUSU_CODIGO", "SEPER_CODIGO", "SEUSU_CODIGO_ASIGNA"],
    properties: {
        _id: { bsonType: "string", maxLength: 6 },
        SEUXP_DESDE: { bsonType: "date" },
        SEUXP_AMBITO: { bsonType: "string", maxLength: 255 },
        SEUXP_VIGENT: { bsonType: "bool" },
        SEUSU_CODIGO: { bsonType: "string", maxLength: 6 },
        SEPER_CODIGO: { bsonType: "string", maxLength: 3 },
        SEUSU_CODIGO_ASIGNA: { bsonType: "string", maxLength: 6 }
    }
});

crearColeccion("SEOXP_OPCPER", {
    bsonType: "object",
    required: ["_id", "SEOXP_AMBITO", "SEOXP_VIGENT", "SEOXP_DESDE", "SEPER_CODIGO", "SEOPC_CODIGO", "SEUSU_CODIGO"],
    properties: {
        _id: { bsonType: "string", maxLength: 6 },
        SEOXP_AMBITO: { bsonType: "string", maxLength: 255 },
        SEOXP_VIGENT: { bsonType: "bool" },
        SEOXP_DESDE: { bsonType: "date" },
        SEPER_CODIGO: { bsonType: "string", maxLength: 3 },
        SEOPC_CODIGO: { bsonType: "string", maxLength: 3 },
        SEUSU_CODIGO: { bsonType: "string", maxLength: 6 }
    }
});

crearColeccion("SETOK_RECUPE", {
    bsonType: "object",
    required: ["SETOK_TOKEN", "SETOK_FECCRE", "SETOK_EXPIRA", "SETOK_USADO", "SEUSU_CODIGO"],
    properties: {
        SETOK_TOKEN: { bsonType: "string", maxLength: 64 },
        SETOK_FECCRE: { bsonType: "date" },
        SETOK_EXPIRA: { bsonType: "date" },
        SETOK_USADO: { bsonType: "bool" },
        SEUSU_CODIGO: { bsonType: "string", maxLength: 6 }
    }
});

// Indices unicos y de consulta
dbSigh.SEUSU_USUARI.createIndex({ SEUSU_USUARI: 1 }, { unique: true, name: "UK_SEUSU_USUARI" });
dbSigh.SEUSU_USUARI.createIndex({ PEPER_CODIGO: 1 }, { unique: true, name: "UK_SEUSU_PERSONA" });
dbSigh.SETOK_RECUPE.createIndex({ SETOK_TOKEN: 1 }, { unique: true, name: "UK_SETOK_TOKEN" });
dbSigh.PEPER_PERSON.createIndex({ PEDEP_CODIGO: 1 }, { name: "IX_PEPER_DEPART" });
dbSigh.PEPER_PERSON.createIndex({ PECAR_CODIGO: 1 }, { name: "IX_PEPER_CARGO" });
dbSigh.PEPER_PERSON.createIndex({ PEPER_CORREO: 1 }, { name: "IX_PEPER_CORREO" });
dbSigh.SEUXP_USUPER.createIndex({ SEUSU_CODIGO: 1 }, { name: "IX_SEUXP_USUARIO" });
dbSigh.SEUXP_USUPER.createIndex({ SEPER_CODIGO: 1 }, { name: "IX_SEUXP_PERFIL" });
dbSigh.SEOXP_OPCPER.createIndex({ SEPER_CODIGO: 1 }, { name: "IX_SEOXP_PERFIL" });
dbSigh.SEOXP_OPCPER.createIndex({ SEOPC_CODIGO: 1 }, { name: "IX_SEOXP_OPCION" });

print("DDL MongoDB para SIGH_GR3 aplicado correctamente (13 colecciones e indices).");