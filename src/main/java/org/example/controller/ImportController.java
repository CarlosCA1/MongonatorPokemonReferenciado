package org.example.controller;

import org.example.service.ImportJsonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para endpoints de importación desde JSON hacia MongoDB.
 */
@RestController
@RequestMapping("/mongodb/import")
public class ImportController {

    private final ImportJsonService importService;

    public ImportController(ImportJsonService importService) {
        this.importService = importService;
    }

    /**
     * Endpoint para importar adestradores desde `data/adestradores.json`.
     *
     * @return mensaje de resultado
     * @throws Exception si falla la importación
     */
    @PostMapping("/adestradores")
    public ResponseEntity<String> importarAdestradores() throws Exception {
        importService.importarAdestradores("data/adestradores.json");
        return ResponseEntity.ok("Adestradores importados correctamente");
    }

    /**
     * Endpoint para importar pokemons desde `data/pokemons.json`.
     *
     * @return mensaje de resultado
     * @throws Exception si falla la importación
     */
    @PostMapping("/pokemons")
    public ResponseEntity<String> importarPokemons() throws Exception {
        importService.importarPokemons("data/pokemons.json");
        return ResponseEntity.ok("Pokemons importados correctamente");
    }
}
