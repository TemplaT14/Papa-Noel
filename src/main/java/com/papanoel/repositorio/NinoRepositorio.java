package com.papanoel.repositorio;

import com.papanoel.entidad.Nino;
import jakarta.persistence.EntityManager;

/**
 * Clase REPOSITORIO (Data Access Object - DAO)
 */

public class NinoRepositorio {
    private final EntityManager em;

    public NinoRepositorio(EntityManager em) {
        this.em = em;
    }

    /*---------------------------------------------Guardar--------------------------------------------------------*/
    public void guardar(Nino nino) {
        if (nino.getId() == null) {
            em.persist(nino);
        } else {
            em.merge(nino);
        }
    }

    /*---------------------------------------------Buscar Por Nombre--------------------------------------------------------*/
    public Nino buscarPorNombreCompleto(String nombre, String apellidos) {
        try {
            return em.createQuery("SELECT n FROM Nino n WHERE n.nombre = :nom AND n.apellidos = :ape", Nino.class)
                    .setParameter("nom", nombre)
                    .setParameter("ape", apellidos)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

}