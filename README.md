
# BUSCAMINAS - Programación Orientada a Objetos

## 1. Descripción del proyecto

Buscaminas es un juego desarrollado en Java para ejecutarse en consola, como parte del examen práctico de Programación Orientada a Objetos.

El objetivo consiste en descubrir todas las casillas que no contienen minas, evitando seleccionar aquellas que contienen explosivos.

El proyecto aplica conceptos de programación orientada a objetos, organización por paquetes, patrón MVC, herencia, polimorfismo, manejo de excepciones y persistencia de datos.

## 2. Características del juego

- Tablero de 10 filas por 10 columnas.
- Distribución aleatoria de 10 minas.
- Cálculo de minas adyacentes, incluyendo diagonales.
- Descubrimiento recursivo de casillas vacías.
- Posibilidad de marcar y desmarcar casillas.
- Victoria al descubrir todas las casillas seguras.
- Derrota al descubrir una mina.
- Visualización del tablero durante la partida.
- Guardar y cargar partidas.
- Registro del nombre, puntuación y movimientos del jugador.

## 3. Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: Eclipse IDE.
- Persistencia: serialización de objetos.
- Control de versiones: Git y GitHub.
- Pruebas: clase de pruebas automatizadas TableroTest.

## 4. Estructura del proyecto

El proyecto está organizado en los siguientes paquetes:

### modelo

Contiene las clases principales del juego:

- Casilla: representa cada espacio del tablero.
- Tablero: administra las casillas, las minas y la lógica de descubrimiento.
- Jugador: almacena la información y estadísticas del jugador.
- Juego: controla el estado general de la partida.
- AccionJuego: clase abstracta que define las acciones del juego.
- AccionDescubrir: implementa la acción de descubrir casillas.
- AccionMarcar: implementa la acción de marcar o desmarcar casillas.

### vista

- VistaConsola: muestra el tablero, los mensajes, el menú y los resultados.

### controlador

- ControladorJuego: coordina la interacción entre el modelo y la vista.

### persistencia

- GuardarPartida: permite guardar y recuperar el estado de una partida mediante serialización.

### excepciones

- CasillaYaDescubiertaException: excepción personalizada para controlar intentos de descubrir casillas que ya fueron descubiertas.

### pruebas

- TableroTest: contiene pruebas automatizadas para verificar funcionalidades del tablero.

### main

- Main: contiene el punto de entrada de la aplicación.

## 5. Programación Orientada a Objetos

### Clases y objetos

Se crearon clases que representan los componentes principales del juego, permitiendo distribuir las responsabilidades de manera organizada.

### Encapsulamiento

Los atributos de las clases se mantienen privados y se accede a ellos mediante métodos públicos.

### Herencia

Se implementó la clase abstracta AccionJuego como clase base.

Las clases AccionDescubrir y AccionMarcar heredan de ella y proporcionan implementaciones propias del método ejecutar().

### Polimorfismo

El controlador utiliza referencias del tipo AccionJuego para ejecutar diferentes acciones.

De esta manera, una misma operación permite trabajar con AccionDescubrir o AccionMarcar.

### Asociación y dependencias

Juego se relaciona con Tablero y Jugador. Tablero administra una matriz de objetos Casilla.

El controlador utiliza la vista, el modelo y la clase de persistencia para coordinar el funcionamiento de la aplicación.

## 6. Patrón MVC

Se aplicó el patrón Modelo-Vista-Controlador:

- Modelo: contiene las clases Juego, Tablero, Casilla, Jugador y las acciones.
- Vista: presenta los elementos del juego mediante VistaConsola.
- Controlador: administra las opciones del usuario y coordina las operaciones mediante ControladorJuego.

Esta organización separa la lógica del juego de su presentación y control.

## 7. Manejo de excepciones

Se contempla el manejo de:

- InputMismatchException para entradas de tipo incorrecto.
- ArrayIndexOutOfBoundsException para coordenadas fuera del tablero.
- CasillaYaDescubiertaException como excepción personalizada.

Estas excepciones permiten controlar situaciones que pueden interrumpir el funcionamiento normal del juego.

## 8. Persistencia de datos

Se implementó la serialización de objetos para guardar el estado de la partida.

El jugador puede guardar una partida y posteriormente cargarla para continuar desde el estado almacenado.

Las clases que forman parte del estado serializado implementan Serializable.

## 9. Técnica de código limpio: KISS

Se aplicó el principio KISS (Keep It Simple), procurando mantener una estructura sencilla y comprensible.

Se organizaron las responsabilidades en clases y paquetes, evitando concentrar toda la lógica del programa en una sola clase.

También se utilizaron métodos específicos para facilitar la lectura y el mantenimiento del código.

## 10. Pruebas automatizadas

Se desarrolló la clase TableroTest para comprobar diferentes funcionalidades.

Las pruebas implementadas verifican:

1. Las dimensiones del tablero.
2. La cantidad exacta de minas.
3. La posibilidad de marcar y desmarcar casillas.
4. El descubrimiento de una casilla segura.
5. El rechazo de coordenadas inválidas.

Las cinco pruebas fueron ejecutadas y aprobadas.

## 11. Diagrama UML

El diagrama de clases se encuentra en el archivo DIAGRAMA_UML.md.

Representa las clases, atributos, métodos y relaciones del sistema, incluyendo herencia, polimorfismo, asociaciones y dependencias.

## 12. Instrucciones de ejecución

1. Abrir Eclipse IDE.
2. Importar o abrir el proyecto BuscaminasPOO.
3. Verificar que los paquetes y clases estén correctamente configurados.
4. Abrir la clase Main.java.
5. Ejecutar el programa como Java Application.
6. Utilizar el menú de consola para iniciar o cargar una partida.

## 13. Opciones del juego

Menú principal:

1. Nueva partida.
2. Cargar partida guardada.
3. Salir.

Menú durante la partida:

1. Descubrir casilla.
2. Marcar casilla.
3. Guardar partida.
4. Salir.

Las coordenadas se introducen utilizando letras de A hasta J y números del 1 al 10.

## 14. Control de versiones

El proyecto utiliza Git y GitHub para almacenar el código fuente y gestionar los cambios realizados durante su desarrollo.

Repositorio GitHub:

https://github.com/cmatin720-design/BuscaminasPOO

## 15. Conclusión

El desarrollo de Buscaminas permitió aplicar los fundamentos de Programación Orientada a Objetos mediante la creación de clases, encapsulamiento, herencia, polimorfismo y relaciones entre objetos.

También se implementó el patrón MVC, el manejo de excepciones, la persistencia mediante serialización y pruebas automatizadas para verificar el funcionamiento de diferentes componentes.

El proyecto integra los conceptos estudiados en la asignatura en una aplicación funcional desarrollada en Java.
