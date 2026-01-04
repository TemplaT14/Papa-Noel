package com.papanoel.entidad;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "NINO")
public class Nino implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellidos", nullable = false)
    private String apellidos;

    @Column(name = "direccion", nullable = false)
    private String direccion;

    @Column(name = "ciudad", nullable = false)
    private String ciudad;

    // Relación 1:1 con Carta
    @OneToOne(mappedBy = "nino", cascade = CascadeType.ALL, orphanRemoval = true)
    private Carta carta;

    public Nino() {
    }

    public Nino(String nombre, String apellidos, String direccion, String ciudad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.ciudad = ciudad;
    }

    // Metodo asignar carta
    public void asignarCarta(Carta carta) {
        this.carta = carta;
        carta.setNino(this);
    }

    /*---------------------------------------------- Getters y Setters-------------------------------------------*/
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public Carta getCarta() { return carta; }
    public void setCarta(Carta carta) { this.carta = carta; }

    @Override
    public String toString() {

        return String.format("| %-5d | %-12s | %-15s | %-30s | %-15s |",
                id,
                nombre,
                apellidos,
                direccion,
                ciudad);
    }
}