package org.example.controller;

import org.example.model.Adestrador;
import org.example.service.AdestradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para operaciones sobre la colección de Adestrador.
 * Expone endpoints bajo la ruta base definida en {@link #MAPPING}.
 *
 * Rutas:
 * - POST  /gardar       : Guarda un adestrador (payload JSON).
 * - GET   /listarTodos   : Devuelve todos los adestradores.
 */
@RestController
@RequestMapping(RestAdestrador.MAPPING)
public class RestAdestrador {

    /**
     * Ruta base del controlador.
     * Usada en la anotación @RequestMapping para mantenerla centralizada.
     */
    public static final String MAPPING = "/mongodb/adestrador";

    /**
     * Servicio que contiene la lógica para gestionar Adestrador.
     * Inyectado por Spring con @Autowired.
     */
    @Autowired
    private AdestradorService adestradorService;

    /**
     * Guarda (o actualiza) un Adestrador recibido en el cuerpo de la petición.
     *
     * @param adestrador objeto JSON deserializado a Adestrador
     * @return ResponseEntity con estado 200 (OK) si se guarda correctamente
     */
    @PostMapping("/gardar")
    public ResponseEntity<Adestrador> gardar(@RequestBody Adestrador adestrador) {
        // Delegar la creación/actualización al servicio
        adestradorService.crearAdestrador(adestrador);
        // Devolver solo el estado HTTP OK (sin cuerpo)
        return new ResponseEntity<>(HttpStatus.OK);
    }

    /**
     * Recupera la lista completa de Adestradores almacenados.
     *
     * @return ResponseEntity con la lista y estado 200 (OK)
     */
    @GetMapping("/listarTodos")
    public ResponseEntity<List<Adestrador>> listarColeccion() {
        // Obtener lista desde el servicio
        List <Adestrador> adestradores = adestradorService.buscarAdestradores();
        // Devolver la lista con HTTP 200
        return new ResponseEntity<>(adestradores,HttpStatus.OK);
    }



}
