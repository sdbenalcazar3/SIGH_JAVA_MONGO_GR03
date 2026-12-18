package edu.ec.monster.MONGODB_JAVA_GR03.config;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Cargo;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Departamento;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Estado;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.EstadoCivil;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Genero;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.OpcPer;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Opcion;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Perfil;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Persona;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Sistema;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.UsuPer;
import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Usuario;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.CargoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.DepartamentoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.EstadoCivilRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.EstadoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.GeneroRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.OpcPerRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.OpcionRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PerfilRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PersonaRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.SistemaRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.UsuPerRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.UsuarioRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.servicio.LoginServicio;
import edu.ec.monster.MONGODB_JAVA_GR03.utils.SeguridadUtil;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Prepara la base SIGH_GR3 en MongoDB al iniciar la aplicacion. Todas las operaciones son
 * idempotentes: si los documentos ya existen no se duplican ni sobrescriben.
 * Carga catalogos base, personal de prueba, usuarios (demo.sigh / luis.mora con clave Sigh2026),
 * perfiles (ADM / ENF) y opciones (USU / AGE / DEP).
 */
@Component
public class DatosInicialesConfig implements ApplicationRunner {

    private static final Logger LOG = LoggerFactory.getLogger(DatosInicialesConfig.class);

    private final EstadoRepository estadoRepository;
    private final SistemaRepository sistemaRepository;
    private final GeneroRepository generoRepository;
    private final EstadoCivilRepository estadoCivilRepository;
    private final DepartamentoRepository departamentoRepository;
    private final CargoRepository cargoRepository;
    private final PersonaRepository personaRepository;
    private final UsuarioRepository usuarioRepository;
    private final PerfilRepository perfilRepository;
    private final OpcionRepository opcionRepository;
    private final UsuPerRepository usuPerRepository;
    private final OpcPerRepository opcPerRepository;

    @Value("${login.datos-iniciales:true}")
    private boolean habilitado;

    @Value("${login.clave-inicial:Sigh2026}")
    private String claveInicial;

