# parcial-3
Examen final de Entornos de Desarrollo

# CyberRunner RPG - Motor de Videojuego 2D

## Descripción del Proyecto

CyberRunner RPG es un motor básico para un videojuego RPG de temática ciberpunk desarrollado en Java. El jugador controla a un mercenario que se desplaza por una ciudad futurista mientras interactúa con drones de seguridad controlados por inteligencia artificial.

El objetivo del proyecto no es desarrollar un videojuego completo, sino implementar la lógica interna de un motor de juego 2D basado en consola, aplicando principios de programación orientada a objetos, modelado UML, control de versiones mediante Git y asistencia de herramientas de inteligencia artificial durante el proceso de desarrollo.

---

## Temática Elegida

La temática seleccionada es un RPG ciberpunk ambientado en una megaciudad futurista. El jugador encarna a un mercenario que explora distintos sectores de la ciudad mientras evita drones de vigilancia autónomos.

Durante la simulación, el jugador puede desplazarse por el mapa, recibir daño al colisionar con enemigos, desbloquear logros y guardar el estado actual de la partida.

---

## Funcionalidades Implementadas

### Funcionalidades Obligatorias

* Control de estados del juego:

  * Menú
  * Jugando
  * Pausa
  * Game Over

* Simulación de Game Loop mediante el método `actualizar()`.

* Gestión de entidades:

  * Añadir entidades.
  * Eliminar entidades.

* Simulación de entradas del jugador:

  * Movimiento en cuatro direcciones.

### Funcionalidades Avanzadas

#### 1. Detector de Colisiones

El sistema comprueba si el jugador y un enemigo ocupan la misma posición dentro de la cuadrícula. Cuando se detecta una colisión, el jugador recibe daño.

#### 2. Comportamiento NPC de Enemigos

Los drones de seguridad modifican automáticamente su comportamiento en función de la distancia al jugador:

* Patrullar
* Perseguir
* Atacar

#### 3. Guardado Rápido Simulado

El sistema permite exportar el estado actual de la partida a una cadena de texto estructurada que contiene información relevante como:

* Estado del juego.
* Posición del jugador.
* Vida restante.
* Puntuación.

---

# Arquitectura del Software

La arquitectura se ha diseñado respetando la limitación máxima de clases establecida en el enunciado.

## Main

Clase encargada de ejecutar la simulación por consola. Actúa como punto de entrada del programa y permite probar todas las funcionalidades implementadas.

## MotorJuego

Clase principal del sistema. Gestiona los estados del juego, el conjunto de entidades existentes y coordina las actualizaciones del motor.

Responsabilidades principales:

* Iniciar partida.
* Pausar y reanudar.
* Finalizar partida.
* Actualizar entidades.
* Detectar colisiones.
* Gestionar el guardado rápido.

## EntidadVideojuego

Clase base que representa cualquier elemento presente dentro del mundo del juego.

Contiene:

* Nombre.
* Tipo.
* Coordenadas.
* Tamaño.
* Vida.
* Imagen asociada.

## Jugador

Especialización de EntidadVideojuego que representa al personaje controlado por el usuario.

Permite desplazarse por el escenario utilizando direcciones simuladas.

## Enemigo

Especialización de EntidadVideojuego que representa a los drones de seguridad.

Implementa un comportamiento automático basado en la distancia respecto al jugador.

## SistemaPuntuacion

Gestiona la puntuación obtenida durante la partida y el desbloqueo de logros asociados al progreso del jugador.


