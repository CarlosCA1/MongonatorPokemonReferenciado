package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

/**
 * Representa un Pokémon que mantiene una referencia con DBRef al documento Adestrador.
 * Se mapea a la colección "pokemons_objectid".
 */
@Document(collection = "pokemons_objectid")
public class PokemonObjectId {

    /**
     * Identificador del documento en MongoDB.
     */
    @Id
    private String id;

    private String nome;
    private List<String> tipo;
    private int nivel;
    private List<String> habilidades;

    /**
     * Referencia con ObjectId a la entidad Adestrador.
     */
    @DBRef
    private Adestrador adestrador;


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

    public Adestrador getAdestrador() {
        return adestrador;
    }

    public void setAdestrador(Adestrador adestrador) {
        this.adestrador = adestrador;
    }
}

