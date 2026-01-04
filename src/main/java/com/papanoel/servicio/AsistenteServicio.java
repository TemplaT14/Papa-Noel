package com.papanoel.servicio;

import com.papanoel.entidad.Asistente;
import com.papanoel.entidad.Carta;
import com.papanoel.repositorio.AsistenteRepositorio;
import com.papanoel.repositorio.CartaRepositorio;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * LOGICA DE NEGOCIO
 * Recibe ordenes del controlador, abre la conexion y la transaccion. Coordina a los repositorios
 */
public class AsistenteServicio {
    private final EntityManagerFactory emf;

    public AsistenteServicio(EntityManagerFactory emf) {
        this.emf = emf;
    }

    /*--------------------------------------------------ALTA ASISTENTE---------------------------------------------*/
    public void crearAsistente(String nombre) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            //Validar nombre
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre no puede estar vacio");
            }

            // Llamar al repositorio y guardar
            new AsistenteRepositorio(em).guardar(new Asistente(nombre));
            tx.commit();

        } catch (Exception e) {
            // Si falla deshacemos
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /*------------------------------------------------LISTAR ASISTENTES------------------------------------------*/
    public List<Asistente> listarAsistentes() {
        EntityManager em = emf.createEntityManager();
        try {
            return new AsistenteRepositorio(em).buscarTodos();
        } finally {
            em.close();
        }
    }

    /*------------------------------------------------BAJA BASICA------------------------------------------------*/
    public void borrarAsistenteBasico(Integer idAsistente) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            AsistenteRepositorio repo = new AsistenteRepositorio(em);
            CartaRepositorio cartaRepo = new CartaRepositorio(em);

            //Buscar asistente por id
            Asistente asistente = repo.buscarPorId(idAsistente);
            if (asistente == null) throw new IllegalArgumentException("Asistente no encontrado");

            //Logica principal
            // Buscar cartas
            List<Carta> cartas = cartaRepo.buscarPorAsistente(asistente.getId());
            //Borrar elfo de las cartas
            for (Carta c : cartas) {
                c.setAsistente(null);
                cartaRepo.guardar(c);
            }
            //borrar
            repo.eliminar(asistente);

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /*------------------------------------------------BAJA AVANZADA----------------------------------------------*/
    public void borrarAsistenteAvanzado(Integer idAsistente) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            AsistenteRepositorio repo = new AsistenteRepositorio(em);
            CartaRepositorio cartaRepo = new CartaRepositorio(em);

            //Buscar asistente por id
            Asistente asistenteABorrar = repo.buscarPorId(idAsistente);
            if (asistenteABorrar == null) throw new IllegalArgumentException("Asistente no encontrado");

            //Logica principal
            //Buscamos sustituto
            Asistente sustituto = repo.buscarSiguienteSustituto(idAsistente);

            //Reasignar asistente
            List<Carta> cartas = cartaRepo.buscarPorAsistente(asistenteABorrar.getId());
            for (Carta c : cartas) {
                c.setAsistente(sustituto);
                cartaRepo.guardar(c);
            }
            //Borrae al asistente viejo
            repo.eliminar(asistenteABorrar);
            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}