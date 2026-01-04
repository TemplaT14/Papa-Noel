package com.papanoel.dto;

/***
 * DTO (Data Transfer Object)
 */

public class ResumenDTO {
    private String nombreNino;
    private String descripcionRegalos;
    private int cantidadTotalRegalos;
    private String nombreAsistente;

    public ResumenDTO(String nombreNino, String descripcionRegalos, int cantidadTotalRegalos, String nombreAsistente) {
        this.nombreNino = nombreNino;
        this.descripcionRegalos = descripcionRegalos;
        this.cantidadTotalRegalos = cantidadTotalRegalos;
        this.nombreAsistente = nombreAsistente;
    }

    @Override
    public String toString() {
        return String.format("Nino: %-15s | Asistente: %-15s | Total: %-3d | Regalos: %s",
                nombreNino, nombreAsistente, cantidadTotalRegalos, descripcionRegalos);
    }
}