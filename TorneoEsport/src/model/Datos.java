package model;

public class Datos {

    public static class Torneo {
        private String nombre;
        private String fechaInicio;
        private String fechaFin;
        private Equipo[] equipos;
        private Partida[] partidas;

        public Torneo(String nombre, String fechaInicio, String fechaFin, Equipo[] equipos, Partida[] partidas) {
            this.nombre = nombre;
            this.fechaInicio = fechaInicio;
            this.fechaFin = fechaFin;
            this.equipos = equipos;
            this.partidas = partidas;
        }

        public void mostrarInfo() {
            System.out.println("\n--- TORNEO: " + nombre + " ---");
            System.out.println("Fechas: " + fechaInicio + " a " + fechaFin);

            System.out.println("\nEquipos:");
            for (Equipo e : equipos) {
                e.mostrarInfo();
            }

            System.out.println("\nPartidas:");
            for (Partida p : partidas) {
                p.mostrarInfo();
            }
        }
    }

    public static class Partida {
        private Equipo equipo1;
        private Equipo equipo2;
        private Juego juego;
        private Arbitro arbitro;
        private String fechaHora;
        private String resultado;

        public Partida(Equipo e1, Equipo e2, Juego juego, Arbitro arbitro, String fechaHora, String resultado) {
            this.equipo1 = e1;
            this.equipo2 = e2;
            this.juego = juego;
            this.arbitro = arbitro;
            this.fechaHora = fechaHora;
            this.resultado = resultado;
        }

        public void mostrarInfo() {
            System.out.println(equipo1.getNombre() + " vs " + equipo2.getNombre());
            System.out.println("Juego: " + juego.getNombre() + " (" + juego.getCategoria().getNombre() + ")");
            System.out.println("Árbitro: " + arbitro.getNombre());
            System.out.println("Fecha/Hora: " + fechaHora);
            System.out.println("Resultado: " + resultado);
        }
    }

    public static class Equipo {
        private String nombre;
        private Jugador[] jugadores;

        public Equipo(String nombre, Jugador[] jugadores) {
            this.nombre = nombre;
            this.jugadores = jugadores;
        }

        public String getNombre() {
            return nombre;
        }

        public void mostrarInfo() {
            System.out.print(nombre + " | Jugadores: ");
            for (Jugador j : jugadores) {
                System.out.print(j.getAlias() + " ");
            }
            System.out.println();
        }
    }

    public static class Jugador {
        private String nombreReal;
        private String alias;
        private int ranking;

        public Jugador(String nombreReal, String alias, int ranking) {
            this.nombreReal = nombreReal;
            this.alias = alias;
            this.ranking = ranking;
        }

        public String getAlias() {
            return alias;
        }
    }

    public static class Juego {
        private String nombre;
        private Categoria categoria;

        public Juego(String nombre, Categoria categoria) {
            this.nombre = nombre;
            this.categoria = categoria;
        }

        public String getNombre() {
            return nombre;
        }

        public Categoria getCategoria() {
            return categoria;
        }
    }

    public static class Categoria {
        private String nombre;

        public Categoria(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }
    }

    public static class Arbitro {
        private String nombre;
        private int experiencia;

        public Arbitro(String nombre, int experiencia) {
            this.nombre = nombre;
            this.experiencia = experiencia;
        }

        public String getNombre() {
            return nombre;
        }
    }
}
