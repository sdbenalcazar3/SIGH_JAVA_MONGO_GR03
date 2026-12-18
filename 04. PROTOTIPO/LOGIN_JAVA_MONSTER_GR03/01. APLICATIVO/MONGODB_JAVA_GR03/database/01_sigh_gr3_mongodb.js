// =====================================================================
// SIGH_GR3 - Script MongoDB (mongosh) para Login + CRUD Departamentos
// Uso opcional:
//   mongosh mongodb://localhost:27017/SIGH_GR3 01_sigh_gr3_mongodb.js
//
// Nota: La aplicacion Spring Boot (DatosInicialesConfig) tambien crea
// automaticamente estos mismos documentos de forma idempotente al iniciar.
// Usuarios de prueba (clave Sigh2026):
//   demo.sigh  -> perfil ADM, con opcion DEP (CRUD Departamentos)
//   luis.mora  -> perfil ENF, sin opcion DEP (solo consulta de perfil)
// =====================================================================

const dbSigh = db.getSiblingDB("SIGH_GR3");

function upsert(col, doc) {
    dbSigh.getCollection(col).updateOne(
        { _id: doc._id },
        { $setOnInsert: doc },
        { upsert: true }
    );
}

// ---------------------------- Catalogos ----------------------------
upsert("SEEST_ESTADO", { _id: "A", SEEST_NOMBRE: "Activo", SEEST_ACTIVO: true });
upsert("SEEST_ESTADO", { _id: "I", SEEST_NOMBRE: "Inactivo", SEEST_ACTIVO: true });

upsert("SESIS_SISTEM", { _id: "SG", SESIS_NOMBRE: "Sistema de Gestion Hospitalaria", SESIS_ACTIVO: true });

upsert("PEGEN_GENERO", { _id: "F", PEGEN_NOMBRE: "Femenino", PEGEN_ACTIVO: true });
upsert("PEGEN_GENERO", { _id: "M", PEGEN_NOMBRE: "Masculino", PEGEN_ACTIVO: true });

upsert("PEEST_ESTADO", { _id: "S", PEEST_NOMBRE: "Soltero", PEEST_ACTIVO: true });
upsert("PEEST_ESTADO", { _id: "C", PEEST_NOMBRE: "Casado", PEEST_ACTIVO: true });
upsert("PEEST_ESTADO", { _id: "D", PEEST_NOMBRE: "Divorciado", PEEST_ACTIVO: true });
upsert("PEEST_ESTADO", { _id: "V", PEEST_NOMBRE: "Viudo", PEEST_ACTIVO: true });

upsert("PEDEP_DEPART", { _id: "D01", PEDEP_NOMBRE: "Administracion", PEDEP_ACTIVO: true });
upsert("PEDEP_DEPART", { _id: "D02", PEDEP_NOMBRE: "Emergencia", PEDEP_ACTIVO: true });
upsert("PEDEP_DEPART", { _id: "D03", PEDEP_NOMBRE: "Consulta Externa", PEDEP_ACTIVO: true });
upsert("PEDEP_DEPART", { _id: "D04", PEDEP_NOMBRE: "Laboratorio Clinico", PEDEP_ACTIVO: true });
upsert("PEDEP_DEPART", { _id: "D05", PEDEP_NOMBRE: "Farmacia", PEDEP_ACTIVO: false });

upsert("PECAR_CARGO", { _id: "C01", PECAR_NOMBRE: "Analista de sistemas", PECAR_ACTIVO: true });
upsert("PECAR_CARGO", { _id: "C02", PECAR_NOMBRE: "Enfermera", PECAR_ACTIVO: true });
upsert("PECAR_CARGO", { _id: "C03", PECAR_NOMBRE: "Medico general", PECAR_ACTIVO: true });

