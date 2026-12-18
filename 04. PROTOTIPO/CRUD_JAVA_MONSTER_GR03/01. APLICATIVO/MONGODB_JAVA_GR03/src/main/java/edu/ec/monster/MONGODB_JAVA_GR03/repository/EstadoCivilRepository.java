package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.EstadoCivil;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EstadoCivilRepository extends MongoRepository<EstadoCivil, String> {}