---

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
```

---

# Caso de Uso Detallado 1 - Iniciar Partida

| Campo                   | Descripción                                                                                                                                                                                                                                                                                                            |
| ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Nombre**              | CU-01 Iniciar Partida                                                                                                                                                                                                                                                                                                  |
| **Objetivo**            | Permitir al jugador comenzar una nueva partida en el RPG ciberpunk.                                                                                                                                                                                                                                                    |
| **Actor Principal**     | Jugador                                                                                                                                                                                                                                                                                                                |
| **Precondiciones**      | El sistema se encuentra en estado `MENU` y el motor del juego ha sido inicializado.                                                                                                                                                                                                                                    |
| **Flujo Principal**     | 1. El jugador selecciona la opción de iniciar partida.<br>2. El sistema ejecuta el método `iniciarPartida()`.<br>3. El estado del juego cambia de `MENU` a `JUGANDO`.<br>4. El sistema muestra un mensaje indicando que la partida ha comenzado.<br>5. El jugador puede comenzar a interactuar con el mundo del juego. |
| **Flujos Alternativos** | 1. Si la partida ya está en estado `JUGANDO`, el sistema ignora la solicitud o informa que ya existe una partida activa.                                                                                                                                                                                               |
| **Postcondiciones**     | El estado del motor queda establecido en `JUGANDO` y el bucle de actualización puede ejecutarse.                                                                                                                                                                                                                       |
| **Reglas de Negocio**   | No se puede iniciar una nueva partida si ya existe una partida activa en estado `JUGANDO`.                                                                                                                                                                                                                             |

---

# Caso de Uso Detallado 2 - Guardar Partida

| Campo                   | Descripción                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Nombre**              | CU-02 Guardar Partida                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| **Objetivo**            | Permitir al jugador almacenar el estado actual de la partida para poder recuperarlo posteriormente.                                                                                                                                                                                                                                                                                                                                                     |
| **Actor Principal**     | Jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| **Precondiciones**      | Existe una partida activa y el jugador ha sido inicializado en el sistema.                                                                                                                                                                                                                                                                                                                                                                              |
| **Flujo Principal**     | 1. El jugador solicita guardar la partida.<br>2. El sistema ejecuta el método `guardarPartida()`.<br>3. El motor recopila la información relevante del juego (estado, posición del jugador, vida y puntuación).<br>4. El sistema genera una representación textual de los datos de la partida.<br>5. Se muestra un mensaje indicando que el guardado se ha realizado correctamente.<br>6. El sistema devuelve la información guardada en formato texto. |
| **Flujos Alternativos** | 1. Si no existe un jugador inicializado, el sistema no puede generar el guardado y muestra un mensaje de error.<br>2. Si la partida ha finalizado, el sistema puede impedir el guardado o almacenar el último estado disponible.                                                                                                                                                                                                                        |
| **Postcondiciones**     | El estado actual de la partida queda representado en una cadena de texto lista para ser almacenada o transmitida.                                                                                                                                                                                                                                                                                                                                       |
| **Reglas de Negocio**   | El guardado debe incluir como mínimo el estado del juego, la posición del jugador, la vida restante y la puntuación actual.                                                                                                                                                                                                                                                                                                                             |
---

# Bitácora del Uso de Inteligencia Artificial

## Herramienta Utilizada y Rol Asignado

Durante el desarrollo del proyecto se utilizó ChatGPT como herramienta de asistencia para apoyar las tareas de diseño, implementación y documentación del motor de videojuego.

La IA fue utilizada como asistente técnico para:

* Proponer una estructura inicial del proyecto.
* Diseñar las clases y sus responsabilidades.
* Generar ejemplos de código Java.
* Ayudar en la creación de diagramas UML en Mermaid.
* Redactar la documentación técnica del README.
* Revisar decisiones de diseño orientado a objetos.

La implementación final, selección de funcionalidades y validación del código fueron realizadas por el autor del proyecto.

---

## Muestra de Prompts Utilizados

### Prompt 1

> Quiero desarrollar un motor básico para un videojuego RPG ciberpunk en Java siguiendo una restricción máxima de 6 clases. Ayúdame a diseñar una arquitectura orientada a objetos que cumpla los requisitos del enunciado.

### Prompt 2

> Ahora procedamos con las funcionalidades avanzadas

### Prompt 3

> Genera un diagrama UML en Mermaid para un proyecto Java compuesto por las clases Main, MotorJuego, EntidadVideojuego, Jugador, Enemigo y SistemaPuntuacion, mostrando atributos, métodos y relaciones de herencia.

### Prompt 4

> Ahora genera el README.md siguiendo todas las reglas del examen y en estilo Markdown

### Prompt 5

> Ayúdame para que el Main compile mejor el código

### Prompt 6

> Ahora fusiona la rama develop con main

### Prompt 7

> Ayúdame a salir del menú de git log

### Prompt 8

> Prefiero no borrar las ramas feature

### Prompt 9

> Ayúdame a volver a hacer actualizaciones en mi código para que se suba otra vez al Github

---

## Control de Errores de la IA

Durante el proceso de desarrollo la IA propuso inicialmente algunas mejoras que incrementaban la complejidad del proyecto por encima de lo necesario para los requisitos establecidos.

Por ejemplo, se sugirió implementar sistemas de colisiones más avanzados basados en rectángulos y tamaños de entidades utilizando los atributos de anchura y altura. Tras analizar el alcance de la práctica, se decidió mantener una detección de colisiones más sencilla basada en la coincidencia de coordenadas dentro de una cuadrícula 2D, ya que cumplía adecuadamente los requisitos del enunciado.

También se revisaron manualmente las propuestas de diseño para asegurar que el número total de clases respetara las limitaciones indicadas por la práctica.

---

## Reflexión Crítica

La utilización de herramientas de inteligencia artificial permitió acelerar significativamente el desarrollo del proyecto, especialmente en las fases de diseño, documentación y generación de ejemplos de código.

Entre las principales ventajas encontradas destacan:

* Mayor rapidez en la generación de propuestas de solución.
* Ayuda para estructurar la arquitectura del sistema.
* Facilidad para producir documentación técnica y diagramas UML.
* Apoyo en la aplicación de buenas prácticas de programación.

Sin embargo, también se observaron algunos riesgos:

* La IA puede proponer soluciones más complejas de lo necesario.
* Algunas recomendaciones requieren revisión y adaptación al contexto específico del proyecto.
* Es necesario validar manualmente el código generado para garantizar que cumple los requisitos solicitados.
* Una dependencia excesiva de la IA puede reducir la comprensión real de las decisiones de diseño.

Por ello, la IA se utilizó como herramienta de apoyo y consulta, manteniendo siempre una supervisión crítica sobre las propuestas generadas y realizando las modificaciones necesarias para ajustarlas a los objetivos de la práctica.
