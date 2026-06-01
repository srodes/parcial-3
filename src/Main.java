public class Main {

    public static void main(String[] args) {

        MotorJuego motor = new MotorJuego();

        Jugador jugador = new Jugador("V", 8, 0);

        Enemigo drone = new Enemigo("Drone de Seguridad", 10, 0);

        motor.establecerJugador(jugador);

        motor.agregarEntidad(drone);

        System.out.println("\n=== INICIO DE PARTIDA ===");
        motor.iniciarPartida();

        System.out.println("\n=== TICK 1 ===");
        motor.actualizar();

        System.out.println("\n=== MOVIMIENTO DEL JUGADOR ===");
        motor.moverJugador("DERECHA");

        System.out.println("\n=== TICK 2 ===");
        motor.actualizar();

        System.out.println("\n=== MOVIMIENTO DEL JUGADOR ===");
        motor.moverJugador("DERECHA");

        System.out.println("\n=== TICK 3 ===");
        motor.actualizar();

        System.out.println("\n=== GUARDADO RAPIDO ===");
        System.out.println(motor.guardarPartida());

        System.out.println("\n=== PAUSA ===");
        motor.pausar();

        motor.actualizar();

        System.out.println("\n=== REANUDAR ===");
        motor.reanudar();

        motor.actualizar();

        System.out.println("\n=== GAME OVER ===");
        motor.gameOver();
    }
}