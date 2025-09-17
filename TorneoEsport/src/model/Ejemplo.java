package model;

public class Ejemplo {

    public static class Torneo {
        private int idTorneo;
        private String nombre;
        private String fechaInicio;
        private String fechaFin;
        private Partida[] partidas;
        private Equipo[] equipos;
    }

    public static class Partida {
        private int idPartida;
        private String fechaHora;
        private String resultado;
        private Juego juego;
        private Equipo equipo1;
        private Equipo equipo2;
        private Arbitro arbitro;
    }

    public static class Equipo {
        private int idEquipo;
        private String nombre;
        private Jugador[] jugadores;
    }

    public static class Jugador {
        private int idJugador;
        private String nombreReal;
        private String alias;
        private int ranking;
    }

    public static class Juego {
        private int idJuego;
        private String nombre;
        private Categoria categoria;
    }

    public static class Categoria {
        private int idCategoria;
        private String nombre;
    }

    public static class Arbitro {
        private int idArbitro;
        private String nombre;
        private int experiencia;
    }
}
