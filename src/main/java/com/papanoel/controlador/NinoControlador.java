package com.papanoel.controlador;

import com.papanoel.entidad.Carta;
import com.papanoel.entidad.Regalo;
import com.papanoel.servicio.NinoServicio;
import com.papanoel.servicio.RegaloServicio;
import com.papanoel.vista.MenuVista;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/***
 * Recibe peticiones (AppControlador) y las delega
 * al Servicio correspondiente.
 */
public class NinoControlador {
    private final NinoServicio ninoServicio;
    private final RegaloServicio regaloServicio;
    private final MenuVista vista;

    public NinoControlador(NinoServicio ninoServicio, RegaloServicio regaloServicio, MenuVista vista) {
        this.ninoServicio = ninoServicio;
        this.regaloServicio = regaloServicio;
        this.vista = vista;
    }

    /*------------------------------------------------ALTA NINO--------------------------------------------*/
    public void altaNino() {
        try {
            vista.mostrarCabecera("NUEVO NIÑO");
            // datos del niño
            String nombre = vista.pedirString("Nombre del niño");
            String apellidos = vista.pedirString("Apellidos");
            String direccion = vista.pedirString("Direccion");
            String ciudad = vista.pedirString("Ciudad");

            // Mostrar regalos
            vista.mostrarMensaje("\n--- JUGUETES DISPONIBLES ---");
            List<Regalo> catalogo = regaloServicio.listarRegalos();
            vista.mostrarRegalos(catalogo);

            // Llenar carta
            Map<String, Integer> cesta = new HashMap<>();
            boolean seguir = true;

            while (seguir) {
                String ref = vista.pedirRef("\nEscribe la REFERENCIA (sin 'JUG-') (0 para salir)");
                if (ref.equals("0")) {
                    seguir = false;
                } else {
                    int cant = vista.pedirInt("Cuantos quieres?");
                    cesta.put(ref, cant);
                }
            }

            // guardar
            ninoServicio.registrarNinoYCarta(nombre, apellidos, direccion, ciudad, cesta);
            vista.mostrarMensaje("Carta registrada correctamente");

        } catch (Exception e) {
            vista.mostrarError("No se pudo registrar la carta: " + e.getMessage());
        }
    }

    /*------------------------------------------------Lista por Fecha--------------------------------------------*/
    public void listarNinosPorFecha() {
        try {
            vista.mostrarCabecera("LISTAR NIÑOS POR DIA Y HORA DE ENTREGA");

            // Pedir dia y hora
            int dia = vista.pedirInt("Introduce el dia (24 o 25)");
            int hora = vista.pedirInt("Introduce la hora (0-23)");

            List<Carta> todas = ninoServicio.listarCartas();

            List<Carta> filtradas = todas.stream()
                    .filter(c -> c.getFechaEntrega().getDayOfMonth() == dia)
                    .filter(c -> c.getFechaEntrega().getHour() == hora)
                    .collect(Collectors.toList());

            if (filtradas.isEmpty()) {
                vista.mostrarInfo("No hay entregas previstas para el dia " + dia + " a las " + hora + "h.");
            } else {
                vista.mostrarCartas(filtradas);
            }

        } catch (Exception e) {
            vista.mostrarError("Error al listar por hora: " + e.getMessage());
        }
    }

    /*-----------------------------------------------Lista completa------------------------------------------------*/
    public void listaCompleta() {
        try {
            vista.mostrarDTO(ninoServicio.listaDTO());

        } catch (Exception e) {
            vista.mostrarError("Error generando la lista: " + e.getMessage());
        }
    }
}