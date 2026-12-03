
package modelo;

import java.io.Serializable;

public class Juego implements Serializable {

    private static final long serialVersionUID = 1L;

    private Tablero tablero;
    private Jugador jugador;
    private boolean terminado;
    private boolean victoria;

    public Juego(String nombreJugador) {
        tablero = new Tablero();
        jugador = new Jugador(nombreJugador);
        terminado = false;
        victoria = false;
    }

    public boolean descubrir(int fila, int columna) {

        if (terminado) {
            return false;
        }

        boolean encontroMina = tablero.descubrirCasilla(fila, columna);

        jugador.registrarMovimiento();

        if (encontroMina) {
            terminado = true;
            victoria = false;
        } else if (tablero.haGanado()) {
            terminado = true;
            victoria = true;
        } else {
            jugador.incrementarPuntuacion();
        }

        return encontroMina;
    }

    public void marcar(int fila, int columna) {
        if (!terminado) {
            tablero.marcarCasilla(fila, columna);
        }
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public boolean estaTerminado() {
        return terminado;
    }

    public boolean esVictoria() {
        return victoria;
    }
}
