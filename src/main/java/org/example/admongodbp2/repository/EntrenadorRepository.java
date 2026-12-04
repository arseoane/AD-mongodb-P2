package org.example.admongodbp2.repository;

import org.example.admongodbp2.model.Entrenador;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EntrenadorRepository extends MongoRepository<Entrenador, String> {
}
