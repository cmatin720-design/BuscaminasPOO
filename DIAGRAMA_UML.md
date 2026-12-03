
# Diagrama UML - Buscaminas

## Diagrama de clases

```mermaid
classDiagram

    class Main {
        +main(String[] args)
    }

    class ControladorJuego {
        -Juego juego
        -VistaConsola vista
        -Scanner scanner
        -GuardarPartida guardado
        +iniciar()
        -ejecutarAccion(AccionJuego accion)
        -solicitarCoordenadas()
        -guardar()
    }

    class Juego {
        -Tablero tablero
        -Jugador jugador
        -boolean terminado
        -boolean victoria
        +descubrir(int fila, int columna) boolean
        +marcar(int fila, int columna)
        +getTablero() Tablero
        +getJugador() Jugador
        +estaTerminado() boolean
        +esVictoria() boolean
    }

    class Tablero {
        -Casilla[][] casillas
        -int FILAS
        -int COLUMNAS
        -int TOTAL_MINAS
        +getCasilla(int fila, int columna) Casilla
        +descubrirCasilla(int fila, int columna) boolean
        +marcarCasilla(int fila, int columna)
        +haGanado() boolean
        +getFilas() int
        +getColumnas() int
        +getTotalMinas() int
    }

    class Casilla {
        -boolean tieneMina
        -boolean descubierta
        -boolean marcada
        -int minasAdyacentes
        +tieneMina() boolean
        +estaDescubierta() boolean
        +descubrir()
        +estaMarcada() boolean
        +cambiarMarca()
        +getMinasAdyacentes() int
    }

    class Jugador {
        -String nombre
        -int puntuacion
        -int movimientos
        +getNombre() String
        +getPuntuacion() int
        +getMovimientos() int
        +registrarMovimiento()
        +incrementarPuntuacion()
        +reiniciarEstadisticas()
    }

    class VistaConsola {
        +mostrarMensaje(String mensaje)
        +mostrarTablero(Tablero tablero, boolean revelar)
        +mostrarMenu()
        +mostrarResultado(boolean victoria)
    }

    class AccionJuego {
        <<abstract>>
        +ejecutar(Juego juego, int fila, int columna) String
    }

    class AccionDescubrir {
        +ejecutar(Juego juego, int fila, int columna) String
    }

    class AccionMarcar {
        +ejecutar(Juego juego, int fila, int columna) String
    }

    class GuardarPartida {
        +guardar(Juego juego)
        +cargar() Juego
    }

    class CasillaYaDescubiertaException {
        +CasillaYaDescubiertaException(String mensaje)
    }

    class TableroTest {
        +main(String[] args)
    }

    Main --> ControladorJuego
    ControladorJuego --> Juego
    ControladorJuego --> VistaConsola
    ControladorJuego --> GuardarPartida
    ControladorJuego ..> AccionJuego
    AccionJuego <|-- AccionDescubrir
    AccionJuego <|-- AccionMarcar
    AccionJuego ..> CasillaYaDescubiertaException
    Juego --> Tablero
    Juego --> Jugador
    Tablero "1" *-- "100" Casilla
    AccionDescubrir ..> Casilla
    AccionMarcar ..> Casilla
    GuardarPartida ..> Juego
    TableroTest ..> Tablero
    TableroTest ..> Casilla
```

## Descripción de las relaciones

- **Herencia:** AccionDescubrir y AccionMarcar heredan de AccionJuego.
- **Polimorfismo:** ControladorJuego ejecuta diferentes acciones mediante referencias del tipo AccionJuego.
- **Composición:** Tablero contiene las casillas que forman su matriz.
- **Asociación:** Juego trabaja con Tablero y Jugador.
- **Dependencia:** ControladorJuego utiliza VistaConsola y GuardarPartida.
- **Excepciones:** CasillaYaDescubiertaException controla el intento de descubrir una casilla que ya fue descubierta.
- **MVC:** El modelo contiene la lógica, la vista presenta la información y el controlador coordina las operaciones.
