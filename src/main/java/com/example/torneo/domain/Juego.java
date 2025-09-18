package com.example.torneo.domain;

public class Juego {
    // Atributos
    private int id;
    private String nombre;
    private String descripcion;
    private String reglasDelJuego;
    private Categoria categoria;

    // Constructor vacío
    public Juego(){}

    // Constructor con datos
    public Juego(int id, String nombre, String descripcion, String reglasDelJuego, Categoria categoria){
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.reglasDelJuego = reglasDelJuego;
        setCategoria(categoria);
    }

    // Getters
    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public String getDescripcion(){ return descripcion; }
    public String getReglasDelJuego(){ return reglasDelJuego; }
    public Categoria getCategoria(){ return categoria; }

    // Setters
    public void setId(int id){ this.id = id; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public void setDescripcion(String descripcion){ this.descripcion = descripcion; }
    public void setReglasDelJuego(String reglasDelJuego){ this.reglasDelJuego = reglasDelJuego; }
    public void setCategoria(Categoria categoria){
        this.categoria = categoria;
        if(categoria != null){
            categoria.agregarJuego(this);
        }
    }

    // Métodos
}
