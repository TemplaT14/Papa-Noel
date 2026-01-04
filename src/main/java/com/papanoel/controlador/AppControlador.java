package com.papanoel.controlador;

import com.papanoel.vista.MenuVista;

/**
 * recibe las peticiones del usuario (Vista) y
 * delega las tareas a los controladores
 */

public class AppControlador {

    private final MenuVista vista;
    private final AsistenteControlador asistenteCtrl;
    private final RegaloControlador regaloCtrl;
    private final NinoControlador ninoCtrl;

    public AppControlador(MenuVista vista, AsistenteControlador ac, RegaloControlador rc, NinoControlador nc) {
        this.vista = vista;
        this.asistenteCtrl = ac;
        this.regaloCtrl = rc;
        this.ninoCtrl = nc;
    }

    // Metodos
    /*-----------------------------------------------------INICIAR----------------------------------------------------*/
    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenuPrincipal();
            try {
                switch (opcion) {
                    case 1 -> ninoCtrl.altaNino();
                    case 2 -> regaloCtrl.altaRegalo();
                    case 3 -> regaloCtrl.modificarRegalo();
                    case 4 -> asistenteCtrl.altaAsistente();
                    case 5 -> asistenteCtrl.bajaAsistente(false);
                    case 6 -> regaloCtrl.listarRegalosNoPedidos();
                    case 7 -> regaloCtrl.listarRegalosPorCiudad();
                    case 8 -> ninoCtrl.listarNinosPorFecha();
                    case 9 -> regaloCtrl.buscarRegalosDesc();
                    case 10 -> asistenteCtrl.bajaAsistente(true);
                    case 11 -> ninoCtrl.listaCompleta();
                    case 12 -> vista.mostrarMensaje("Cerrando sistema...");
                }
            } catch (Exception e) {
                vista.mostrarError("Ocurrio un error: " + e.getMessage());
                e.printStackTrace();
            }
        } while (opcion != 12);
    }
}