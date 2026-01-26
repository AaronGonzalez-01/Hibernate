package com.example.dao;

import com.example.models.Equipo;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EquipoDAO {

    /**
     * Obtiener equipo por ID
     */
    public Equipo obtenerPorId(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Equipo.class, id);
        } finally {
            session.close();
        }
    }

    /**
     * Lista TODOS los equipos
     */
    public List<Equipo> obtenerTodos() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Equipo> query = session.createQuery("FROM Equipo", Equipo.class);
            return query.list();
        } finally {
            session.close();
        }
    }

    /**
     * Crea nuevo equipo con validación
     */
    public void crear(Equipo equipo) {
        validarEquipo(equipo);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(equipo);
            tx.commit();
            System.out.println("CREADO: " + equipo);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error creando equipo: " + e.getMessage(), e);
        } finally {
            session.close();
        }
    }

    /**
     * Actualiza equipo existente
     */
    public void actualizar(Equipo equipo) {
        if (equipo.getId() == null) {
            throw new IllegalArgumentException("ID requerido para actualizar");
        }
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.merge(equipo);
            tx.commit();
            System.out.println("ACTUALIZADO: " + equipo);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error actualizando: " + e.getMessage(), e);
        } finally {
            session.close();
        }
    }

    /**
     * Elimina equipo por ID
     */
    public void eliminar(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Equipo equipo = session.get(Equipo.class, id);
            if (equipo != null) {
                session.remove(equipo);
                System.out.println("ELIMINADO equipo ID: " + id);
            } else {
                System.out.println("Equipo ID " + id + " no encontrado");
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error eliminando: " + e.getMessage(), e);
        } finally {
            session.close();
        }
    }

    private void validarEquipo(Equipo equipo) {
        if (equipo.getNombre() == null || equipo.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre del equipo requerido");
        }
    }
}

