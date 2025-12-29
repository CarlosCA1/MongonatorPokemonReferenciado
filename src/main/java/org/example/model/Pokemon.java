package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

/**
 * Representa un Pokémon almacenado en la colección "pokemons".
 * Utiliza una referencia por id de adestrador (campo idAdestrador).
 */
@Document(collection = "pokemons")
public class Pokemon {

    /**
     * Identificador del documento en MongoDB.
     * Anotado con @Id para que Spring Data lo reconozca como la clave primaria.
     */
    @Id
    private String id;

    private String nome;
    private List<String> tipo;
    private int nivel;
    private List<String> habilidades;

    // Referencia normal
    private String idAdestrador;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<String> getTipo() {
        return tipo;
    }

    public void setTipo(List<String> tipo) {
        this.tipo = tipo;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public List<String> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(List<String> habilidades) {
        this.habilidades = habilidades;
    }

    public String getIdAdestrador() {
        return idAdestrador;
    }

    public void setIdAdestrador(String idAdestrador) {
        this.idAdestrador = idAdestrador;
    }
}
