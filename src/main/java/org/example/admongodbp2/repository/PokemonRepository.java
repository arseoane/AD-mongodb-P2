package org.example.admongodbp2.repository;

import org.example.admongodbp2.model.Pokemon;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PokemonRepository extends MongoRepository<Pokemon, String> {
    boolean existsByTrainerId(String trainerId);
}
