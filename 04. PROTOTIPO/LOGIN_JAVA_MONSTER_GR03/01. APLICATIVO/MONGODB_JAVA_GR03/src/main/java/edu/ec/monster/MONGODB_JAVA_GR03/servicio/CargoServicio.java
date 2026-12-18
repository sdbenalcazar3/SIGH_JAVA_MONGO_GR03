package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Cargo;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.CargoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PersonaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CargoServicio extends CrudServicio<Cargo> {

    private final PersonaRepository personaRepository;

    public CargoServicio(CargoRepository repository, PersonaRepository personaRepository) {
        super(repository, Cargo::getCodigoCargo);
        this.personaRepository = personaRepository;
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (personaRepository.countByCargoCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El cargo tiene personal asignado y no puede eliminarse.");
        }
        super.eliminar(codigo);
    }
}
