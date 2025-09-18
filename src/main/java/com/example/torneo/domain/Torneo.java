package com.example.torneo.domain;

import java.util.ArrayList;
import java.util.List;

public class Torneo {
    // Atributos
    private int id;
    private String nombre;
    private String fechaInicio;
    private String fechaFin;
    private String modalidad;
    private String ubicacion;
    private String formato;
    private String estado;
    private double premioTotal;
    private List<Partida> partidas = new ArrayList<>();
    private List<Equipo> equipos = new ArrayList<>();

    // Constructor vacío
    public Torneo(){}

    // Constructor con datos
    public Torneo(int id, String nombre){
        this.id = id;
        this.nombre = nombre;
    }

    // Getters
    public int getId(){ return id; }
    public String getNombre(){ return nombre; }
    public String getFechaInicio(){ return fechaInicio; }
    public String getFechaFin(){ return fechaFin; }
    public String getModalidad(){ return modalidad; }
    public String getUbicacion(){ return ubicacion; }
    public String getFormato(){ return formato; }
    public String getEstado(){ return estado; }
    public double getPremioTotal(){ return premioTotal; }
    public List<Partida> getPartidas(){ return partidas; }
    public List<Equipo> getEquipos(){ return equipos; }

    // Setters
    public void setId(int id){ this.id = id; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public void setFechaInicio(String fechaInicio){ this.fechaInicio = fechaInicio; }
    public void setFechaFin(String fechaFin){ this.fechaFin = fechaFin; }
    public void setModalidad(String modalidad){ this.modalidad = modalidad; }
    public void setUbicacion(String ubicacion){ this.ubicacion = ubicacion; }
    public void setFormato(String formato){ this.formato = formato; }
    public void setEstado(String estado){ this.estado = estado; }
    public void setPremioTotal(double premioTotal){ this.premioTotal = premioTotal; }
    public void setPartidas(List<Partida> partidas){ this.partidas = partidas; }
    public void setEquipos(List<Equipo> equipos){ this.equipos = equipos; }

    // Métodos
    public Partida crearPartida(int partidaId){
        Partida p = new Partida(partidaId, this);
        partidas.add(p);
        return p;
    }

    public void agregarEquipo(Equipo e){
        if(e == null) return;
        if(!equipos.contains(e)){
            equipos.add(e);
        }
    }
}
