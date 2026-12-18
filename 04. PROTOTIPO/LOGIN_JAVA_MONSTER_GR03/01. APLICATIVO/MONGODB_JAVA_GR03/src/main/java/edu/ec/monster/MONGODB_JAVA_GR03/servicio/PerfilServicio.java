package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Perfil;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.EstadoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.OpcPerRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PerfilRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.UsuPerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PerfilServicio extends CrudServicio<Perfil> {

    private final EstadoRepository estadoRepository;
    private final UsuPerRepository usuPerRepository;
    private final OpcPerRepository opcPerRepository;

    public PerfilServicio(PerfilRepository repository,
            EstadoRepository estadoRepository,
            UsuPerRepository usuPerRepository,
            OpcPerRepository opcPerRepository) {
        super(repository, Perfil::getCodigoPerfil);
        this.estadoRepository = estadoRepository;
        this.usuPerRepository = usuPerRepository;
        this.opcPerRepository = opcPerRepository;
    }

    @Override
    public Perfil guardar(Perfil perfil) {
        if (perfil.getEstado() == null || perfil.getEstado().getCodigoEstado() == null
                || !estadoRepository.existsById(perfil.getEstado().getCodigoEstado())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El estado indicado no existe.");
        }
        return super.guardar(perfil);
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (usuPerRepository.countByPerfilCodigo(codigo) > 0 || opcPerRepository.countByPerfilCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El perfil tiene usuarios o permisos asociados y no puede eliminarse.");
        }
        super.eliminar(codigo);
    }
}