    public DatosInicialesConfig(EstadoRepository estadoRepository,
            SistemaRepository sistemaRepository,
            GeneroRepository generoRepository,
            EstadoCivilRepository estadoCivilRepository,
            DepartamentoRepository departamentoRepository,
            CargoRepository cargoRepository,
            PersonaRepository personaRepository,
            UsuarioRepository usuarioRepository,
            PerfilRepository perfilRepository,
            OpcionRepository opcionRepository,
            UsuPerRepository usuPerRepository,
            OpcPerRepository opcPerRepository) {
        this.estadoRepository = estadoRepository;
        this.sistemaRepository = sistemaRepository;
        this.generoRepository = generoRepository;
        this.estadoCivilRepository = estadoCivilRepository;
        this.departamentoRepository = departamentoRepository;
        this.cargoRepository = cargoRepository;
        this.personaRepository = personaRepository;
        this.usuarioRepository = usuarioRepository;
        this.perfilRepository = perfilRepository;
        this.opcionRepository = opcionRepository;
        this.usuPerRepository = usuPerRepository;
        this.opcPerRepository = opcPerRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!habilitado) {
            return;
        }
        sembrarCatalogosYPersonal();
        sembrarSeguridad();
        asignarClavesIniciales();
        registrarOpcionDepartamentos();
    }

    private void sembrarCatalogosYPersonal() {
        Estado activo = guardarSiFalta(estadoRepository, "A", new Estado("A", "Activo", true));
        guardarSiFalta(estadoRepository, "I", new Estado("I", "Inactivo", true));

        guardarSiFalta(sistemaRepository, "SG", new Sistema("SG", "Sistema de Gestion Hospitalaria", true));

        Genero femenino = guardarSiFalta(generoRepository, "F", new Genero("F", "Femenino", true));
        Genero masculino = guardarSiFalta(generoRepository, "M", new Genero("M", "Masculino", true));

        EstadoCivil soltero = guardarSiFalta(estadoCivilRepository, "S", new EstadoCivil("S", "Soltero", true));
        EstadoCivil casado = guardarSiFalta(estadoCivilRepository, "C", new EstadoCivil("C", "Casado", true));
        guardarSiFalta(estadoCivilRepository, "D", new EstadoCivil("D", "Divorciado", true));
        guardarSiFalta(estadoCivilRepository, "V", new EstadoCivil("V", "Viudo", true));

        Departamento d01 = guardarSiFalta(departamentoRepository, "D01", new Departamento("D01", "Administracion", true));
        Departamento d02 = guardarSiFalta(departamentoRepository, "D02", new Departamento("D02", "Emergencia", true));
        Departamento d03 = guardarSiFalta(departamentoRepository, "D03", new Departamento("D03", "Consulta Externa", true));
        Departamento d04 = guardarSiFalta(departamentoRepository, "D04", new Departamento("D04", "Laboratorio Clinico", true));
        guardarSiFalta(departamentoRepository, "D05", new Departamento("D05", "Farmacia", false));

        Cargo c01 = guardarSiFalta(cargoRepository, "C01", new Cargo("C01", "Analista de sistemas", true));
        Cargo c02 = guardarSiFalta(cargoRepository, "C02", new Cargo("C02", "Enfermera", true));
        Cargo c03 = guardarSiFalta(cargoRepository, "C03", new Cargo("C03", "Medico general", true));

        Persona p01 = guardarPersonaSiFalta("P00001", "EXT0000001", "Ana", "Ejemplo",
                "Administradora del sistema", "1700000001", LocalDate.of(1995, 4, 12),
                "0990000001", "ana.ejemplo@sigh.local", femenino, soltero, d01, c01);
        Persona p02 = guardarPersonaSiFalta("P00002", "EXT0000002", "Luis", "Mora",
                "Enfermero de turno", "1700000002", LocalDate.of(1992, 9, 30),
                "0990000002", "luis.mora@sigh.local", masculino, casado, d02, c02);
        guardarPersonaSiFalta("P00003", "EXT0000003", "Carla", "Benitez",
                "Medico de guardia", "1700000003", LocalDate.of(1988, 2, 14),
                "0990000003", "carla.benitez@sigh.local", femenino, casado, d02, c03);
        guardarPersonaSiFalta("P00004", "EXT0000004", "Mateo", "Salazar",
                "Enfermero de triaje", "1700000004", LocalDate.of(1996, 7, 21),
                "0990000004", "mateo.salazar@sigh.local", masculino, soltero, d02, c02);
        guardarPersonaSiFalta("P00005", "EXT0000005", "Sofia", "Andrade",
                "Medico de consulta", "1700000005", LocalDate.of(1990, 11, 3),
                "0990000005", "sofia.andrade@sigh.local", femenino, soltero, d03, c03);
        guardarPersonaSiFalta("P00006", "EXT0000006", "Diego", "Paredes",
                "Analista de laboratorio", "1700000006", LocalDate.of(1993, 5, 9),
                "0990000006", "diego.paredes@sigh.local", masculino, casado, d04, c01);

        String hashInicial = SeguridadUtil.sha256(claveInicial);
        guardarUsuarioSiFalta("U00001", "demo.sigh", hashInicial, "Ana Ejemplo - Administracion", p01, activo);
        guardarUsuarioSiFalta("U00002", "luis.mora", hashInicial, "Luis Mora - Emergencia", p02, activo);
    }

    private void sembrarSeguridad() {
        Estado activo = estadoRepository.findById(LoginServicio.ESTADO_ACTIVO).orElse(null);
        Sistema sg = sistemaRepository.findById("SG").orElse(null);
        Usuario u01 = usuarioRepository.findById("U00001").orElse(null);
        Usuario u02 = usuarioRepository.findById("U00002").orElse(null);
        if (activo == null || sg == null || u01 == null || u02 == null) {
            return;
        }

        Perfil adm = guardarPerfilSiFalta("ADM", "Administrador", "Administracion del SIGH", activo);
        Perfil enf = guardarPerfilSiFalta("ENF", "Enfermeria", "Personal de enfermeria", activo);

        Opcion opUsu = guardarOpcionSiFalta("USU", "Usuarios", "Seguridad", "Consulta",
                "Consulta de usuarios del sistema", sg, activo);
        Opcion opAge = guardarOpcionSiFalta("AGE", "Agenda de turnos", "Atencion", "Consulta",
                "Consulta de la agenda de turnos", sg, activo);
        Opcion opDep = guardarOpcionSiFalta(LoginServicio.OPCION_DEPARTAMENTOS, "Departamentos", "Personal",
                "Mantenimiento", "Consulta, registro, edicion y eliminacion de departamentos", sg, activo);

        LocalDateTime ayer = LocalDateTime.now().minusDays(1);
        guardarAsignacionSiFalta("UP0001", "Asignacion inicial", ayer, u01, adm, u01);
        guardarAsignacionSiFalta("UP0002", "Turno de emergencia", ayer, u02, enf, u01);

        guardarPermisoSiFalta("OP0001", "Consulta de usuarios", ayer, adm, opUsu, u01);
        guardarPermisoSiFalta("OP0002", "Consulta de agenda", ayer, enf, opAge, u01);
        guardarPermisoSiFalta("OPL001", "Mantenimiento de departamentos desde el login", ayer, adm, opDep, u01);
    }

    private void asignarClavesIniciales() {
        String hashInicial = SeguridadUtil.sha256(claveInicial);
        for (Usuario usuario : usuarioRepository.findAll()) {
            if (!SeguridadUtil.esSha256(usuario.getHashClave())) {
                usuario.setHashClave(hashInicial);
                usuario.setIntentosFallidos(0);
                usuario.setBloqueoHasta(null);
                usuario.setFechaModificacion(LocalDateTime.now());
                usuarioRepository.save(usuario);
                LOG.info("Clave inicial asignada al usuario {}", usuario.getUsuario());
            }
        }
    }

    private void registrarOpcionDepartamentos() {
        Optional<Estado> activo = estadoRepository.findById(LoginServicio.ESTADO_ACTIVO);
        Optional<Sistema> sistema = sistemaRepository.findAll().stream()
                .filter(item -> Boolean.TRUE.equals(item.getActivo()))
                .min(Comparator.comparing(Sistema::getCodigoSistema));
        if (activo.isEmpty() || sistema.isEmpty()) {
            LOG.warn("No existe el estado A o un sistema activo; no se registra la opcion DEP");
            return;
        }

        Opcion opcion = guardarOpcionSiFalta(LoginServicio.OPCION_DEPARTAMENTOS, "Departamentos",
                "Personal", "Mantenimiento", "Consulta, registro, edicion y eliminacion de departamentos",
                sistema.get(), activo.get());

        boolean yaConcedida = opcPerRepository.countByOpcionCodigo(opcion.getCodigoOpcion()) > 0;
        if (yaConcedida) {
            return;
        }

        Optional<UsuPer> asignacion = usuPerRepository.findAll().stream()
                .filter(item -> Boolean.TRUE.equals(item.getVigente()) && item.getHasta() == null)
                .min(Comparator.comparing(UsuPer::getCodigoAsignacion));
        if (asignacion.isEmpty()) {
            return;
        }

        OpcPer permiso = new OpcPer();
        permiso.setCodigoPermiso(siguienteCodigoPermiso());
        permiso.setAmbito("Mantenimiento de departamentos desde el login");
        permiso.setVigente(true);
        permiso.setDesde(LocalDateTime.now());
        permiso.setPerfil(asignacion.get().getPerfil());
        permiso.setOpcion(opcion);
        permiso.setConcedidoPor(asignacion.get().getUsuario());
        opcPerRepository.save(permiso);
        LOG.info("Opcion DEP concedida al perfil {}", asignacion.get().getPerfil().getCodigoPerfil());
    }

    private String siguienteCodigoPermiso() {
        int numero = 1;
        String codigo;
        do {
            codigo = String.format("OPL%03d", numero++);
        } while (opcPerRepository.existsById(codigo));
        return codigo;
    }

    private <T> T guardarSiFalta(org.springframework.data.mongodb.repository.MongoRepository<T, String> repo,
            String id, T entidad) {
        return repo.findById(id).orElseGet(() -> repo.save(entidad));
    }

    private Persona guardarPersonaSiFalta(String codigo, String codExt, String nombres, String apellidos,
            String funcion, String cedula, LocalDate fechaNac, String telefono, String correo,
            Genero genero, EstadoCivil estadoCivil, Departamento departamento, Cargo cargo) {
        return personaRepository.findById(codigo).orElseGet(() -> {
            Persona p = new Persona();
            p.setCodigoPersona(codigo);
            p.setCodigoExterno(codExt);
            p.setNombres(nombres);
            p.setApellidos(apellidos);
            p.setFuncion(funcion);
            p.setActivo(true);
            p.setTipoDocumento("CEDULA");
            p.setNumeroDocumento(cedula);
            p.setFechaNacimiento(fechaNac);
            p.setTelefono(telefono);
            p.setCorreo(correo);
            p.setGenero(genero);
            p.setEstadoCivil(estadoCivil);
            p.setDepartamento(departamento);
            p.setCargo(cargo);
            return personaRepository.save(p);
        });
    }

    private Usuario guardarUsuarioSiFalta(String codigo, String nombreUsuario, String hashClave,
            String pieFirma, Persona persona, Estado estado) {
        return usuarioRepository.findById(codigo).orElseGet(() -> {
            Usuario u = new Usuario();
            u.setCodigoUsuario(codigo);
            u.setUsuario(nombreUsuario);
            u.setHashClave(hashClave);
            u.setIntentosFallidos(0);
            u.setFechaCreacion(LocalDateTime.now());
            u.setPieFirma(pieFirma);
            u.setPersona(persona);
            u.setEstado(estado);
            return usuarioRepository.save(u);
        });
    }

    private Perfil guardarPerfilSiFalta(String codigo, String nombre, String descripcion, Estado estado) {
        return perfilRepository.findById(codigo).orElseGet(() -> {
            Perfil p = new Perfil();
            p.setCodigoPerfil(codigo);
            p.setNombre(nombre);
            p.setActivo(true);
            p.setDescripcion(descripcion);
            p.setEstado(estado);
            return perfilRepository.save(p);
        });
    }

    private Opcion guardarOpcionSiFalta(String codigo, String nombre, String modulo, String operacion,
            String descripcion, Sistema sistema, Estado estado) {
        return opcionRepository.findById(codigo).orElseGet(() -> {
            Opcion o = new Opcion();
            o.setCodigoOpcion(codigo);
            o.setNombre(nombre);
            o.setModulo(modulo);
            o.setOperacion(operacion);
            o.setDescripcion(descripcion);
            o.setActivo(true);
            o.setSistema(sistema);
            o.setEstado(estado);
            return opcionRepository.save(o);
        });
    }

    private void guardarAsignacionSiFalta(String codigo, String ambito, LocalDateTime desde,
            Usuario usuario, Perfil perfil, Usuario asignadoPor) {
        if (!usuPerRepository.existsById(codigo)) {
            UsuPer asignacion = new UsuPer();
            asignacion.setCodigoAsignacion(codigo);
            asignacion.setAmbito(ambito);
            asignacion.setDesde(desde);
            asignacion.setVigente(true);
            asignacion.setUsuario(usuario);
            asignacion.setPerfil(perfil);
            asignacion.setAsignadoPor(asignadoPor);
            usuPerRepository.save(asignacion);
        }
    }

    private void guardarPermisoSiFalta(String codigo, String ambito, LocalDateTime desde,
            Perfil perfil, Opcion opcion, Usuario concedidoPor) {
        if (!opcPerRepository.existsById(codigo)) {
            OpcPer permiso = new OpcPer();
            permiso.setCodigoPermiso(codigo);
            permiso.setAmbito(ambito);
            permiso.setDesde(desde);
            permiso.setVigente(true);
            permiso.setPerfil(perfil);
            permiso.setOpcion(opcion);
            permiso.setConcedidoPor(concedidoPor);
            opcPerRepository.save(permiso);
        }
    }
}
