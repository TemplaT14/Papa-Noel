package com.papanoel.entidad;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "CARTA")
public class Carta implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fecha_entrega")
    private LocalDateTime fechaEntrega;

    // Relacion 1:1 con Niño
    @OneToOne(optional = false)
    @JoinColumn(name = "id_nino", unique = true, nullable = false)
    private Nino nino;

    // Relacion N:1 con Asistente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_asistente")
    private Asistente asistente;

    // Relacion 1:N con Lineas de Carta
    @OneToMany(mappedBy = "carta", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<LineaCarta> lineas = new ArrayList<>();

    public Carta() {
    }

    public Carta(Nino nino) {
        this.nino = nino;
    }

    // Metodos para gestionar la lista
    public void agregarLinea(LineaCarta linea) {
        lineas.add(linea);
        linea.setCarta(this);
    }

    public void eliminarLinea(LineaCarta linea) {
        lineas.remove(linea);
        linea.setCarta(null);
    }

    /*---------------------------------------------- Getters y Setters-------------------------------------------*/
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDateTime fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public Nino getNino() {
        return nino;
    }

    public void setNino(Nino nino) {
        this.nino = nino;
    }

    public Asistente getAsistente() {
        return asistente;
    }

    public void setAsistente(Asistente asistente) {
        this.asistente = asistente;
    }

    public List<LineaCarta> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaCarta> lineas) {
        this.lineas = lineas;
    }

    @Override
    public String toString() {
        return String.format("Carta ID: %d | Entrega: %s",
                id,
                fechaEntrega);
    }
}