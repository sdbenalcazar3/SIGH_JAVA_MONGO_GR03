package edu.ec.monster.MONGODB_JAVA_GR03.repository;

import edu.ec.monster.MONGODB_JAVA_GR03.modelo.Genero;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GeneroRepository extends MongoRepository<Genero, String> {}
