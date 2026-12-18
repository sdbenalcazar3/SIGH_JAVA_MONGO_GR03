package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Sistema;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SistemaRepository extends MongoRepository<Sistema, String> {}
