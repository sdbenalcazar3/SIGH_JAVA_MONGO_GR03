package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Opcion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface OpcionRepository extends MongoRepository<Opcion, String> {

    @Query(value = "{ 'SEEST_CODIGO': ?0 }", count = true)
    long countByEstadoCodigo(String codigoEstado);

    @Query(value = "{ 'SESIS_CODIGO': ?0 }", count = true)
    long countBySistemaCodigo(String codigoSistema);
}
