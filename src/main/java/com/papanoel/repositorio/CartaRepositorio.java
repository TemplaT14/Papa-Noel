package com.papanoel.repositorio;

import com.papanoel.entidad.Carta;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Clase REPOSITORIO (Data Access Object - DAO)
 */

public class CartaRepositorio {
    private EntityManager em;

    public CartaRepositorio(EntityManager em) {
        this.em = em;
    }

    /*---------------------------------------------Guardar--------------------------------------------------------*/
    public void guardar(Carta carta) {
        if (carta.getId() == null) {
            // INSERT INTO
            em.persist(carta);
        } else {
            // UPDATE
            em.merge(carta);
        }
    }

    /*---------------------------------------------Buscar todos--------------------------------------------------------*/
    public List<Carta> buscarTodos() {
        return em.createQuery("SELECT c FROM Carta c ORDER BY c.id ASC", Carta.class).getResultList();
    }

    /*---------------------------------------------Buscar Asistente--------------------------------------------------------*/
    public List<Carta> buscarPorAsistente(Integer idAsistente) {
        return em.createQuery("SELECT c FROM Carta c WHERE c.asistente.id = :id", Carta.class)
                .setParameter("id", idAsistente)
                .getResultList();
    }
}