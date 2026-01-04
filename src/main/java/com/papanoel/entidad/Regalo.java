package com.papanoel.entidad;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "REGALO")
public class Regalo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "referencia", nullable = false, length = 50, unique = true)
    private String referencia;

    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    @Column(name = "edad_minima", nullable = false)
    private Integer edadMinima;

    public Regalo() {
    }

    public Regalo(String referencia, String descripcion, Integer edadMinima) {
        this.referencia = referencia;
        this.descripcion = descripcion;
        this.edadMinima = edadMinima;
    }

    /*---------------------------------Getters y Setters-----------------------------------------------------*/
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getEdadMinima() {
        return edadMinima;
    }

    public void setEdadMinima(Integer edadMinima) {
        this.edadMinima = edadMinima;
    }

    @Override
    public String toString() {
        return String.format("| %-5d | %-10s | %-30s | %-4d |",
                id,
                referencia,
                descripcion,
                edadMinima);
    }
}