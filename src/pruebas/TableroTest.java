
package pruebas;

import modelo.Tablero;
import modelo.Casilla;

public class TableroTest {

    private static int aprobadas = 0;
    private static int fallidas = 0;

    public static void main(String[] args) {

        System.out.println("===== PRUEBAS UNITARIAS BUSCAMINAS =====");

        probar("Dimensiones del tablero", () -> {
            Tablero tablero = new Tablero();

            verificar(tablero.getFilas() == 10);
            verificar(tablero.getColumnas() == 10);
        });

        probar("Cantidad exacta de minas", () -> {
            Tablero tablero = new Tablero();
            int contador = 0;

            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    if (tablero.getCasilla(i, j).tieneMina()) {
                        contador++;
                    }
                }
            }

            verificar(contador == 10);
        });

        probar("Marcar y desmarcar casilla", () -> {
            Tablero tablero = new Tablero();
            Casilla casilla = tablero.getCasilla(0, 0);

            tablero.marcarCasilla(0, 0);
            verificar(casilla.estaMarcada());

            tablero.marcarCasilla(0, 0);
            verificar(!casilla.estaMarcada());
        });

        probar("Descubrir casilla segura", () -> {
            Tablero tablero = new Tablero();
            boolean encontrada = false;

            for (int i = 0; i < 10 && !encontrada; i++) {
                for (int j = 0; j < 10 && !encontrada; j++) {

                    Casilla casilla = tablero.getCasilla(i, j);

                    if (!casilla.tieneMina()) {
                        boolean resultado =
                                tablero.descubrirCasilla(i, j);

                        verificar(!resultado);
                        verificar(casilla.estaDescubierta());

                        encontrada = true;
                    }
                }
            }

            verificar(encontrada);
        });

        probar("Rechazar coordenadas inválidas", () -> {
            Tablero tablero = new Tablero();

            boolean excepcion = false;

            try {
                tablero.getCasilla(10, 0);
            } catch (IndexOutOfBoundsException e) {
                excepcion = true;
            }

            verificar(excepcion);
        });

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Pruebas aprobadas: " + aprobadas);
        System.out.println("Pruebas fallidas: " + fallidas);

        if (fallidas == 0) {
            System.out.println("TODAS LAS PRUEBAS APROBADAS.");
        }
    }

    private static void probar(String nombre, Runnable prueba) {

        try {
            prueba.run();
            aprobadas++;
            System.out.println("[OK] " + nombre);

        } catch (Throwable e) {
            fallidas++;
            System.out.println("[ERROR] " + nombre);
            System.out.println("Motivo: " + e.getMessage());
        }
    }

    private static void verificar(boolean condicion) {
        if (!condicion) {
            throw new AssertionError("La comprobacion no se cumplio.");
        }
    }
}
