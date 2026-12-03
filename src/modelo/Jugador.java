
package modelo;

import java.io.Serializable;

/**
 * Representa al jugador de Buscaminas.
 */
public class Jugador implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private int puntuacion;
    private int movimientos;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntuacion = 0;
        this.movimientos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public int getMovimientos() {
        return movimientos;
    }

    public void registrarMovimiento() {
        movimientos++;
    }

    public void incrementarPuntuacion() {
        puntuacion++;
    }

    public void reiniciarEstadisticas() {
        puntuacion = 0;
        movimientos = 0;
    }
}
