package com.example.models;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipos")
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 50)
    private String liga;

    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Jugador> jugadores = new ArrayList<>();

    // Constructores
    public Equipo() {}
    public Equipo(String nombre, String liga) {
        this.nombre = nombre;
        this.liga = liga;
    }

    /**
     * Sincroniza la relación bidireccional
     */
    public void agregarJugador(Jugador jugador) {
        this.jugadores.add(jugador);
        jugador.setEquipo(this);
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getLiga() { return liga; }
    public void setLiga(String liga) { this.liga = liga; }
    public List<Jugador> getJugadores() { return jugadores; }
    public void setJugadores(List<Jugador> jugadores) { this.jugadores = jugadores; }

    @Override
    public String toString() {
        return String.format("Equipo{id=%d, nombre='%s', liga='%s', jugadores=%d}",
                id, nombre, liga, jugadores.size());
    }
}
