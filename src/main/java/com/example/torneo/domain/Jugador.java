package com.example.torneo.domain;

public class Jugador {
    // Atributos
    private int id;
    private String nombre;
    private String alias;
    private int ranking;
    private Equipo equipo; // puede ser null

    // Constructor vacío
    public Jugador(){}

    // Constructor con datos
    public Jugador(int id, String nombre, String alias, int ranking){
        this.id = id;
        this.nombre = nombre;
        this.alias = alias;
        this.ranking = ranking;
    }

    // Getters
    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public String getAlias(){ return alias; }
    public int getRanking(){ return ranking; }
    public Equipo getEquipo(){ return equipo; }

    // Setters
    public void setId(int id){ this.id = id; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public void setAlias(String alias){ this.alias = alias; }
    public void setRanking(int ranking){ this.ranking = ranking; }
    void setEquipo(Equipo equipo){ this.equipo = equipo; }

    // Métodos
}
