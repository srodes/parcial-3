public class Jugador extends EntidadVideojuego {

    public Jugador(String nombre, int x, int y) {
        super(
                nombre,
                "Jugador",
                x,
                y,
                1,
                1,
                100,
                "jugador.png"
        );
    }

    public void moverDireccion(String direccion) {

        switch (direccion.toUpperCase()) {

            case "ARRIBA":
                mover(0, -1);
                break;

            case "ABAJO":
                mover(0, 1);
                break;

            case "IZQUIERDA":
                mover(-1, 0);
                break;

            case "DERECHA":
                mover(1, 0);
                break;

            default:
                System.out.println("Dirección no válida.");
        }
    }
}