package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Estado;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EstadoRepository extends MongoRepository<Estado, String> {}
