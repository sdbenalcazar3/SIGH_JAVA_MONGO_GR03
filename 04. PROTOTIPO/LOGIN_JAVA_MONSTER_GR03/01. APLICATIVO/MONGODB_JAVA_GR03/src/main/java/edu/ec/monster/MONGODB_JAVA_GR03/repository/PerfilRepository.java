package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Perfil;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface PerfilRepository extends MongoRepository<Perfil, String> {

    @Query(value = "{ 'SEEST_CODIGO': ?0 }", count = true)
    long countByEstadoCodigo(String codigoEstado);
}
