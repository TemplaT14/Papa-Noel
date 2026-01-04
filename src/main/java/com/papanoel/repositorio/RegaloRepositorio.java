package com.papanoel.repositorio;

import com.papanoel.entidad.Regalo;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Clase REPOSITORIO (Data Access Object - DAO)
 */

public class RegaloRepositorio {
    private final EntityManager em;

    public RegaloRepositorio(EntityManager em) {
        this.em = em;
    }

    /*---------------------------------------------Guardar--------------------------------------------------------*/
    public void guardar(Regalo regalo) {
        if (regalo.getId() == null) {
            em.persist(regalo);
        } else {
            em.merge(regalo);
        }
    }

    /*---------------------------------------------Buscar por REF--------------------------------------------------------*/
    public Regalo buscarPorReferencia(String referencia) {
        List<Regalo> lista = em.createQuery("SELECT r FROM Regalo r WHERE r.referencia = :ref", Regalo.class)
                .setParameter("ref", referencia)
                .getResultList();

        // lista vacia = null o el q este en la lista
        return lista.isEmpty() ? null : lista.get(0);
    }

    /*---------------------------------------------Buscar por Descripcion--------------------------------------------------------*/
    public List<Regalo> buscarPorTexto(String texto) {
        return em.createQuery("SELECT r FROM Regalo r WHERE r.descripcion LIKE :texto", Regalo.class)
                .setParameter("texto", "%" + texto + "%")
                .getResultList();
    }

    /*---------------------------------------------Buscar Todos--------------------------------------------------------*/
    public List<Regalo> buscarTodos() {
        return em.createQuery("SELECT r FROM Regalo r ORDER BY r.id ASC", Regalo.class)
                .getResultList();
    }

    /*---------------------------------------------Regalos No Pedidos--------------------------------------------------------*/
    public List<Regalo> buscarNoPedidos() {
        return em.createQuery("SELECT r FROM Regalo r WHERE r.id NOT IN " +
                "(SELECT l.regalo.id FROM LineaCarta l)", Regalo.class)
                .getResultList();
    }

    /*---------------------------------------------Regalos por ciudad--------------------------------------------------------*/
    public List<Regalo> buscarPorCiudad(String ciudad) {
        return em.createQuery("SELECT DISTINCT l.regalo FROM LineaCarta l " +
                "JOIN l.carta c JOIN c.nino n " +
                "WHERE n.ciudad = :ciudad", Regalo.class)
                .setParameter("ciudad", ciudad)
                .getResultList();
    }

}