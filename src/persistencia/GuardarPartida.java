
package persistencia;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

import modelo.Juego;

public class GuardarPartida {

    private static final String RUTA = "partida.dat";

    public void guardar(Juego juego) throws IOException {

        try (ObjectOutputStream salida =
                new ObjectOutputStream(new FileOutputStream(RUTA))) {

            salida.writeObject(juego);
        }
    }

    public Juego cargar() throws IOException, ClassNotFoundException {

        try (ObjectInputStream entrada =
                new ObjectInputStream(new FileInputStream(RUTA))) {

            return (Juego) entrada.readObject();
        }
    }
}
