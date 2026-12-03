
package modelo;

import excepciones.CasillaYaDescubiertaException;

/**
 * Clase abstracta que representa una accion del juego.
 */
public abstract class AccionJuego {

    public abstract String ejecutar(
        Juego juego,
        int fila,
        int columna
    ) throws CasillaYaDescubiertaException;

}
