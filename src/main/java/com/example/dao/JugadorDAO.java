package com.example.dao;

import com.example.models.Jugador;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class JugadorDAO {
    /**
     * Obtiene jugador por ID
     */
    public Jugador obtenerPorId(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Jugador.class, id);
        } finally {
            session.close();
        }
    }

    /**
     * Lista todos los jugadores
     */
    public List<Jugador> obtenerTodos() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Jugador> query = session.createQuery("FROM Jugador", Jugador.class);
            return query.list();
        } finally {
            session.close();
        }
    }

    /**
     * Crea jugador con validaciones
     */
    public void crear(Jugador jugador) {
        validarJugador(jugador);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(jugador);
            tx.commit();
            System.out.println("CREADO: " + jugador);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Error creando jugador: " + e.getMessage(), e);
        } finally {
            session.close();
        }
    }

    private void validarJugador(Jugador jugador) {
        if (jugador.getNombre() == null || jugador.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre requerido");
        }
        if (jugador.getEdad() == null || jugador.getEdad() <= 0 || jugador.getEdad() > 50) {
            throw new IllegalArgumentException("Edad entre 1-50");
        }
        if (jugador.getSalario() == null || jugador.getSalario() < 0) {
            throw new IllegalArgumentException("Salario >= 0");
        }
    }

    // actualizar y eliminar = copia de EquipoDAO
}

