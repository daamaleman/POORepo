package com.example.torneo.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Partida {
    // Atributos
    private int id;
    private String reglas;
    private LocalDateTime fechaHora;
    private int ronda;
    private String marcador;
    private String ranking;
    private String estado;
    private List<Equipo> equipos = new ArrayList<>();
    private Torneo torneo;
    private Juego juego;
    private Arbitro arbitro;

    // Constructor vacío
    public Partida(){}

    // Constructor con datos
    public Partida(int id, Torneo torneo){
        this.id = id;
        setTorneo(torneo);
    }

    // Getters
    public int getId(){ return id; }
    public String getReglas(){ return reglas; }
    public LocalDateTime getFechaHora(){ return fechaHora; }
    public int getRonda(){ return ronda; }
    public String getMarcador(){ return marcador; }
    public String getRanking(){ return ranking; }
    public String getEstado(){ return estado; }
    public List<Equipo> getEquipos(){ return equipos; }
    public Torneo getTorneo(){ return torneo; }
    public Juego getJuego(){ return juego; }
    public Arbitro getArbitro(){ return arbitro; }

    // Setters
    public void setId(int id){ this.id = id; }
    public void setReglas(String reglas){ this.reglas = reglas; }
    public void setFechaHora(LocalDateTime fechaHora){ this.fechaHora = fechaHora; }
    public void setRonda(int ronda){ this.ronda = ronda; }
    public void setMarcador(String marcador){ this.marcador = marcador; }
    public void setRanking(String ranking){ this.ranking = ranking; }
    public void setEstado(String estado){ this.estado = estado; }
    public void setEquipos(List<Equipo> equipos){ this.equipos = equipos; }
    private void setTorneo(Torneo torneo){
        if(torneo == null) throw new IllegalArgumentException("Una partida debe pertenecer a un torneo");
        this.torneo = torneo;
    }
    public void setJuego(Juego juego){ this.juego = juego; }
    public void setArbitro(Arbitro arbitro){ this.arbitro = arbitro; }

    // Métodos
    public void agregarEquipo(Equipo equipo){
        if(equipo == null) return;
        if(equipos.size() >= 2) throw new IllegalStateException("La partida debe tener exactamente 2 equipos.");
        if(!equipos.contains(equipo)){
            equipos.add(equipo);
        }
    }
}