// ---------------------------- Personal ----------------------------
upsert("PEPER_PERSON", {
    _id: "P00001", PEPER_CODEXT: "EXT0000001", PEPER_NOMBRE: "Ana", PEPER_APELLI: "Ejemplo",
    PEPER_FUNCIO: "Administradora del sistema", PEPER_ACTIVO: true, PEPER_TIPDOC: "CEDULA",
    PEPER_NUMDOC: "1700000001", PEPER_FECNAC: new Date("1995-04-12T00:00:00Z"),
    PEPER_TELEFO: "0990000001", PEPER_CORREO: "ana.ejemplo@sigh.local",
    PEGEN_CODIGO: "F", PEEST_CODIGO: "S", PEDEP_CODIGO: "D01", PECAR_CODIGO: "C01"
});
upsert("PEPER_PERSON", {
    _id: "P00002", PEPER_CODEXT: "EXT0000002", PEPER_NOMBRE: "Luis", PEPER_APELLI: "Mora",
    PEPER_FUNCIO: "Enfermero de turno", PEPER_ACTIVO: true, PEPER_TIPDOC: "CEDULA",
    PEPER_NUMDOC: "1700000002", PEPER_FECNAC: new Date("1992-09-30T00:00:00Z"),
    PEPER_TELEFO: "0990000002", PEPER_CORREO: "luis.mora@sigh.local",
    PEGEN_CODIGO: "M", PEEST_CODIGO: "C", PEDEP_CODIGO: "D02", PECAR_CODIGO: "C02"
});
upsert("PEPER_PERSON", {
    _id: "P00003", PEPER_CODEXT: "EXT0000003", PEPER_NOMBRE: "Carla", PEPER_APELLI: "Benitez",
    PEPER_FUNCIO: "Medico de guardia", PEPER_ACTIVO: true, PEPER_TIPDOC: "CEDULA",
    PEPER_NUMDOC: "1700000003", PEPER_FECNAC: new Date("1988-02-14T00:00:00Z"),
    PEPER_TELEFO: "0990000003", PEPER_CORREO: "carla.benitez@sigh.local",
    PEGEN_CODIGO: "F", PEEST_CODIGO: "C", PEDEP_CODIGO: "D02", PECAR_CODIGO: "C03"
});
upsert("PEPER_PERSON", {
    _id: "P00004", PEPER_CODEXT: "EXT0000004", PEPER_NOMBRE: "Mateo", PEPER_APELLI: "Salazar",
    PEPER_FUNCIO: "Enfermero de triaje", PEPER_ACTIVO: true, PEPER_TIPDOC: "CEDULA",
    PEPER_NUMDOC: "1700000004", PEPER_FECNAC: new Date("1996-07-21T00:00:00Z"),
    PEPER_TELEFO: "0990000004", PEPER_CORREO: "mateo.salazar@sigh.local",
    PEGEN_CODIGO: "M", PEEST_CODIGO: "S", PEDEP_CODIGO: "D02", PECAR_CODIGO: "C02"
});
upsert("PEPER_PERSON", {
    _id: "P00005", PEPER_CODEXT: "EXT0000005", PEPER_NOMBRE: "Sofia", PEPER_APELLI: "Andrade",
    PEPER_FUNCIO: "Medico de consulta", PEPER_ACTIVO: true, PEPER_TIPDOC: "CEDULA",
    PEPER_NUMDOC: "1700000005", PEPER_FECNAC: new Date("1990-11-03T00:00:00Z"),
    PEPER_TELEFO: "0990000005", PEPER_CORREO: "sofia.andrade@sigh.local",
    PEGEN_CODIGO: "F", PEEST_CODIGO: "S", PEDEP_CODIGO: "D03", PECAR_CODIGO: "C03"
});
upsert("PEPER_PERSON", {
    _id: "P00006", PEPER_CODEXT: "EXT0000006", PEPER_NOMBRE: "Diego", PEPER_APELLI: "Paredes",
    PEPER_FUNCIO: "Analista de laboratorio", PEPER_ACTIVO: true, PEPER_TIPDOC: "CEDULA",
    PEPER_NUMDOC: "1700000006", PEPER_FECNAC: new Date("1993-05-09T00:00:00Z"),
    PEPER_TELEFO: "0990000006", PEPER_CORREO: "diego.paredes@sigh.local",
    PEGEN_CODIGO: "M", PEEST_CODIGO: "C", PEDEP_CODIGO: "D04", PECAR_CODIGO: "C01"
});

// ---------------------------- Seguridad ----------------------------
const hashSigh2026 = "c4670d723a6334e6c55813cd5c87efcf5514c7913449105048877cb6f1938138";
const ahora = new Date();
const ayer = new Date(ahora.getTime() - 24 * 60 * 60 * 1000);

upsert("SEUSU_USUARI", {
    _id: "U00001", SEUSU_USUARI: "demo.sigh", SEUSU_HASHCL: hashSigh2026,
    SEUSU_INTFAL: 0, SEUSU_FECCRE: ahora, SEUSU_PIEFIR: "Ana Ejemplo - Administracion",
    PEPER_CODIGO: "P00001", SEEST_CODIGO: "A"
});
upsert("SEUSU_USUARI", {
    _id: "U00002", SEUSU_USUARI: "luis.mora", SEUSU_HASHCL: hashSigh2026,
    SEUSU_INTFAL: 0, SEUSU_FECCRE: ahora, SEUSU_PIEFIR: "Luis Mora - Emergencia",
    PEPER_CODIGO: "P00002", SEEST_CODIGO: "A"
});

