package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.OpcPer;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface OpcPerRepository extends MongoRepository<OpcPer, String> {

    @Query("{ 'SEPER_CODIGO': ?0 }")
    List<OpcPer> findByPerfilCodigo(String codigoPerfil);

    @Query(value = "{ 'SEOPC_CODIGO': ?0 }", count = true)
    long countByOpcionCodigo(String codigoOpcion);

    @Query(value = "{ 'SEPER_CODIGO': ?0 }", count = true)
    long countByPerfilCodigo(String codigoPerfil);
}
