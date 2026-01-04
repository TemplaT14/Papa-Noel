package com.papanoel.vista;

import com.papanoel.dto.ResumenDTO;
import com.papanoel.entidad.Asistente;
import com.papanoel.entidad.Carta;
import com.papanoel.entidad.Regalo;

import java.util.List;
import java.util.Scanner;

/**
 * Clase unica responsable de interactuar con el usuario.
 */
public class MenuVista {

    // Scanner
    private final Scanner scanner = new Scanner(System.in);

    /*------------------------------------------------MENU-----------------------------------------------------------*/
    public int mostrarMenuPrincipal() {
        System.out.println("\n===== GESTION LOGISTICA PAPA NOEL =====");
        System.out.println("1.  Alta niño");
        System.out.println("2.  Alta regalo");
        System.out.println("3.  Modificacion de regalo");
        System.out.println("4.  Alta asistente");
        System.out.println("5.  Baja asistente BASICO");
        System.out.println("6.  Listado de regalos NO pedidos");
        System.out.println("7.  Listado de regalos por ciudad");
        System.out.println("8.  Listado de ninos por fecha entrega");
        System.out.println("9.  Busqueda de regalos (descripcion)");
        System.out.println("10. Baja asistente AVANZADO");
        System.out.println("11. Listado completo (Informe DTO)");
        System.out.println("12. Salir");
        System.out.println("=======================================");
        return pedirInt("Selecciona una opcion");
    }

    /*-----------------------------------------------------------INFO----------------------------------------------------*/
    public void mostrarInfo(String mensaje) {
        System.out.println("INFO: " + mensaje);
    }

    /*-----------------------------------------------------------MENSAJE----------------------------------------------------*/
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    /*-----------------------------------------------------------CABECERA----------------------------------------------------*/
    public void mostrarCabecera(String titulo) {
        System.out.println("\n=== " + titulo.toUpperCase() + " ===");
    }

    /*-----------------------------------------------------------ERROR----------------------------------------------------*/
    public void mostrarError(String mensaje) {
        System.err.println("ERROR: " + mensaje);
    }

    /*-----------------------------------------------------------PEDIR STRING----------------------------------------------------*/
    public String pedirString(String mensaje) {
        System.out.print(mensaje + ": ");
        String entrada = scanner.nextLine().trim();
        while (entrada.isEmpty()) {
            mostrarError("El campo no puede estar vacio");
            System.out.print(mensaje + ": ");
            entrada = scanner.nextLine().trim();
        }
        return entrada;
    }

    /*-----------------------------------------------------------PEDIR REF----------------------------------------------------*/
    public String pedirRef(String mensaje) {
        String ref = "JUG-";
        System.out.print(mensaje + ": ");
        String entrada = scanner.nextLine().trim();

        while (!entrada.equals("0") && !entrada.matches("[0-9]{2}")) {
            mostrarError("Entrada incorrecta, solo dos numeros");
            System.out.print(mensaje + ": ");
            entrada = scanner.nextLine().trim();
        }
        if (entrada.equals("0"))
            return "0";
        return ref + entrada;
    }

    /*-----------------------------------------------------------PEDIR ELFO----------------------------------------------------*/
    public String pedirElfo(String mensaje) {
        String elfo = "Elfo ";
        System.out.print(mensaje + ": ");
        String entrada = scanner.nextLine().trim();
        while (entrada.isEmpty() || !entrada.matches("[A-Za-z]{2}")) {
            mostrarError("Entrada incorrecta, solo dos letras");
            System.out.print(mensaje + ": ");
            entrada = scanner.nextLine().trim();
        }
        return elfo + entrada;
    }

    /*-----------------------------------------------------------PEDIR INT----------------------------------------------------*/
    public int pedirInt(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                mostrarError("Por favor, introduce un numero valdo");
            }
        }
    }

    /*-----------------------------------------------------------MOSTRAR REGALOS----------------------------------------------*/
    public void mostrarRegalos(List<Regalo> regalos) {
        System.out.println("\n--- Catalogo de Regalos ---");
        if (regalos.isEmpty()) {
            mostrarInfo("No hay regalos registrados.");
        } else {
            // Cabecera de tabla integrada aqui
            System.out.println("______________________________________________________________");
            System.out.println("| ID    | REFERENCIA | DESCRIPCION                    | EDAD |");
            System.out.println("|-------|------------|--------------------------------|------|");

            for (Regalo r : regalos) {
                System.out.println(r.toString());
            }
            System.out.println("--------------------------------------------------------------");
        }
    }

    /*-----------------------------------------------------------MOSTRAR ASISTENTES-------------------------------------------*/
    public void mostrarAsistentes(List<Asistente> asistentes) {
        System.out.println("\n--- Equipo de Asistentes ---");
        if (asistentes.isEmpty()) {
            mostrarInfo("No hay asistentes contratados");
        } else {
            System.out.println("____________________________________________________");
            System.out.println("| ID    | NOMBRE DEL ASISTENTE                     |");
            System.out.println("|-------|------------------------------------------|");

            for (Asistente a : asistentes) {
                System.out.println(a.toString());
            }
            System.out.println("----------------------------------------------------");
        }
    }

    /*-----------------------------------------------------------MOSTRAR CARTAS-----------------------------------------------*/
    public void mostrarCartas(List<Carta> cartas) {
        System.out.println("\n--- Buzon de Cartas ---");
        if (cartas.isEmpty()) {
            mostrarInfo("El buzon esta vacio");
        } else {
            System.out.println(
                    "__________________________________________________________________________________________");
            System.out.println(
                    "| ID CARTA | ENTREGA             | NINO                                                  |");
            System.out.println(
                    "|----------|---------------------|-------------------------------------------------------|");

            for (Carta c : cartas) {
                System.out.printf("| %-8d | %-19s | %-53s |\n",
                        c.getId(),
                        c.getFechaEntrega().toString().replace("T", " "),
                        c.getNino().getNombre() + " " + c.getNino().getApellidos());
            }
            System.out.println(
                    "------------------------------------------------------------------------------------------");
        }
    }

    /*-----------------------------------------------------------MOSTRAR INFORME (DTO)----------------------------------------*/
    public void mostrarDTO(List<ResumenDTO> informe) {
        System.out
                .println(
                        "______________________________________________________________________________________________________________________");
        System.out
                .println(
                        " NIÑO                 | AISTENTE                   | TOTAL      | REGALOS                                   ");
        System.out
                .println(
                        "--------------------- |----------------------------|------------|-----------------------------------------------------");
        if (informe.isEmpty()) {
            mostrarInfo("No hay datos para generar el informe");
        } else {
            for (ResumenDTO linea : informe) {
                System.out.println(linea.toString());
            }
        }
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------------");
    }
}