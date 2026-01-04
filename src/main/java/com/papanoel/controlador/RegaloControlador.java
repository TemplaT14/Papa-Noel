package com.papanoel.controlador;

import com.papanoel.entidad.Regalo;
import com.papanoel.servicio.RegaloServicio;
import com.papanoel.vista.MenuVista;

import java.util.List;

/***
 * Recibe peticiones (AppControlador) y las delega
 * al Servicio correspondiente.
 */
public class RegaloControlador {

    private final RegaloServicio regaloServicio;
    private final MenuVista vista;

    public RegaloControlador(RegaloServicio servicio, MenuVista vista) {
        this.regaloServicio = servicio;
        this.vista = vista;
    }

    /*------------------------------------------------ALTA REGALO----------------------------------------------*/
    public void altaRegalo() {
        try {
            vista.mostrarCabecera("ALTA DE NUEVO REGALO");
            // Mostrar catalogo para saber q regalos hay
            List<Regalo> catalogo = regaloServicio.listarRegalos();
            vista.mostrarRegalos(catalogo);
            // pedir datos
            String ref = vista.pedirRef("Referencia (sin JUG-) (0 para cancelar)");
            if (ref.equals("0"))
                return;
            String desc = vista.pedirString("Descripcion");
            int edad = vista.pedirInt("Edad minima");
            // guardar
            regaloServicio.crearRegalo(ref, desc, edad);
            vista.mostrarMensaje("Regalo anadido al catalogo correctamente.");

        } catch (Exception e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /*-------------------------------------------MODIFICAR REGALO-----------------------------------*/
    // Aqui se me ha ido la pinza... xD
    public void modificarRegalo() {
        try {
            vista.mostrarCabecera("MODIFICACION DE REGALO");
            // Mostrar lista
            vista.mostrarRegalos(regaloServicio.listarRegalos());

            // impirmir
            String ref = vista.pedirRef("Escribe la Referencia del regalo a editar (0 para salir)");
            if (ref.equals("0"))
                return;
            vista.mostrarMensaje("¿Que dato quieres modificar?");
            vista.mostrarMensaje("1. Solo la descripcion");
            vista.mostrarMensaje("2. Solo la edad minima");
            vista.mostrarMensaje("3. Ambas cosas");
            vista.mostrarMensaje("4. Cancelar");

            int opcion = vista.pedirInt("Elige una opcion (1-4)");
            // Variables
            String nuevaDesc = null;
            Integer nuevaEdad = null;
            // Casos
            switch (opcion) {
                case 1: // Descripcion
                    nuevaDesc = vista.pedirString("Nueva descripcion");
                    break;
                case 2: // edad
                    nuevaEdad = vista.pedirInt("Nueva edad minima");
                    break;
                case 3: // Ambas
                    nuevaDesc = vista.pedirString("Nueva descripcion");
                    nuevaEdad = vista.pedirInt("Nueva edad minima");
                    break;
                case 4: // Cancelar
                    vista.mostrarMensaje("Operacion cancelada");
                    return;
                default:
                    vista.mostrarError("Opcion incorrecta");
                    return;
            }
            // Guardar
            regaloServicio.modificarRegalo(ref, nuevaDesc, nuevaEdad);
            vista.mostrarMensaje("Regalo actualizado correctamente");

        } catch (Exception e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /*---------------------------------------------LISTAR NO PEDIDOS------------------------------------------*/
    public void listarRegalosNoPedidos() {
        try {
            vista.mostrarCabecera("REGALOS QUE NADIE HA PEDIDO");
            vista.mostrarRegalos(regaloServicio.listarNoPedidos());
        } catch (Exception e) {
            vista.mostrarError("Error al listar: " + e.getMessage());
        }
    }

    /*------------------------------------------------LISTAR POR CIUDAD---------------------------------------*/
    public void listarRegalosPorCiudad() {
        try {
            vista.mostrarCabecera("BUSCAR REGALOS POR CIUDAD");
            // Datos
            String ciudad = vista.pedirString("Introduce la ciudad");
            vista.mostrarRegalos(regaloServicio.listarPorCiudad(ciudad));

        } catch (Exception e) {
            vista.mostrarError("Error al realizar la busqueda: " + e.getMessage());
        }
    }

    /*-------------------------------------------BUSCAR POR DESCRIPCION-------------------------------------*/
    public void buscarRegalosDesc() {
        try {
            vista.mostrarCabecera("BUSCAR REGALOS POR DESCRIPCION");
            String txt = vista.pedirString("Texto (min 3 letras)");

            vista.mostrarRegalos(regaloServicio.buscarPorDescripcion(txt));

        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        } catch (Exception e) {
            vista.mostrarError("Error:" + e.getMessage());
        }
    }

}