public class SistemaPuntuacion {

    private int puntos;
    private boolean logroExplorador;

    public SistemaPuntuacion() {
        this.puntos = 0;
        this.logroExplorador = false;
    }

    public void sumarPuntos(int cantidad) {
        puntos += cantidad;

        System.out.println(
                "Puntos obtenidos: +" + cantidad +
                " | Total: " + puntos
        );
    }

    public void verificarLogro(Jugador jugador) {

        if (!logroExplorador && jugador.getX() >= 10) {

            logroExplorador = true;

            System.out.println(
                    "LOGRO DESBLOQUEADO: Explorador de Neon"
            );

            sumarPuntos(100);
        }
    }

    public void mostrarPuntuacion() {

        System.out.println(
                "Puntuación actual: " + puntos
        );
    }

    public int getPuntos() {
        return puntos;
    }

    public boolean isLogroExplorador() {
        return logroExplorador;
    }
}