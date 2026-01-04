package com.papanoel.entidad;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "ASISTENTE")
public class Asistente implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(name = "nombre", nullable = false, unique = true, length = 100)
    private String nombre;

    // Constructor
    public Asistente() {
    }

    public Asistente(String nombre) {
        this.nombre = nombre;
    }

    /*---------------------------------------------- Getters y Setters-------------------------------------------*/
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return String.format("| %-5d | %-40s |",
                id,
                nombre);
    }
}