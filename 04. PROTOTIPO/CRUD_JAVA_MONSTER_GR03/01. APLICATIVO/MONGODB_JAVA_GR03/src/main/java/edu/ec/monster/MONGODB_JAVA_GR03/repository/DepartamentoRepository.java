package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Departamento;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DepartamentoRepository extends MongoRepository<Departamento, String> {}
