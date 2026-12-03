
package controlador;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

import modelo.Juego;
import modelo.Casilla;
import modelo.AccionJuego;
import modelo.AccionDescubrir;
import modelo.AccionMarcar;

import vista.VistaConsola;
import persistencia.GuardarPartida;
import excepciones.CasillaYaDescubiertaException;

public class ControladorJuego {

    private Juego juego;
    private VistaConsola vista;
    private Scanner scanner;
    private GuardarPartida guardado;

    public ControladorJuego() {
        vista = new VistaConsola();
        scanner = new Scanner(System.in);
        guardado = new GuardarPartida();
    }

    public void iniciar() {

        vista.mostrarMensaje("===== BIENVENIDO A BUSCAMINAS =====");

        boolean partidaSeleccionada = false;

        while (!partidaSeleccionada) {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Nueva partida");
            System.out.println("2. Cargar partida guardada");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            String opcion = scanner.nextLine().trim();

            switch (opcion) {

                case "1":
                    System.out.print("Ingrese su nombre: ");
                    String nombre = scanner.nextLine().trim();

                    if (nombre.isEmpty()) {
                        nombre = "Jugador";
                    }

                    juego = new Juego(nombre);
                    partidaSeleccionada = true;
                    break;

                case "2":
                    try {
                        juego = guardado.cargar();
                        vista.mostrarMensaje(
                            "¡Partida cargada correctamente!"
                        );
                        partidaSeleccionada = true;

                    } catch (IOException e) {
                        vista.mostrarMensaje(
                            "No existe una partida guardada o no se pudo leer."
                        );

                    } catch (ClassNotFoundException e) {
                        vista.mostrarMensaje(
                            "Error al recuperar los datos de la partida."
                        );
                    }
                    break;

                case "3":
                    vista.mostrarMensaje("Gracias por jugar.");
                    return;

                default:
                    vista.mostrarMensaje("Opcion invalida.");
            }
        }

        while (!juego.estaTerminado()) {

            vista.mostrarTablero(juego.getTablero(), false);

            vista.mostrarMensaje(
                "Jugador: " + juego.getJugador().getNombre()
            );

            vista.mostrarMenu();

            String opcion = scanner.nextLine().trim();

            try {

                switch (opcion) {

                    case "1":
                        ejecutarAccion(new AccionDescubrir());
                        break;

                    case "2":
                        ejecutarAccion(new AccionMarcar());
                        break;

                    case "3":
                        guardar();
                        break;

                    case "4":
                        vista.mostrarMensaje("Gracias por jugar.");
                        return;

                    default:
                        vista.mostrarMensaje("Opcion invalida.");
                }

            } catch (CasillaYaDescubiertaException e) {

                vista.mostrarMensaje(e.getMessage());

            } catch (ArrayIndexOutOfBoundsException e) {

                vista.mostrarMensaje(
                    "Error: coordenada fuera del tablero."
                );

            } catch (InputMismatchException e) {

                vista.mostrarMensaje(
                    "Error: tipo de dato incorrecto."
                );
            }
        }

        vista.mostrarTablero(juego.getTablero(), true);
        vista.mostrarResultado(juego.esVictoria());
    }

    private void ejecutarAccion(AccionJuego accion)
            throws CasillaYaDescubiertaException {

        int[] coordenadas = solicitarCoordenadas();

        String resultado = accion.ejecutar(
            juego,
            coordenadas[0],
            coordenadas[1]
        );

        vista.mostrarMensaje(resultado);
    }

    private int[] solicitarCoordenadas() {

        while (true) {

            System.out.print("Ingrese coordenada (ejemplo A5): ");

            String entrada = scanner.nextLine()
                .trim().toUpperCase();

            if (entrada.matches("[A-J](10|[1-9])")) {

                int fila = entrada.charAt(0) - 'A';

                int columna = Integer.parseInt(
                    entrada.substring(1)
                ) - 1;

                return new int[]{fila, columna};
            }

            vista.mostrarMensaje(
                "Coordenada invalida. Utilice A1 hasta J10."
            );
        }
    }

    private void guardar() {

        try {
            guardado.guardar(juego);

            vista.mostrarMensaje(
                "Partida guardada correctamente."
            );

        } catch (IOException e) {
            vista.mostrarMensaje(
                "Error al guardar: " + e.getMessage()
            );
        }
    }
}
