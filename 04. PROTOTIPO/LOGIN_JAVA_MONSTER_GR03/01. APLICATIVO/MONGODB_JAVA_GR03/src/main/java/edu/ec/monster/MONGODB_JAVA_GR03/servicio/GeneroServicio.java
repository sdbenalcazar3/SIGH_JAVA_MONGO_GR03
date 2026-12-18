package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Genero;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.GeneroRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PersonaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GeneroServicio extends CrudServicio<Genero> {

    private final PersonaRepository personaRepository;

    public GeneroServicio(GeneroRepository repository, PersonaRepository personaRepository) {
        super(repository, Genero::getCodigoGenero);
        this.personaRepository = personaRepository;
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (personaRepository.countByGeneroCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El genero esta asignado a personal y no puede eliminarse.");
        }
        super.eliminar(codigo);
    }
}
