
package modelo;

import excepciones.CasillaYaDescubiertaException;

/**
 * Accion encargada de descubrir una casilla.
 */
public class AccionDescubrir extends AccionJuego {

    @Override
    public String ejecutar(Juego juego, int fila, int columna)
            throws CasillaYaDescubiertaException {

        Casilla casilla = juego.getTablero().getCasilla(fila, columna);

        if (casilla.estaDescubierta()) {
            throw new CasillaYaDescubiertaException(
                "Esta casilla ya fue descubierta."
            );
        }

        if (casilla.estaMarcada()) {
            return "La casilla tiene una bandera. Retira la marca primero.";
        }

        boolean mina = juego.descubrir(fila, columna);

        if (mina) {
            return "¡Has encontrado una mina!";
        }

        return "Casilla descubierta correctamente.";
    }

}
