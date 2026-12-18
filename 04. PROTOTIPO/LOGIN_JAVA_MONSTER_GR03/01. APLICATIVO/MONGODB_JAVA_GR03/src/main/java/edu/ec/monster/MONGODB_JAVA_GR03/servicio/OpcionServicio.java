package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Opcion;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.EstadoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.OpcPerRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.OpcionRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.SistemaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OpcionServicio extends CrudServicio<Opcion> {

    private final SistemaRepository sistemaRepository;
    private final EstadoRepository estadoRepository;
    private final OpcPerRepository opcPerRepository;

    public OpcionServicio(OpcionRepository repository,
            SistemaRepository sistemaRepository,
            EstadoRepository estadoRepository,
            OpcPerRepository opcPerRepository) {
        super(repository, Opcion::getCodigoOpcion);
        this.sistemaRepository = sistemaRepository;
        this.estadoRepository = estadoRepository;
        this.opcPerRepository = opcPerRepository;
    }

    @Override
    public Opcion guardar(Opcion opcion) {
        if (opcion.getSistema() == null || opcion.getSistema().getCodigoSistema() == null
                || !sistemaRepository.existsById(opcion.getSistema().getCodigoSistema())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El sistema indicado no existe.");
        }
        if (opcion.getEstado() == null || opcion.getEstado().getCodigoEstado() == null
                || !estadoRepository.existsById(opcion.getEstado().getCodigoEstado())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El estado indicado no existe.");
        }
        return super.guardar(opcion);
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (opcPerRepository.countByOpcionCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "La opcion tiene permisos asociados y no puede eliminarse.");
        }
        super.eliminar(codigo);
    }
}
