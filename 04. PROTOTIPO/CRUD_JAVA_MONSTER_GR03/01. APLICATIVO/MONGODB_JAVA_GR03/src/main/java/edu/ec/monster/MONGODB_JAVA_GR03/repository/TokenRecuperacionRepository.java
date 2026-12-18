package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.TokenRecuperacion;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface TokenRecuperacionRepository extends MongoRepository<TokenRecuperacion, String> {

    Optional<TokenRecuperacion> findByToken(String token);

    @Query(value = "{ 'SEUSU_CODIGO': ?0, 'SETOK_FECCRE': { $gt: ?1 } }", count = true)
    long countByUsuarioCodigoAndFechaCreacionAfter(String codigoUsuario, LocalDateTime desde);
}
