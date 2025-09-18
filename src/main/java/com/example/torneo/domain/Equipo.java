package com.example.torneo.domain;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    // Atributos
    private int id;
    private String nombre;
    private String tag;
    private int ranking;
    private List<Jugador> jugadores = new ArrayList<>();

    // Constructor vacío
    public Equipo(){}

    // Constructor con datos
    public Equipo(int id, String nombre, String tag, int ranking){
        this.id = id;
        this.nombre = nombre;
        this.tag = tag;
        this.ranking = ranking;
    }

    // Getters
    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public String getTag(){ return tag; }
    public int getRanking(){ return ranking; }
    public List<Jugador> getJugadores(){ return jugadores; }

    // Setters
    public void setId(int id){ this.id = id; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public void setTag(String tag){ this.tag = tag; }
    public void setRanking(int ranking){ this.ranking = ranking; }
    public void setJugadores(List<Jugador> jugadores){ this.jugadores = jugadores; }

    // Métodos
    public void agregarJugador(Jugador j){
        if(j == null) return;
        if(!jugadores.contains(j)){
            jugadores.add(j);
            j.setEquipo(this);
        }
    }

    public void quitarJugador(Jugador j){
        if(j == null) return;
        if(jugadores.remove(j)){
            j.setEquipo(null);
        }
    }
}
