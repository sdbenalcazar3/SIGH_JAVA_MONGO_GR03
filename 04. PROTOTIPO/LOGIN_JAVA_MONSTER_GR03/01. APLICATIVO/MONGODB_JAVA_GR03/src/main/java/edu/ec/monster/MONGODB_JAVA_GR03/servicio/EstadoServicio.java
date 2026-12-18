package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Estado;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.EstadoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.OpcionRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PerfilRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EstadoServicio extends CrudServicio<Estado> {

    private final UsuarioRepository usuarioRepository;
    private final PerfilRepository perfilRepository;
    private final OpcionRepository opcionRepository;

    public EstadoServicio(EstadoRepository repository,
            UsuarioRepository usuarioRepository,
            PerfilRepository perfilRepository,
            OpcionRepository opcionRepository) {
        super(repository, Estado::getCodigoEstado);
        this.usuarioRepository = usuarioRepository;
        this.perfilRepository = perfilRepository;
        this.opcionRepository = opcionRepository;
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (usuarioRepository.countByEstadoCodigo(codigo) > 0
                || perfilRepository.countByEstadoCodigo(codigo) > 0
                || opcionRepository.countByEstadoCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El estado esta siendo utilizado por usuarios, perfiles u opciones.");
        }
        super.eliminar(codigo);
    }
}
