// =====================================================================
// CRUD_JAVA_MONSTER_GR03 (MongoDB) - Datos adicionales de prueba
// Ejecutar despues de 01_sigh_gr3_mongodb.js. Agrega departamentos D04/D05
// y personal adicional para probar "Ver personal" en el CRUD.
// =====================================================================
const dbSigh = db.getSiblingDB("SIGH_GR3");

function upsert(col, doc) {
    dbSigh.getCollection(col).updateOne({ _id: doc._id }, { $setOnInsert: doc }, { upsert: true });
}

upsert("PEDEP_DEPART", { _id: "D04", PEDEP_NOMBRE: "Laboratorio Clinico", PEDEP_ACTIVO: true });
upsert("PEDEP_DEPART", { _id: "D05", PEDEP_NOMBRE: "Farmacia", PEDEP_ACTIVO: false });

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

print("Datos CRUD de MongoDB cargados correctamente.");