package com.papanoel.util;

import com.papanoel.entidad.*; // Importamos todas las entidades
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDateTime;

/***
 * Esta clase crea los datos ficticios para poder hacer testing
 */

public class CargaDatos {

    public static void cargarDatosIniciales(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            // Contamos cuantos regalos hay
            Long count = em.createQuery("SELECT COUNT(r) FROM Regalo r", Long.class).getSingleResult();
            // Si hay 0  cargamos datos
            if (count == 0) {
                System.out.println("Cargando datos de prueba...");
                tx.begin();

                // asistentes
                Asistente elfo1 = new Asistente("Elfo Pi");
                Asistente elfo2 = new Asistente("Elfo Bi");
                Asistente elfo3 = new Asistente("Elfo Ti");
                Asistente elfo4 = new Asistente("Elfo Si");
                Asistente elfo5 = new Asistente("Elfo Di");

                em.persist(elfo1);
                em.persist(elfo2);
                em.persist(elfo3);
                em.persist(elfo4);
                em.persist(elfo5);

                // regalos
                Regalo r1 = new Regalo("JUG-01", "Bicicleta Roja", 5);
                Regalo r2 = new Regalo("JUG-02", "Consola Videojuegos", 10);
                Regalo r3 = new Regalo("JUG-03", "Muñeca de Trapo", 2);
                Regalo r4 = new Regalo("JUG-04", "Juego de Mesa", 7);
                Regalo r5 = new Regalo("JUG-05", "Patinete Electrico", 12);
                Regalo r6 = new Regalo("JUG-06", "Balon de Futbol", 6);
                Regalo r7 = new Regalo("JUG-07", "Set de Construccion", 8);
                Regalo r8 = new Regalo("JUG-08", "Pelota de Basquet", 8);
                Regalo r9 = new Regalo("JUG-09", "Palas de Playa", 8);

                em.persist(r1);
                em.persist(r2);
                em.persist(r3);
                em.persist(r4);
                em.persist(r5);
                em.persist(r6);
                em.persist(r7);
                em.persist(r8);
                em.persist(r9);

                // niño 1
                Nino nino1 = new Nino("Juanito", "Perez", "Calle Pez 1", "Madrid");
                // Creamos su carta
                Carta carta1 = new Carta(nino1);
                nino1.asignarCarta(carta1);
                // Asignamos datos de la carta
                carta1.setAsistente(elfo1);
                carta1.setFechaEntrega(LocalDateTime.of(2025, 12, 24, 23, 00));
                // Lineas
                LineaCarta linea1 = new LineaCarta(1, r1);
                carta1.agregarLinea(linea1);
                LineaCarta linea2 = new LineaCarta(2, r6);
                carta1.agregarLinea(linea2);
                // guardar
                em.persist(nino1);


                //niño 2
                Nino nino2 = new Nino("Ana", "García", "Av. Libertad 20", "Barcelona");
                // Creamos carta
                Carta carta2 = new Carta(nino2);
                nino2.asignarCarta(carta2);
                // Asignamos datos de la carta
                carta2.setAsistente(elfo2);
                carta2.setFechaEntrega(LocalDateTime.of(2025, 12, 24, 23, 30));
                // Lineas
                LineaCarta linea3 = new LineaCarta(1, r3);
                carta2.agregarLinea(linea3);
                LineaCarta linea4 = new LineaCarta(1, r4);
                carta2.agregarLinea(linea4);
                // guardar
                em.persist(nino2);


                // niño 3
                Nino nino3 = new Nino("Luis", "Lopez", "Plaza Mayor 5", "Valencia");
                // Creamos carta
                Carta carta3 = new Carta(nino3);
                nino3.asignarCarta(carta3);
                // Asignamos datos de la carta
                carta3.setAsistente(elfo3);
                carta3.setFechaEntrega(LocalDateTime.of(2025, 12, 25, 00, 15));
                // Lineas
                LineaCarta linea5 = new LineaCarta(1, r2); //
                carta3.agregarLinea(linea5);
                // guardar
                em.persist(nino3);


                // niño 4
                Nino nino4 = new Nino("Sofia", "Ruiz", "Gran Via 33", "Valencia");
                // Creamos carta
                Carta carta4 = new Carta(nino4);
                nino4.asignarCarta(carta4);
                // Asignamos datos de la carta
                carta4.setAsistente(elfo4);
                carta4.setFechaEntrega(LocalDateTime.of(2025, 12, 24, 23, 45));
                // Lineas
                LineaCarta linea6 = new LineaCarta(1, r5);
                carta4.agregarLinea(linea6);
                LineaCarta linea7 = new LineaCarta(3, r7);
                carta4.agregarLinea(linea7);
                // guardar
                em.persist(nino4);

                tx.commit();
                System.out.println("Datos cargados correctamente");
            }
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}