upsert("SEPER_PERFIL", {
    _id: "ADM", SEPER_NOMBRE: "Administrador", SEPER_ACTIVO: true,
    SEPER_DESCRI: "Administracion del SIGH", SEEST_CODIGO: "A"
});
upsert("SEPER_PERFIL", {
    _id: "ENF", SEPER_NOMBRE: "Enfermeria", SEPER_ACTIVO: true,
    SEPER_DESCRI: "Personal de enfermeria", SEEST_CODIGO: "A"
});

upsert("SEOPC_OPCION", {
    _id: "USU", SEOPC_NOMBRE: "Usuarios", SEOPC_MODULO: "Seguridad", SEOPC_OPERAC: "Consulta",
    SEOPC_DESCRI: "Consulta de usuarios del sistema", SEOPC_ACTIVO: true, SESIS_CODIGO: "SG", SEEST_CODIGO: "A"
});
upsert("SEOPC_OPCION", {
    _id: "AGE", SEOPC_NOMBRE: "Agenda de turnos", SEOPC_MODULO: "Atencion", SEOPC_OPERAC: "Consulta",
    SEOPC_DESCRI: "Consulta de la agenda de turnos", SEOPC_ACTIVO: true, SESIS_CODIGO: "SG", SEEST_CODIGO: "A"
});
upsert("SEOPC_OPCION", {
    _id: "DEP", SEOPC_NOMBRE: "Departamentos", SEOPC_MODULO: "Personal", SEOPC_OPERAC: "Mantenimiento",
    SEOPC_DESCRI: "Consulta, registro, edicion y eliminacion de departamentos",
    SEOPC_ACTIVO: true, SESIS_CODIGO: "SG", SEEST_CODIGO: "A"
});

upsert("SEUXP_USUPER", {
    _id: "UP0001", SEUXP_DESDE: ayer, SEUXP_AMBITO: "Asignacion inicial", SEUXP_VIGENT: true,
    SEUSU_CODIGO: "U00001", SEPER_CODIGO: "ADM", SEUSU_CODIGO_ASIGNA: "U00001"
});
upsert("SEUXP_USUPER", {
    _id: "UP0002", SEUXP_DESDE: ayer, SEUXP_AMBITO: "Turno de emergencia", SEUXP_VIGENT: true,
    SEUSU_CODIGO: "U00002", SEPER_CODIGO: "ENF", SEUSU_CODIGO_ASIGNA: "U00001"
});

upsert("SEOXP_OPCPER", {
    _id: "OP0001", SEOXP_AMBITO: "Consulta de usuarios", SEOXP_VIGENT: true, SEOXP_DESDE: ayer,
    SEPER_CODIGO: "ADM", SEOPC_CODIGO: "USU", SEUSU_CODIGO: "U00001"
});
upsert("SEOXP_OPCPER", {
    _id: "OP0002", SEOXP_AMBITO: "Consulta de agenda", SEOXP_VIGENT: true, SEOXP_DESDE: ayer,
    SEPER_CODIGO: "ENF", SEOPC_CODIGO: "AGE", SEUSU_CODIGO: "U00001"
});
upsert("SEOXP_OPCPER", {
    _id: "OPL001", SEOXP_AMBITO: "Mantenimiento de departamentos desde el login", SEOXP_VIGENT: true, SEOXP_DESDE: ayer,
    SEPER_CODIGO: "ADM", SEOPC_CODIGO: "DEP", SEUSU_CODIGO: "U00001"
});

// ---------------------------- Indices ----------------------------
dbSigh.SEUSU_USUARI.createIndex({ SEUSU_USUARI: 1 }, { unique: true });
dbSigh.SEUSU_USUARI.createIndex({ PEPER_CODIGO: 1 }, { unique: true });
dbSigh.SETOK_RECUPE.createIndex({ SETOK_TOKEN: 1 }, { unique: true });
dbSigh.PEPER_PERSON.createIndex({ PEDEP_CODIGO: 1 });
dbSigh.PEPER_PERSON.createIndex({ PEPER_CORREO: 1 });
dbSigh.SEUXP_USUPER.createIndex({ SEUSU_CODIGO: 1 });
dbSigh.SEOXP_OPCPER.createIndex({ SEPER_CODIGO: 1 });

print("Base SIGH_GR3 en MongoDB inicializada correctamente.");
