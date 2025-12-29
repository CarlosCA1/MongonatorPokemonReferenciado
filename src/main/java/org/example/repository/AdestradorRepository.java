package org.example.repository;

import org.example.model.Adestrador;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio Spring Data Mongo para la entidad Adestrador.
 * Hereda operaciones CRUD y de consulta de MongoRepository.
 */
@Repository
public interface AdestradorRepository extends MongoRepository<Adestrador, String>  {

}
