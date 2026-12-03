
package modelo;

import java.io.Serializable;
import java.util.Random;

/**
 * Administra el tablero y la lógica principal del Buscaminas.
 */
public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final int FILAS = 10;
    private static final int COLUMNAS = 10;
    private static final int TOTAL_MINAS = 10;

    private Casilla[][] casillas;

    public Tablero() {
        casillas = new Casilla[FILAS][COLUMNAS];
        inicializarTablero();
        colocarMinas();
        calcularMinasAdyacentes();
    }

    private void inicializarTablero() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                casillas[i][j] = new Casilla();
            }
        }
    }

    private void colocarMinas() {
        Random random = new Random();
        int minasColocadas = 0;

        while (minasColocadas < TOTAL_MINAS) {
            int fila = random.nextInt(FILAS);
            int columna = random.nextInt(COLUMNAS);

            if (!casillas[fila][columna].tieneMina()) {
                casillas[fila][columna].setTieneMina(true);
                minasColocadas++;
            }
        }
    }

    private void calcularMinasAdyacentes() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {

                if (!casillas[i][j].tieneMina()) {
                    int contador = 0;

                    for (int f = i - 1; f <= i + 1; f++) {
                        for (int c = j - 1; c <= j + 1; c++) {

                            if (f >= 0 && f < FILAS
                                    && c >= 0 && c < COLUMNAS
                                    && casillas[f][c].tieneMina()) {
                                contador++;
                            }
                        }
                    }

                    for (int k = 0; k < contador; k++) {
                        casillas[i][j].incrementarMinasAdyacentes();
                    }
                }
            }
        }
    }

    public Casilla getCasilla(int fila, int columna) {
        if (fila < 0 || fila >= FILAS
                || columna < 0 || columna >= COLUMNAS) {
        	throw new ArrayIndexOutOfBoundsException(
        	        "Coordenadas fuera del tablero.");
        }

        return casillas[fila][columna];
    }

    public boolean descubrirCasilla(int fila, int columna) {
        Casilla casilla = getCasilla(fila, columna);

        if (casilla.estaDescubierta() || casilla.estaMarcada()) {
            return false;
        }

        casilla.descubrir();

        if (casilla.tieneMina()) {
            return true;
        }

        if (casilla.getMinasAdyacentes() == 0) {
            descubrirAdyacentes(fila, columna);
        }

        return false;
    }

    private void descubrirAdyacentes(int fila, int columna) {
        for (int f = fila - 1; f <= fila + 1; f++) {
            for (int c = columna - 1; c <= columna + 1; c++) {

                if (f >= 0 && f < FILAS
                        && c >= 0 && c < COLUMNAS) {

                    Casilla vecina = casillas[f][c];

                    if (!vecina.estaDescubierta()
                            && !vecina.estaMarcada()
                            && !vecina.tieneMina()) {

                        vecina.descubrir();

                        if (vecina.getMinasAdyacentes() == 0) {
                            descubrirAdyacentes(f, c);
                        }
                    }
                }
            }
        }
    }

    public void marcarCasilla(int fila, int columna) {
        Casilla casilla = getCasilla(fila, columna);
        casilla.cambiarMarca();
    }

    public boolean haGanado() {
        int casillasDescubiertas = 0;

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {

                if (casillas[i][j].estaDescubierta()
                        && !casillas[i][j].tieneMina()) {
                    casillasDescubiertas++;
                }
            }
        }

        return casillasDescubiertas == (FILAS * COLUMNAS - TOTAL_MINAS);
    }

    public int getFilas() {
        return FILAS;
    }

    public int getColumnas() {
        return COLUMNAS;
    }

    public int getTotalMinas() {
        return TOTAL_MINAS;
    }
}
