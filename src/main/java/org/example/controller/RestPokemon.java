package org.example.controller;

import org.example.model.Pokemon;
import org.example.model.Adestrador;
import org.example.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para operaciones sobre la colección de Pokemon.
 * Expone endpoints bajo la ruta base definida en {@link #MAPPING}.
 *
 * Rutas principales:
 * - POST  /gardar                 : Guarda un Pokémon (payload JSON).
 * - GET   /listarTodos            : Lista todos los Pokémon.
 * - GET   /getAdestradorDePokemon/{id} : Obtiene el Adestrador asociado a un Pokémon.
 */
@RestController
@RequestMapping(RestPokemon.MAPPING)
public class RestPokemon {

    /**
     * Ruta base del controlador de Pokémon.
     */
    public static final String MAPPING = "/mongodb/pokemon";

    /**
     * Servicio para operaciones de Pokemon (CRUD y consultas relacionadas).
     * Inyectado por Spring.
     */
    @Autowired
    private PokemonService pokemonService;

    /**
     * Guarda (o actualiza) un Pokémon recibido en el cuerpo de la petición.
     *
     * @param pokemon objeto JSON deserializado a Pokemon
     * @return ResponseEntity con estado 200 (OK) si la operación fue correcta
     */
    @PostMapping("/gardar")
    public ResponseEntity<Pokemon> gardar(@RequestBody Pokemon pokemon) {
        // Delegar guardado al servicio
        pokemonService.crearPokemon(pokemon);
        // Responder con OK (sin cuerpo)
        return new ResponseEntity<>(HttpStatus.OK);
    }

    /**
     * Devuelve todos los Pokémon almacenados.
     *
     * @return ResponseEntity con la lista de Pokemon y estado 200 (OK)
     */
    @GetMapping("/listarTodos")
    public ResponseEntity<List<Pokemon>> listarColeccion() {
        List <Pokemon> pokemons = pokemonService.buscarPokemons();
        return new ResponseEntity<>(pokemons,HttpStatus.OK);
    }


    /**
     * Obtiene el Adestrador asociado a un Pokémon dado su id.
     *
     * @param id identificador del Pokémon
     * @return ResponseEntity con el Adestrador y estado 200, o 404 si no existe
     */
    @GetMapping("/getAdestradorDePokemon/{id}")
    public ResponseEntity<Adestrador> actualizarGrupo(@PathVariable String id) {
        // Buscar el adestrador a través del servicio
        Adestrador p = pokemonService.buscarAdestradorDePokemon(id);

        // Si no existe, devolver 404 Not Found
        if (p == null) {
            return ResponseEntity.notFound().build();
        }
        // Devolver el adestrador encontrado con 200 OK
        return ResponseEntity.ok(p);
    }

}
