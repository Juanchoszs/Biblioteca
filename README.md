# Sistema de Gestión de Biblioteca — Etapa 1

Proyecto de la unidad 1 del curso de Estructura de Datos. Implementa un
sistema de gestión de biblioteca en Java usando estructuras de datos
lineales (listas, pilas, colas y arreglos).

## 1. Selección del enfoque

Se analizaron los requisitos del proyecto (catálogo de libros, registro de
usuarios, préstamos, devoluciones y espera cuando no hay copias
disponibles) y se seleccionó una estructura lineal distinta para cada
necesidad, según sus ventajas:

| Necesidad | Estructura elegida | Justificación |
|---|---|---|
| Catálogo de libros, usuarios y préstamos activos | **Lista** (`ArrayList`) | Se necesita buscar por título/id y recorrer todos los elementos con frecuencia; una lista ofrece acceso indexado y recorrido simple, sin las restricciones de acceso de una pila o cola. |
| Historial de movimientos (préstamos/devoluciones) | **Pila** (`ArrayDeque` usado como stack, LIFO) | Interesa saber qué ocurrió más recientemente (por ejemplo, para auditar o deshacer la última acción); una pila responde esa pregunta en tiempo constante. |
| Solicitudes de préstamo cuando un libro no tiene copias disponibles | **Cola** (`LinkedList` como `Queue`, FIFO) | Debe respetarse el orden de llegada: el primer usuario en pedir el libro debe ser el primero en recibirlo cuando se libere un ejemplar. |
| Opciones del menú de la interfaz de consola | **Arreglo** (`String[]`) | Es una colección fija y de tamaño conocido de antemano, ideal para un arreglo simple. |

## 2. Diseño de las estructuras

- **`Libro`**: título, autor y cantidad disponible. Expone métodos para
  aumentar/disminuir disponibilidad al prestar o devolver.
- **`Usuario`**: id y nombre, identifica a quien solicita préstamos.
- **`Prestamo`**: relaciona un `Libro` con un `Usuario`, guarda la fecha y
  si ya fue devuelto. Es el dato que viaja tanto en la lista de préstamos
  activos como en la pila de historial.
- **`SolicitudPrestamo`**: relaciona un `Usuario` con el título de un
  libro no disponible; es el dato que se encola.
- **`GestorBiblioteca`**: contiene las cuatro estructuras y toda la lógica
  de negocio (registrar, prestar, devolver, atender la cola de espera).
- **`Main`**: interfaz de consola (menú con `Scanner`) que usa el
  `GestorBiblioteca`.

## 3. Implementación

Ubicada en `src/`:

- `Libro.java`, `Usuario.java` — modelos base.
- `Prestamo.java`, `SolicitudPrestamo.java` — modelos de eventos.
- `GestorBiblioteca.java` — lista de catálogo/usuarios/préstamos activos,
  pila de historial y cola de espera, con las operaciones:
  - `registrarLibro`, `registrarUsuario`
  - `buscarLibroPorTitulo`, `buscarUsuarioPorId`
  - `prestarLibro` (encola si no hay disponibilidad)
  - `devolverLibro` (libera el ejemplar y atiende automáticamente la cola
    de espera si corresponde)
  - getters para exponer catálogo, usuarios, préstamos activos, historial
    y cola de espera a la interfaz.
- `Main.java` — menú de consola con las opciones de registrar, prestar,
  devolver y listar cada estructura.

## 4. Interfaz de usuario

Interfaz de consola simple (`Main.java`) con un menú numerado que permite:

1. Registrar libro
2. Registrar usuario
3. Prestar libro
4. Devolver libro
5. Listar catálogo
6. Listar usuarios
7. Listar préstamos activos
8. Ver historial (orden de la pila, más reciente primero)
9. Ver cola de espera
0. Salir

Al iniciar, se cargan datos de ejemplo (2 libros y 2 usuarios) para poder
probar el sistema de inmediato.

## 5. Pruebas y depuración

Casos probados manualmente ejecutando el programa:

- Préstamo exitoso cuando hay copias disponibles → se descuenta
  disponibilidad, se agrega a préstamos activos y al historial (pila).
- Préstamo cuando **no** hay copias disponibles → el usuario queda en la
  cola de espera en vez de fallar.
- Devolución de un libro con solicitudes pendientes → el ejemplar se
  asigna automáticamente al primer usuario de la cola (FIFO).
- Devolución sin préstamo activo correspondiente → mensaje de error
  controlado, sin excepciones.
- Historial (`opción 8`) muestra los movimientos del más reciente al más
  antiguo, confirmando el comportamiento LIFO de la pila.

## Entorno y ejecución

- **JDK**: Eclipse Temurin 21 (LTS).
- **Compilar**: `javac -d out src\*.java`
- **Ejecutar**: `java -cp out Main`

Los archivos `.class` generados se ubican en `out/`, separados del código
fuente en `src/`.
# Biblioteca
# Video de prueba funcionamiento

https://github.com/user-attachments/assets/f217d00c-7445-407c-a34c-c51df2b2d906






