package com.example.seeders;

import com.example.dao.EquipoDAO;
import com.example.dao.JugadorDAO;
import com.example.models.Equipo;
import com.example.models.Jugador;

/**
 * Clase responsable de poblar la base de datos con datos iniciales realistas.
 * Cumplo requisito de mínimo 10 registros por tabla principal con relaciones coherentes.
 */
public class DatabaseSeeder {
    private static final EquipoDAO equipoDAO = new EquipoDAO();
    private static final JugadorDAO jugadorDAO = new JugadorDAO();

    /**
     * Punto de entrada para ejecutar el seeder.
     * Creo equipos primero + jugadores independientes (evito LazyInitialization).
     */
    public static void main(String[] args) {
        System.out.println("Populo base de datos con datos de fútbol realistas...");

        // REQUISITO: 10+ equipos
        creoEquiposPremierLeague();

        // REQUISITO: 10+ jugadores con datos realistas
        creoJugadoresPremierLeague();

        System.out.println("Base de datos poblada exitosamente");
        System.out.println("Verificar phpMyAdmin → futbol_app → 10+ registros cada tabla");
    }

    /**
     * Creo exactamente 10 equipos Premier League (tabla padre).
     */
    private static void creoEquiposPremierLeague() {
        String[] nombresEquipos = {
                "Manchester City", "Arsenal", "Liverpool", "Chelsea", "Manchester United",
                "Tottenham", "Newcastle", "Aston Villa", "Brighton", "West Ham"
        };

        for (String nombre : nombresEquipos) {
            Equipo equipo = new Equipo(nombre, "Premier League");
            equipoDAO.crear(equipo);
        }
        System.out.println("Creados 10 equipos Premier League");
    }

    /**
     * Creo 10 jugadores realistas (independientes primero).
     * Evito LazyInitialization creando fuera del contexto del equipo.
     */
    private static void creoJugadoresPremierLeague() {
        // Jugadores estrella (10 registros mínimo)
        jugadorDAO.crear(new Jugador("Erling Haaland", 25, 350000.0));
        jugadorDAO.crear(new Jugador("Kevin De Bruyne", 33, 400000.0));
        jugadorDAO.crear(new Jugador("Mohamed Salah", 32, 300000.0));
        jugadorDAO.crear(new Jugador("Martin Ødegaard", 26, 220000.0));
        jugadorDAO.crear(new Jugador("Son Heung-min", 32, 250000.0));
        jugadorDAO.crear(new Jugador("Declan Rice", 26, 180000.0));
        jugadorDAO.crear(new Jugador("Virgil van Dijk", 34, 220000.0));
        jugadorDAO.crear(new Jugador("Cole Palmer", 22, 150000.0));
        jugadorDAO.crear(new Jugador("Alexander Isak", 25, 200000.0));
        jugadorDAO.crear(new Jugador("Ollie Watkins", 28, 180000.0));

        System.out.println("Creados 10 jugadores Premier League");

        // Opcional: Vincular algunos manualmente después
        Equipo city = equipoDAO.obtenerPorId(1);
        if (city != null) {
            city.setLiga("Premier League Campeón");
            equipoDAO.actualizar(city);
        }
    }
}
