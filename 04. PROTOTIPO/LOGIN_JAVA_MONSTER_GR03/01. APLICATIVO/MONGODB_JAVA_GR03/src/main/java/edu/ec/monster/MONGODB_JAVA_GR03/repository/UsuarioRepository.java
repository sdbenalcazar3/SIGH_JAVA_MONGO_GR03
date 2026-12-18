package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Usuario;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByUsuarioIgnoreCase(String usuario);

    @Query("{ 'PEPER_CODIGO': ?0 }")
    Optional<Usuario> findByPersonaCodigo(String codigoPersona);

    @Query(value = "{ 'PEPER_CODIGO': ?0 }", count = true)
    long countByPersonaCodigo(String codigoPersona);

    @Query(value = "{ 'SEEST_CODIGO': ?0 }", count = true)
    long countByEstadoCodigo(String codigoEstado);
}
