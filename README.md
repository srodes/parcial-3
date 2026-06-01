# parcial-3
Examen final de Entornos de Desarrollo

Este proyecto es un RPG cyberpunk hecho en Visual Studio Code con el lenguaje Java y utilizando la IA para comprobar que tengo los conocimientos requeridos para poder usarla.

# UML de Clases

```mermaid
classDiagram

class EntidadVideojuego {
    -String nombre
    -String tipo
    -int x
    -int y
    -int w
    -int h
    -int vida
    -String imagen

    +mover(int dx, int dy)
    +recibirDanio(int cantidad)
    +estaVivo()
}

class Jugador {
    +moverDireccion(String direccion)
}

class Enemigo {
    -String comportamiento
    +actualizarComportamiento(Jugador jugador)
    +getComportamiento()
}

class SistemaPuntuacion {
    -int puntos
    -boolean logroExplorador

    +sumarPuntos(int cantidad)
    +verificarLogro(Jugador jugador)
    +mostrarPuntuacion()
}

class MotorJuego {
    -String estado
    -ArrayList~EntidadVideojuego~ entidades
    -Jugador jugador
    -SistemaPuntuacion sistemaPuntuacion

    +iniciarPartida()
    +pausar()
    +reanudar()
    +gameOver()
    +agregarEntidad(EntidadVideojuego)
    +eliminarEntidad(EntidadVideojuego)
    +establecerJugador(Jugador)
    +moverJugador(String)
    +actualizar()
    +guardarPartida()
}

class Main {
    +main(String[] args)
}

EntidadVideojuego <|-- Jugador
EntidadVideojuego <|-- Enemigo

MotorJuego --> EntidadVideojuego
MotorJuego --> Jugador
MotorJuego --> SistemaPuntuacion

Main --> MotorJuego

```
---

# UML de Casos de Uso

```mermaid
flowchart LR

Jugador([Jugador])

CU1((Iniciar Partida))
CU2((Mover Mercenario))
CU3((Interactuar con Enemigos))
CU4((Desbloquear Logro))
CU5((Guardar Partida))
CU6((Pausar/Reanudar))
CU7((Finalizar Partida))

Jugador --> CU1
Jugador --> CU2
Jugador --> CU3
Jugador --> CU4
Jugador --> CU5
Jugador --> CU6
Jugador --> CU7