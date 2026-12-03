
package modelo;

/**
 * Ejecuta la accion de marcar o desmarcar una casilla.
 */
public class AccionMarcar extends AccionJuego {

    @Override
    public String ejecutar(Juego juego, int fila, int columna) {

        Casilla casilla = juego.getTablero().getCasilla(fila, columna);

        if (casilla.estaDescubierta()) {
            return "No puedes marcar una casilla descubierta.";
        }

        juego.marcar(fila, columna);

        return "Marca actualizada.";
    }
}
