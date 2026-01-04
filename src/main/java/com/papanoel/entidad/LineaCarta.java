package com.papanoel.entidad;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "LINEA_CARTA")
public class LineaCarta implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "unidades", nullable = false)
    private Integer unidades;

    // Relacion N:1 con Carta
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_carta", nullable = false)
    private Carta carta;

    // Relacion N:1 con Regalo
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_regalo", nullable = false)
    private Regalo regalo;

    public LineaCarta() {
    }

    public LineaCarta(Integer unidades, Regalo regalo) {
        this.unidades = unidades;
        this.regalo = regalo;
    }

    /*---------------------------------------------- Getters y Setters-------------------------------------------*/
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUnidades() { return unidades; }
    public void setUnidades(Integer unidades) { this.unidades = unidades; }

    public Carta getCarta() { return carta; }
    public void setCarta(Carta carta) { this.carta = carta; }

    public Regalo getRegalo() { return regalo; }
    public void setRegalo(Regalo regalo) { this.regalo = regalo; }

    @Override
    public String toString() {
        String nombreRegalo = (regalo != null) ? regalo.getDescripcion() : "Desconocido";
        return String.format("%d unds. de %s", unidades, nombreRegalo);
    }
}