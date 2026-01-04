package com.papanoel.controlador;

import com.papanoel.servicio.AsistenteServicio;
import com.papanoel.vista.MenuVista;

/***
 * Recibe peticiones (AppControlador) y las delega
 * al Servicio correspondiente.
 */
public class AsistenteControlador {

    private final AsistenteServicio servicio;
    private final MenuVista vista;

    public AsistenteControlador(AsistenteServicio servicio, MenuVista vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    /*------------------------------------------------ALTA ASISTENTE --------------------------------------------*/
    public void altaAsistente() {
        try {
            vista.mostrarCabecera("ALTA DE ASISTENTE");

            // Mostrar ID de los asistentes
            vista.mostrarAsistentes(servicio.listarAsistentes());

            String nombre = vista.pedirElfo("Nombre del asistente (sin 'Elfo')");

            servicio.crearAsistente(nombre);
            vista.mostrarMensaje("Asistente dado de alta");

        } catch (Exception e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /*------------------------------------------------BAJA ASISTENTE-------------------------------------------*/

    public void bajaAsistente(boolean avanzado) {
        try {
            String titulo = "BAJA DE ASISTENTE";
            vista.mostrarCabecera(titulo);

            // Mostrar ID de los asistentes
            vista.mostrarAsistentes(servicio.listarAsistentes());

            // Pedir id
            int id = vista.pedirInt("ID del asistente");

            // logica
            if (avanzado) {
                servicio.borrarAsistenteAvanzado(id);
                vista.mostrarMensaje("Asistente borrado cartas reasignadas");
            } else {
                servicio.borrarAsistenteBasico(id);
                vista.mostrarMensaje("Asistente borrado");
            }

        } catch (Exception e) {
            vista.mostrarError("ERROR: No se pudo dar de baja al asistente: " + e.getMessage());
        }
    }

}