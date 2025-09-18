package com.example.torneo.domain;

public class Arbitro {
    // Atributos
    private int id;
    private String nombre;
    private String licencia;

    // Constructor vacío
    public Arbitro(){}

    // Constructor con datos
    public Arbitro(int id, String nombre, String licencia){
        this.id = id;
        this.nombre = nombre;
        this.licencia = licencia;
    }

    // Getters
    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public String getLicencia(){ return licencia; }

    // Setters
    public void setId(int id){ this.id = id; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public void setLicencia(String licencia){ this.licencia = licencia; }

    // Métodos
}
