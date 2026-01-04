package com.papanoel.servicio;

import com.papanoel.entidad.Regalo;
import com.papanoel.repositorio.RegaloRepositorio;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.util.List;

/**
 * LOGICA DE NEGOCIO
 * Recibe ordenes del controlador, abre la conexion y la transaccion. Coordina a los repositorios
 */
public class RegaloServicio {
    private final EntityManagerFactory emf;

    public RegaloServicio(EntityManagerFactory emf) {
        this.emf = emf;
    }

    /*--------------------------------------------------Crear Regalo---------------------------------------------*/
    public void crearRegalo(String referencia, String descripcion, int edadMinima) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            //Comprobar que no existe la referecia
            RegaloRepositorio repoValidacion = new RegaloRepositorio(em);
            Regalo existe = repoValidacion.buscarPorReferencia(referencia);

            if (existe != null) {
                throw new IllegalArgumentException("Error: Ya existe un regalo con la referencia " + referencia);
            }

            tx.begin();
            //Guardar regalo
            new RegaloRepositorio(em).guardar(new Regalo(referencia, descripcion, edadMinima));
            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /*--------------------------------------------------Modificar Regalo---------------------------------------------*/
    public void modificarRegalo(String referencia, String nuevaDesc, Integer nuevaEdad) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            //Buscar regalo
            RegaloRepositorio repo = new RegaloRepositorio(em);
            Regalo regalo = repo.buscarPorReferencia(referencia);
            //Validar regalo
            if (regalo == null) {
                throw new IllegalArgumentException("Regalo no encontrado: " + referencia);
            }
            //Escribir solo si no esta vacio
            if (nuevaDesc != null && !nuevaDesc.isEmpty()) {
                regalo.setDescripcion(nuevaDesc);
            }
            //Edad
            if (nuevaEdad != null) {
                regalo.setEdadMinima(nuevaEdad);
            }
            //Guardar regalo
            repo.guardar(regalo);
            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    /*--------------------------------------------------Listar Regalo---------------------------------------------*/
    public List<Regalo> listarRegalos() {
        EntityManager em = emf.createEntityManager();
        try {
            return new RegaloRepositorio(em).buscarTodos();
        } finally {
            em.close();
        }
    }

    /*--------------------------------------------------Regalos no pedidos---------------------------------------------*/
    public List<Regalo> listarNoPedidos() {
        EntityManager em = emf.createEntityManager();
        try {
            return new RegaloRepositorio(em).buscarNoPedidos();
        } finally {
            em.close();
        }
    }

    /*--------------------------------------------------Listar por ciudad---------------------------------------------*/
    public List<Regalo> listarPorCiudad(String ciudad) {
        EntityManager em = emf.createEntityManager();
        try {
            return new RegaloRepositorio(em).buscarPorCiudad(ciudad);
        } finally {
            em.close();
        }
    }

    /*--------------------------------------------------Listar por Descripcion---------------------------------------------*/
    public List<Regalo> buscarPorDescripcion(String texto) {
        EntityManager em = emf.createEntityManager();
        try {
            if (texto == null || texto.trim().length()<3){
                throw new IllegalArgumentException("Debes introducir 3 letras");
            }
            return new RegaloRepositorio(em).buscarPorTexto(texto);
        } finally {
            em.close();
        }
    }
}