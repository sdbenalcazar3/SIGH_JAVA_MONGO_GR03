package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Usuario;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.EstadoRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.PersonaRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.UsuPerRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.repository.UsuarioRepository;
import edu.ec.monster.MONGODB_JAVA_GR03.utils.SeguridadUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioServicio extends CrudServicio<Usuario> {

    private final PersonaRepository personaRepository;
    private final EstadoRepository estadoRepository;
    private final UsuPerRepository usuPerRepository;

    public UsuarioServicio(UsuarioRepository repository,
            PersonaRepository personaRepository,
            EstadoRepository estadoRepository,
            UsuPerRepository usuPerRepository) {
        super(repository, Usuario::getCodigoUsuario);
        this.personaRepository = personaRepository;
        this.estadoRepository = estadoRepository;
        this.usuPerRepository = usuPerRepository;
    }

    /** Si la clave llega en texto plano se guarda su hash SHA-256 para que pueda usarse en el login. */
    @Override
    public Usuario guardar(Usuario usuario) {
        if (usuario.getPersona() == null || usuario.getPersona().getCodigoPersona() == null
                || !personaRepository.existsById(usuario.getPersona().getCodigoPersona())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La persona indicada no existe.");
        }
        if (usuario.getEstado() == null || usuario.getEstado().getCodigoEstado() == null
                || !estadoRepository.existsById(usuario.getEstado().getCodigoEstado())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El estado indicado no existe.");
        }
        if (usuario.getHashClave() != null && !usuario.getHashClave().isBlank()
                && !SeguridadUtil.esSha256(usuario.getHashClave())) {
            usuario.setHashClave(SeguridadUtil.sha256(usuario.getHashClave()));
        }
        return super.guardar(usuario);
    }

    @Override
    public void eliminar(String codigo) {
        buscar(codigo);
        if (usuPerRepository.countByUsuarioCodigo(codigo) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "El usuario tiene asignaciones de perfil y no puede eliminarse.");
        }
        super.eliminar(codigo);
    }
}
