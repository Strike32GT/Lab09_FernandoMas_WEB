package com.example.lab09_tarea_fernandomas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "habitacion")
public class Habitacion {

    @Id
    @Field("_id")

    private Integer id;
    private String numero;
    private Tipo tipo;

    public enum Tipo{
        UCI,general,emergencia,ocupada
    }
    private Estado estado;

    public enum Estado{
        ocupada,disponible,mantenimiento
    }

    public Habitacion(Integer id, String numero, Tipo tipo, Estado estado) {
        this.id = id;
        this.numero = numero;
        this.tipo = tipo;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
