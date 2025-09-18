package com.example.torneo.domain;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    // Atributos
    private int id;
    private String nombre;
    private String descripcion;
    private List<Juego> juegos = new ArrayList<>();

    // Constructor vacío
    public Categoria(){}

    // Constructor con datos
    public Categoria(int id, String nombre, String descripcion){
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters
    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public String getDescripcion(){ return descripcion; }
    public List<Juego> getJuegos(){ return juegos; }

    // Setters
    public void setId(int id){ this.id = id; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public void setDescripcion(String descripcion){ this.descripcion = descripcion; }
    public void setJuegos(List<Juego> juegos){ this.juegos = juegos; }

    // Métodos
    public void agregarJuego(Juego juego){
        if(juego == null) return;
        if(!juegos.contains(juego)){
            juegos.add(juego);
        }
    }
}
