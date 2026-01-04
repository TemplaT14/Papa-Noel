package com.papanoel.app;

import com.papanoel.controlador.AppControlador;
import com.papanoel.controlador.AsistenteControlador;
import com.papanoel.controlador.NinoControlador;
import com.papanoel.controlador.RegaloControlador;
import com.papanoel.servicio.AsistenteServicio;
import com.papanoel.servicio.NinoServicio;
import com.papanoel.servicio.RegaloServicio;
import com.papanoel.util.CargaDatos;
import com.papanoel.vista.MenuVista;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Clase principal que inicia la aplicacion.
 */
public class AppMain {

    public static void main(String[] args) {

        EntityManagerFactory emf = null;

        try {
            emf = Persistence.createEntityManagerFactory("PapaNoelPU");
            CargaDatos.cargarDatosIniciales(emf);

            //Servicio
            AsistenteServicio as = new AsistenteServicio(emf);
            RegaloServicio rs = new RegaloServicio(emf);
            NinoServicio ns = new NinoServicio(emf);

            //Vista
            MenuVista vista = new MenuVista();

            // Controladores
            AsistenteControlador asistenteCtrl = new AsistenteControlador(as, vista);
            RegaloControlador regaloCtrl = new RegaloControlador(rs, vista);
            NinoControlador ninoCtrl = new NinoControlador(ns, rs, vista);
            AppControlador app = new AppControlador(vista, asistenteCtrl, regaloCtrl, ninoCtrl);

            //Iniciar APP
            app.iniciar();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (emf != null) emf.close();
        }
    }
}