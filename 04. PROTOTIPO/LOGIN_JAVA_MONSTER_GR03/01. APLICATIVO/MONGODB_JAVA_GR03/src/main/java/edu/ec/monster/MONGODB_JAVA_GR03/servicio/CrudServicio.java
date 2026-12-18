package edu.ec.monster.MONGODB_JAVA_GR03.servicio;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Usuario;
import java.util.List;
import java.util.function.Function;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public abstract class CrudServicio<T> {

    private final MongoRepository<T, String> repository;
    private final Function<T, String> id;

    protected CrudServicio(MongoRepository<T, String> repository, Function<T, String> id) {
        this.repository = repository;
        this.id = id;
    }

    public List<T> listar() {
        return repository.findAll();
    }

    public T buscar(String codigo) {
        return repository.findById(codigo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
    }

    public T guardar(T entity) {
        if (entity instanceof Usuario user) {
            if (user.getHashClave() == null) {
                repository.findById(id.apply(entity))
                        .ifPresent(existing -> user.setHashClave(((Usuario) existing).getHashClave()));
            }
            if (user.getHashClave() == null || user.getHashClave().isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "hashClave es obligatorio y no puede estar vacío");
            }
        }
        return repository.save(entity);
    }

    public void eliminar(String codigo) {
        T entity = buscar(codigo);
        repository.delete(entity);
    }
}
