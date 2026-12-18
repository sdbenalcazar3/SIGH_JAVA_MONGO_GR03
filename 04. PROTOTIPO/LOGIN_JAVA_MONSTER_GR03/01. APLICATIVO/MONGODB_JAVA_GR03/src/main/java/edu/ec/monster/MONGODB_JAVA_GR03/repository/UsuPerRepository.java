package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.UsuPer;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface UsuPerRepository extends MongoRepository<UsuPer, String> {

    @Query("{ 'SEUSU_CODIGO': ?0 }")
    List<UsuPer> findByUsuarioCodigo(String codigoUsuario);

    @Query(value = "{ 'SEPER_CODIGO': ?0 }", count = true)
    long countByPerfilCodigo(String codigoPerfil);

    @Query(value = "{ 'SEUSU_CODIGO': ?0 }", count = true)
    long countByUsuarioCodigo(String codigoUsuario);
}
