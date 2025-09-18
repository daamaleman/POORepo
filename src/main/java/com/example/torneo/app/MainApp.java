package com.example.torneo.app;

import com.example.torneo.domain.*;
import java.util.Scanner;
import java.time.LocalDateTime;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Crear Torneo ===");
        System.out.print("Id del torneo: ");
        int idTorneo = Integer.parseInt(sc.nextLine());
        System.out.print("Nombre del torneo: ");
        String nombreTorneo = sc.nextLine();
        Torneo torneo = new Torneo(idTorneo, nombreTorneo);

        System.out.println("=== Crear Categoria y Juego ===");
        System.out.print("Id categoria: ");
        int idCat = Integer.parseInt(sc.nextLine());
        System.out.print("Nombre categoria: ");
        String nomCat = sc.nextLine();
        Categoria categoria = new Categoria(idCat, nomCat, "Categoria creada desde CLI");

        System.out.print("Id juego: ");
        int idJuego = Integer.parseInt(sc.nextLine());
        System.out.print("Nombre juego: ");
        String nomJuego = sc.nextLine();
        Juego juego = new Juego(idJuego, nomJuego, "descripcion", "reglas basicas", categoria);

        System.out.println("=== Crear dos equipos ===");
        Equipo e1 = crearEquipo(sc, 1);
        Equipo e2 = crearEquipo(sc, 2);
        torneo.agregarEquipo(e1);
        torneo.agregarEquipo(e2);

        System.out.println("=== Crear Partida ===");
        Partida p = torneo.crearPartida(1);
        p.setFechaHora(LocalDateTime.now());
        p.setRonda(1);
        p.setJuego(juego);
        p.setArbitro(new Arbitro(1, "Árbitro Principal", "LIC-001"));
        p.agregarEquipo(e1);
        p.agregarEquipo(e2);

        System.out.println();
        System.out.println("Resumen:");
        System.out.println("Torneo: " + torneo.getNombre());
        System.out.println("Equipos: " + torneo.getEquipos().size());
        System.out.println("Partidas: " + torneo.getPartidas().size());
        System.out.println("Juego de la partida: " + p.getJuego().getNombre());
        System.out.println("Equipos en la partida: " + p.getEquipos().size());
    }

    private static Equipo crearEquipo(Scanner sc, int numero){
        System.out.print("Id equipo " + numero + ": ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nombre equipo " + numero + ": ");
        String nombre = sc.nextLine();
        System.out.print("Tag equipo " + numero + ": ");
        String tag = sc.nextLine();
        Equipo equipo = new Equipo(id, nombre, tag, 0);

        System.out.print("¿Cuántos jugadores agregará a " + nombre + "? ");
        int n = Integer.parseInt(sc.nextLine());
        for(int i=0;i<n;i++){
            System.out.print("Id jugador: ");
            int idJ = Integer.parseInt(sc.nextLine());
            System.out.print("Nombre jugador: ");
            String nomJ = sc.nextLine();
            System.out.print("Alias jugador: ");
            String aliasJ = sc.nextLine();
            Jugador j = new Jugador(idJ, nomJ, aliasJ, 0);
            equipo.agregarJugador(j);
        }
        return equipo;
    }
}
