
package vista;

import modelo.Tablero;
import modelo.Casilla;

public class VistaConsola {

    public void mostrarMenu() {
        System.out.println("\n========== BUSCAMINAS ==========");
        System.out.println("1. Descubrir casilla");
        System.out.println("2. Marcar / desmarcar mina");
        System.out.println("3. Guardar partida");
        System.out.println("4. Salir");
        System.out.println("================================");
        System.out.print("Seleccione una opcion: ");
    }

    public void mostrarTablero(Tablero tablero, boolean revelarMinas) {

        System.out.println("\n       TABLERO DE BUSCAMINAS");
        System.out.print("    ");

        for (int j = 1; j <= tablero.getColumnas(); j++) {
            System.out.printf("%3d", j);
        }

        System.out.println();

        for (int i = 0; i < tablero.getFilas(); i++) {

            System.out.printf("%3c ", 'A' + i);

            for (int j = 0; j < tablero.getColumnas(); j++) {

                Casilla casilla = tablero.getCasilla(i, j);
                String simbolo;

                if (casilla.estaMarcada() && !casilla.estaDescubierta()) {
                    simbolo = "F";
                } else if (!casilla.estaDescubierta()) {
                    simbolo = (revelarMinas && casilla.tieneMina())
                            ? "X" : "#";
                } else if (casilla.tieneMina()) {
                    simbolo = "X";
                } else if (casilla.getMinasAdyacentes() == 0) {
                    simbolo = "V";
                } else {
                    simbolo = String.valueOf(casilla.getMinasAdyacentes());
                }

                System.out.printf("%3s", simbolo);
            }

            System.out.println();
        }

        System.out.println("\n# = Cubierta | X = Mina | F = Bandera | V = Vacia");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println("\n" + mensaje);
    }

    public void mostrarResultado(boolean victoria) {

        if (victoria) {
            System.out.println("\n¡FELICIDADES! HAS GANADO.");
        } else {
            System.out.println("\n¡BOOM! HAS PERDIDO.");
        }
    }
}
