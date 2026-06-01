public class Enemigo extends EntidadVideojuego {

    private String comportamiento;

    public Enemigo(String nombre, int x, int y) {
        super(
                nombre,
                "Enemigo",
                x,
                y,
                1,
                1,
                50,
                "enemigo.png"
        );

        this.comportamiento = "PATRULLAR";
    }

    public void actualizarComportamiento(Jugador jugador) {

        int distanciaX = Math.abs(getX() - jugador.getX());
        int distanciaY = Math.abs(getY() - jugador.getY());

        int distancia = distanciaX + distanciaY;

        if (distancia <= 1) {
            comportamiento = "ATACAR";
        } else if (distancia <= 5) {
            comportamiento = "PERSEGUIR";
        } else {
            comportamiento = "PATRULLAR";
        }

        System.out.println(
                getNombre() + " cambia a estado: " + comportamiento
        );
    }

    public String getComportamiento() {
        return comportamiento;
    }
}