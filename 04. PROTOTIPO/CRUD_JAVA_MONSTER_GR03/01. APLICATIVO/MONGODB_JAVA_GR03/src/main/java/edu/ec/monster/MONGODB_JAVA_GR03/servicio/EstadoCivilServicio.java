package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.EstadoCivil;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.EstadoCivilRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PersonaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EstadoCivilServicio extends CrudServicio<EstadoCivil> {

    private final PersonaRepository personaRepository;

    public EstadoCivilServicio(EstadoCivilRepository repository, PersonaRepository personaRepository) {
        super(repository, EstadoCivil::getCodigoEstadoCivil);
        this.personaRepository = personaRepository;
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (personaRepository.countByEstadoCivilCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El estado civil esta asignado a personal y no puede eliminarse.");
        }
        super.eliminar(codigo);
    }
}
