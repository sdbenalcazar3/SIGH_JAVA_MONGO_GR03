package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Sistema;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.OpcionRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.SistemaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SistemaServicio extends CrudServicio<Sistema> {

    private final OpcionRepository opcionRepository;

    public SistemaServicio(SistemaRepository repository, OpcionRepository opcionRepository) {
        super(repository, Sistema::getCodigoSistema);
        this.opcionRepository = opcionRepository;
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (opcionRepository.countBySistemaCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El sistema tiene opciones asociadas y no puede eliminarse.");
        }
        super.eliminar(codigo);
    }
}
