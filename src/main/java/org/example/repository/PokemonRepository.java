package org.example.repository;

import org.example.model.Pokemon;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio Spring Data Mongo para la entidad Pokemon.
 * Proporciona métodos CRUD a través de MongoRepository.
 */
@Repository
public interface PokemonRepository extends MongoRepository<Pokemon, String>  {

}
