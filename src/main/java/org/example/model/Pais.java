package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.util.List;

@Document(collection = "paises")
public class Pais {

    @Id
    private String id;

    private String nome;

    @Field("organizacion")
    private String organizacion; // democracia, monarquía parlamentaria, dictadura...

    private List<String> partidos;

    @Field("id_presidente")
    private String idPresidente;

    // Constructores
    public Pais() {}

    public Pais(String nome, String organizacion, List<String> partidos, String idPresidente) {
        this.nome = nome;
        this.organizacion = organizacion;
        this.partidos = partidos;
        this.idPresidente = idPresidente;
    }

    // Getters y Setters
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

    public String getOrganizacion() {
        return organizacion;
    }

    public void setOrganizacion(String organizacion) {
        this.organizacion = organizacion;
    }

    public List<String> getPartidos() {
        return partidos;
    }

    public void setPartidos(List<String> partidos) {
        this.partidos = partidos;
    }

    public String getIdPresidente() {
        return idPresidente;
    }

    public void setIdPresidente(String idPresidente) {
        this.idPresidente = idPresidente;
    }
}