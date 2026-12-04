package org.example.admongodbp2.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "pokemon")
public class Pokemon {

    @Id
    private String id;
    private String nombre;
    private List<String> tipo;
    private int nivel;
    private List<String> habilidades;
    private String trainerId;

    public Pokemon() {
    }

    public Pokemon(String nombre, List<String> tipo, int nivel, List<String> habilidades, String trainerId) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
        this.habilidades = habilidades;
        this.trainerId = trainerId;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public String getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }
}
