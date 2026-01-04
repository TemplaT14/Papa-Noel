package com.papanoel.servicio;

import com.papanoel.dto.ResumenDTO;
import com.papanoel.entidad.*;
import com.papanoel.repositorio.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * LOGICA DE NEGOCIO
 * Recibe ordenes del controlador, abre la conexion y la transaccion. Coordina a
 * los repositorios
 */
public class NinoServicio {
    private final EntityManagerFactory emf;

    public NinoServicio(EntityManagerFactory emf) {
        this.emf = emf;
    }

    /*--------------------------------------------------ALTA NIÑO---------------------------------------------*/
    public void registrarNinoYCarta(String nombre, String apellidos, String direccion, String ciudad,
            Map<String, Integer> mapaRegalos) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            // Comprobar que el niño no existe
            NinoRepositorio ninoRepoLectura = new NinoRepositorio(em);
            Nino existente = ninoRepoLectura.buscarPorNombreCompleto(nombre, apellidos);

            if (existente != null) {
                throw new IllegalArgumentException(
                        "Error: El niño " + nombre + " " + apellidos + " ya ha enviado su carta");
            }

            tx.begin();
            // Repositorios
            NinoRepositorio ninoRepo = new NinoRepositorio(em);
            RegaloRepositorio regaloRepo = new RegaloRepositorio(em);
            AsistenteRepositorio asistenteRepo = new AsistenteRepositorio(em);

            // crear niño
            Nino nino = new Nino(nombre, apellidos, direccion, ciudad);

            // crear Carta
            Carta carta = new Carta(nino);
            nino.asignarCarta(carta);

            // asistente regalos
            List<Asistente> asistentes = asistenteRepo.buscarTodos();
            // Aleatoria
            int randomNum = (int) (Math.random() * asistentes.size());
            carta.setAsistente(asistentes.get(randomNum));

            // fecha aleatoria
            carta.setFechaEntrega(fechaMagica());

            // Procesar regalos
            for (Map.Entry<String, Integer> entrada : mapaRegalos.entrySet()) {
                // buscar regalo en la base de datos
                Regalo regalo = regaloRepo.buscarPorReferencia(entrada.getKey());
                if (regalo == null)
                    throw new IllegalArgumentException("Regalo no existe: " + entrada.getKey());
                // Crear linea y añadir carta
                LineaCarta linea = new LineaCarta(entrada.getValue(), regalo);
                carta.agregarLinea(linea);
            }
            // Guardar
            ninoRepo.guardar(nino);
            tx.commit();

            // Imprimimos la fecha generada para que el usuario la vea por consola
            System.out.println("Fecha de entrega magica asignada: "
                    + carta.getFechaEntrega().toString().replace("T", " "));

        } catch (Exception e) {
            if (tx.isActive())
                tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /*--------------------------------------------------Imforme completo DTO---------------------------------------------*/
    public List<ResumenDTO> listaDTO() {
        EntityManager em = emf.createEntityManager();
        try {
            // Meter en una lista las cartas
            List<Carta> cartas = new CartaRepositorio(em).buscarTodos();
            List<ResumenDTO> informe = new ArrayList<>();

            // Recorer cartas
            for (Carta c : cartas) {
                String nombreNino = c.getNino().getNombre();
                String nombreAsistente;
                // Nombre Asistente
                if (c.getAsistente() != null) {
                    nombreAsistente = c.getAsistente().getNombre();
                } else {
                    nombreAsistente = "---";
                }
                // Regalos
                int totalCantidad = 0;
                String descripciones = "";

                for (LineaCarta linea : c.getLineas()) {
                    totalCantidad += linea.getUnidades();
                    descripciones = descripciones + linea.getRegalo().getDescripcion() + ", ";
                }
                // Crear DTO
                informe.add(new ResumenDTO(nombreNino, descripciones, totalCantidad, nombreAsistente));
            }
            return informe;
        } finally {
            em.close();
        }
    }

    /*-------------------------------- Listar Cartas------------------------------------------------------------------*/
    public List<Carta> listarCartas() {
        EntityManager em = emf.createEntityManager();
        try {
            return new CartaRepositorio(em).buscarTodos();
        } finally {
            em.close();
        }
    }

    /*-------------------------------- Fecha magica------------------------------------------------------------------*/
    private LocalDateTime fechaMagica() {
        int dia = 24 + (int) (Math.random() * 2);
        int hora;
        int minutos = (int) (Math.random() * 60);
        if (dia == 24) {
            hora = 23;
        } else {
            hora = (int) (Math.random() * 24);
        }
        return LocalDateTime.of(2025, 12, dia, hora, minutos);
    }

}