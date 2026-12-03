
package modelo;

import java.io.Serializable;

/**
 * Representa una casilla individual del tablero.
 */
public class Casilla implements Serializable {

    private static final long serialVersionUID = 1L;

    private boolean tieneMina;
    private boolean descubierta;
    private boolean marcada;
    private int minasAdyacentes;

    public Casilla() {
        this.tieneMina = false;
        this.descubierta = false;
        this.marcada = false;
        this.minasAdyacentes = 0;
    }

    public boolean tieneMina() {
        return tieneMina;
    }

    public void setTieneMina(boolean tieneMina) {
        this.tieneMina = tieneMina;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public void descubrir() {
        this.descubierta = true;
    }

    public boolean estaMarcada() {
        return marcada;
    }

    public void cambiarMarca() {
        if (!descubierta) {
            marcada = !marcada;
        }
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void incrementarMinasAdyacentes() {
        minasAdyacentes++;
    }
}
