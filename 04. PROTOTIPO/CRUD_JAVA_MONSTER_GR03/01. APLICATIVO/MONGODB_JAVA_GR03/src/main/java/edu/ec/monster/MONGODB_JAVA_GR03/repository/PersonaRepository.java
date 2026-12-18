package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Persona;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface PersonaRepository extends MongoRepository<Persona, String> {

    /** Personal asignado a un departamento. */
    @Query("{ 'PEDEP_CODIGO': ?0 }")
    List<Persona> findByDepartamentoCodigo(String codigoDepartamento, Sort sort);

    @Query(value = "{ 'PEDEP_CODIGO': ?0 }", count = true)
    long countByDepartamentoCodigo(String codigoDepartamento);

    @Query(value = "{ 'PECAR_CODIGO': ?0 }", count = true)
    long countByCargoCodigo(String codigoCargo);

    @Query(value = "{ 'PEGEN_CODIGO': ?0 }", count = true)
    long countByGeneroCodigo(String codigoGenero);

    @Query(value = "{ 'PEEST_CODIGO': ?0 }", count = true)
    long countByEstadoCivilCodigo(String codigoEstadoCivil);

    Optional<Persona> findFirstByCorreoIgnoreCase(String correo);
}
