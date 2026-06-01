import java.util.ArrayList;

public class MotorJuego {

    private String estado;

    private ArrayList<EntidadVideojuego> entidades;

    private Jugador jugador;

    private SistemaPuntuacion sistemaPuntuacion;

    public MotorJuego() {

        estado = "MENU";

        entidades = new ArrayList<>();

        sistemaPuntuacion = new SistemaPuntuacion();
    }

    public void iniciarPartida() {

        estado = "JUGANDO";

        System.out.println("Partida iniciada.");
    }

    public void pausar() {

        estado = "PAUSA";

        System.out.println("Juego en pausa.");
    }

    public void reanudar() {

        estado = "JUGANDO";

        System.out.println("Partida reanudada.");
    }

    public void gameOver() {

        estado = "GAME_OVER";

        System.out.println("GAME OVER");
    }

    public void agregarEntidad(EntidadVideojuego entidad) {

        entidades.add(entidad);

        System.out.println(
                entidad.getNombre() + " añadida al juego."
        );
    }

    public void eliminarEntidad(EntidadVideojuego entidad) {

        entidades.remove(entidad);

        System.out.println(
                entidad.getNombre() + " eliminada del juego."
        );
    }

    public void establecerJugador(Jugador jugador) {

        this.jugador = jugador;

        agregarEntidad(jugador);
    }

    public void moverJugador(String direccion) {

        if (jugador != null) {

            jugador.moverDireccion(direccion);
        }
    }

    public void actualizar() {

        if (!estado.equals("JUGANDO")) {

            System.out.println(
                    "No se puede actualizar. Estado actual: " + estado
            );

            return;
        }

        System.out.println("=== NUEVO TICK ===");

        for (EntidadVideojuego entidad : entidades) {

            if (entidad instanceof Enemigo) {

                Enemigo enemigo = (Enemigo) entidad;

                enemigo.actualizarComportamiento(jugador);
            }
        }

        detectarColisiones();

        sistemaPuntuacion.verificarLogro(jugador);
    }

    private void detectarColisiones() {

        for (EntidadVideojuego entidad : entidades) {

            if (entidad instanceof Enemigo) {

                if (jugador.getX() == entidad.getX()
                        && jugador.getY() == entidad.getY()) {

                    System.out.println(
                            "Colisión detectada con "
                                    + entidad.getNombre()
                    );

                    jugador.recibirDanio(10);
                }
            }
        }
    }

    public String guardarPartida() {

        String datos =
                "{estado:'" + estado +
                "', jugadorX:" + jugador.getX() +
                ", jugadorY:" + jugador.getY() +
                ", vida:" + jugador.getVida() +
                ", puntos:" + sistemaPuntuacion.getPuntos() +
                "}";

        System.out.println("Guardado rápido realizado.");

        return datos;
    }

    public String getEstado() {
        return estado;
    }
}