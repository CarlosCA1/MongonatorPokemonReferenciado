package org.example.service;

import org.example.model.Pokemon;
import org.example.model.Adestrador;
import org.example.repository.PokemonRepository;
import org.example.repository.AdestradorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio para operaciones relacionadas con Pokemon.
 * Incluye búsqueda del adestrador asociado mediante id almacenado en Pokemon.
 */
@Service
public class PokemonService {

    private final PokemonRepository pokemonRepo;
    private final AdestradorRepository adestradorRepo;

    /**
     * Constructor inyectado por Spring.
     *
     * @param pokemonRepo    repositorio de pokemons
     * @param adestradorRepo repositorio de adestradores
     */
    public PokemonService(PokemonRepository pokemonRepo, AdestradorRepository adestradorRepo) {
        this.pokemonRepo = pokemonRepo;
        this.adestradorRepo = adestradorRepo;
    }

    /**
     * Guarda un nuevo Pokémon.
     *
     * @param a instancia de Pokemon a guardar
     */
    public void crearPokemon(Pokemon a) {
        pokemonRepo.save(a);
    }

    /**
     * Busca un Pokémon por su id.
     *
     * @param id id del Pokémon
     * @return Pokemon o null si no existe
     */
    public Pokemon buscarPokemon(String id) {
        return pokemonRepo.findById(id).orElse(null);
    }

    /**
     * Devuelve la lista de todos los Pokémons.
     *
     * @return lista de Pokemon
     */
    public List<Pokemon> buscarPokemons() {
        return pokemonRepo.findAll();
    }

    /**
     * Busca el adestrador asociado a un Pokémon dado su id.
     *
     * @param idPokemon id del Pokémon
     * @return Adestrador o null si no existe
     */
    public Adestrador buscarAdestradorDePokemon(String idPokemon) {
        Pokemon pokemon = buscarPokemon(idPokemon);
        if (pokemon == null) return null;

        // Busca el adestrador por el id almacenado en el Pokémon
        Adestrador adestrador = adestradorRepo.findById(pokemon.getIdAdestrador()).orElse(null);


        return adestrador;
    }
}