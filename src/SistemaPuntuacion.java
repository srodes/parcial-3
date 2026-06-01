public class SistemaPuntuacion {
    private int puntos;

    public SistemaPuntuacion() {
        this.puntos = 0;
    }

    public void agregarPuntos(int puntos) {
        this.puntos += puntos;
    }

    public int getPuntos() {
        return puntos;
    }
}
