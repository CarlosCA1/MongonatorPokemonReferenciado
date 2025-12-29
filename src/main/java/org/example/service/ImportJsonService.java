package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Adestrador;
import org.example.model.Pokemon;
import org.example.repository.AdestradorRepository;
import org.example.repository.PokemonRepository;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

/**
 * Servicio para importar datos desde ficheros JSON hacia MongoDB.
 * Utiliza Jackson para deserializar listas de objetos.
 */
@Service
public class ImportJsonService {

    private final AdestradorRepository adestradorRepo;
    private final PokemonRepository pokemonRepo;
    private final ObjectMapper mapper = new ObjectMapper();

    public ImportJsonService(AdestradorRepository adestradorRepo,
                             PokemonRepository pokemonRepo) {
        this.adestradorRepo = adestradorRepo;
        this.pokemonRepo = pokemonRepo;
    }

    /**
     * Importa una lista de adestradores desde un fichero JSON.
     *
     * @param ruta ruta relativa o absoluta al fichero JSON
     * @throws Exception si falla la lectura o parseo
     */
    public void importarAdestradores(String ruta) throws Exception {
        List<Adestrador> lista = mapper.readValue(
                new File(ruta),
                new TypeReference<List<Adestrador>>() {}
        );
        adestradorRepo.saveAll(lista);
    }

    /**
     * Importa una lista de pokemons desde un fichero JSON.
     *
     * @param ruta ruta relativa o absoluta al fichero JSON
     * @throws Exception si falla la lectura o parseo
     */
    public void importarPokemons(String ruta) throws Exception {
        List<Pokemon> lista = mapper.readValue(
                new File(ruta),
                new TypeReference<List<Pokemon>>() {}
        );
        pokemonRepo.saveAll(lista);
    }
}
