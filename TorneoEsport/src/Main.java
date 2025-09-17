import model.Datos;

public class Main {
    public static void main(String[] args) {

        // Crear jugadores
        Datos.Jugador j1 = new Datos.Jugador("Carlos", "Ck1", 1200);
        Datos.Jugador j2 = new Datos.Jugador("Ana", "Anny", 1100);
        Datos.Jugador j3 = new Datos.Jugador("Luis", "Lu10", 1300);
        Datos.Jugador j4 = new Datos.Jugador("Marta", "Marti", 1250);
        Datos.Jugador j5 = new Datos.Jugador("Pedro", "Pdr", 1150);
        Datos.Jugador j6 = new Datos.Jugador("Sofía", "Sofi", 1180);
        Datos.Jugador j7 = new Datos.Jugador("Diego", "Dieg", 1220);
        Datos.Jugador j8 = new Datos.Jugador("Laura", "Lau", 1190);

        // Crear equipos
        Datos.Equipo equipo1 = new Datos.Equipo("Team Alpha", new Datos.Jugador[]{j1, j2});
        Datos.Equipo equipo2 = new Datos.Equipo("Team Beta", new Datos.Jugador[]{j3, j4});
        Datos.Equipo equipo3 = new Datos.Equipo("Team Gamma", new Datos.Jugador[]{j5, j6});
        Datos.Equipo equipo4 = new Datos.Equipo("Team Delta", new Datos.Jugador[]{j7, j8});

        // Crear categoría y juego
        Datos.Categoria categoria = new Datos.Categoria("FPS");
        Datos.Juego juego = new Datos.Juego("CS:GO", categoria);

        // Crear árbitro
        Datos.Arbitro arbitro = new Datos.Arbitro("Juan", 5);
        Datos.Arbitro arbitro1 = new Datos.Arbitro("Pepe", 5);

        // Crear partidas
        Datos.Partida p1 = new Datos.Partida(equipo1, equipo2, juego, arbitro1, "16/09/2025 18:00", "Team Alpha gana");
        Datos.Partida p2 = new Datos.Partida(equipo3, equipo4, juego, arbitro, "16/09/2025 19:00", "Team Gamma gana");
        Datos.Partida p3 = new Datos.Partida(equipo1, equipo3, juego, arbitro, "17/09/2025 18:00", "Team Alpha gana");
        Datos.Partida p4 = new Datos.Partida(equipo2, equipo4, juego, arbitro1, "17/09/2025 19:00", "Team Delta gana");

        // Crear torneo
        Datos.Torneo torneo = new Datos.Torneo("Torneo Estudiantil", "16/09/2025", "18/09/2025",
                new Datos.Equipo[]{equipo1, equipo2, equipo3, equipo4},
                new Datos.Partida[]{p1, p2, p3, p4});

        // Mostrar información del torneo
        torneo.mostrarInfo();
    }
}
