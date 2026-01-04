package com.papanoel.repositorio;

import com.papanoel.entidad.Asistente;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Clase REPOSITORIO (Data Access Object - DAO)
 */
public class AsistenteRepositorio {
    private final EntityManager em;

    public AsistenteRepositorio(EntityManager em) {
        this.em = em;
    }

    /*---------------------------------------------Guardar--------------------------------------------------------*/
    // @Override
    public void guardar(Asistente asistente) {
        if (asistente.getId() == null) {
            // INSERT INTO
            em.persist(asistente);
        } else {
            // Si tiene ID, UPDATE
            em.merge(asistente);
        }
    }

    /*---------------------------------------------Eliminar--------------------------------------------------------*/
    // @Override
    public void eliminar(Asistente asistente) {
        // DELETE FROM
        em.remove(asistente);
    }

    /*---------------------------------------------Buscar ID--------------------------------------------------------*/
    // @Override
    public Asistente buscarPorId(Integer id) {
        return em.find(Asistente.class, id);
    }

    /*---------------------------------------------Buscar TODOS--------------------------------------------------------*/
    // @Override
    public List<Asistente> buscarTodos() {
        return em.createQuery("SELECT a FROM Asistente a ORDER BY a.id ASC", Asistente.class).getResultList();
    }

    /*---------------------------------------------Buscar sustituto--------------------------------------------------------*/
    public Asistente buscarSiguienteSustituto(Integer idExcluido) {
        // <>"distinto de" y alfabeticamente
        List<Asistente> lista = em
                .createQuery("SELECT a FROM Asistente a WHERE a.id <> " + idExcluido + " ORDER BY a.nombre ASC",
                        Asistente.class)
                .setMaxResults(1) // primero de la lista
                .getResultList();

        // lista vacia = null o el q este en la lista
        return lista.isEmpty() ? null : lista.get(0);
    }

}