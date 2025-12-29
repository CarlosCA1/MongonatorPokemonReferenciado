package org.example.service;

import org.example.model.Adestrador;
import org.example.repository.AdestradorRepository;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * Servicio para operaciones relacionadas con Adestrador.
 * Envuelve el repositorio para mantener la lógica de negocio.
 */
@Service
public class AdestradorService {

    private final AdestradorRepository adestradorRepo;

    /**
     * Constructor inyectado por Spring.
     *
     * @param adestradorRepo repositorio de adestradores
     */
    public AdestradorService(AdestradorRepository adestradorRepo) {
        this.adestradorRepo = adestradorRepo;
    }

    /**
     * Guarda un nuevo adestrador en la base de datos.
     *
     * @param a instancia de Adestrador a guardar
     */
    public void crearAdestrador(Adestrador a) {
        adestradorRepo.save(a);
    }

    /**
     * Busca un adestrador por su id.
     *
     * @param id id del adestrador
     * @return Adestrador o null si no existe
     */
    public Adestrador buscarAdestrador(String id) {
        return adestradorRepo.findById(id).orElse(null);
    }

    /**
     * Devuelve la lista de todos los adestradores.
     *
     * @return lista de Adestrador
     */
    public List<Adestrador> buscarAdestradores() {
        return adestradorRepo.findAll();
    }
}