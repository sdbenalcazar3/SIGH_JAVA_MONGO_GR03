package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Persona;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.CargoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.DepartamentoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.EstadoCivilRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.GeneroRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PersonaRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PersonaServicio extends CrudServicio<Persona> {

    private final DepartamentoRepository departamentoRepository;
    private final CargoRepository cargoRepository;
    private final GeneroRepository generoRepository;
    private final EstadoCivilRepository estadoCivilRepository;
    private final UsuarioRepository usuarioRepository;

    public PersonaServicio(PersonaRepository repository,
            DepartamentoRepository departamentoRepository,
            CargoRepository cargoRepository,
            GeneroRepository generoRepository,
            EstadoCivilRepository estadoCivilRepository,
            UsuarioRepository usuarioRepository) {
        super(repository, Persona::getCodigoPersona);
        this.departamentoRepository = departamentoRepository;
        this.cargoRepository = cargoRepository;
        this.generoRepository = generoRepository;
        this.estadoCivilRepository = estadoCivilRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Persona guardar(Persona persona) {
        if (persona.getDepartamento() == null || persona.getDepartamento().getCodigoDepartamento() == null
                || !departamentoRepository.existsById(persona.getDepartamento().getCodigoDepartamento())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El departamento indicado no existe.");
        }
        if (persona.getCargo() == null || persona.getCargo().getCodigoCargo() == null
                || !cargoRepository.existsById(persona.getCargo().getCodigoCargo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El cargo indicado no existe.");
        }
        if (persona.getGenero() != null && persona.getGenero().getCodigoGenero() != null
                && !generoRepository.existsById(persona.getGenero().getCodigoGenero())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El genero indicado no existe.");
        }
        if (persona.getEstadoCivil() != null && persona.getEstadoCivil().getCodigoEstadoCivil() != null
                && !estadoCivilRepository.existsById(persona.getEstadoCivil().getCodigoEstadoCivil())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El estado civil indicado no existe.");
        }
        return super.guardar(persona);
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (usuarioRepository.countByPersonaCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "La persona tiene un usuario asociado y no puede eliminarse.");
        }
        super.eliminar(codigo);
    }
}
