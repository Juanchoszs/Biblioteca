import java.util.List;
import java.util.Scanner;

/**
 * Interfaz de consola para interactuar con el GestorBiblioteca.
 */
public class Main {

    private static final String[] OPCIONES = {
            "1. Registrar libro",
            "2. Registrar usuario",
            "3. Prestar libro",
            "4. Devolver libro",
            "5. Listar catálogo",
            "6. Listar usuarios",
            "7. Listar préstamos activos",
            "8. Ver historial (pila, más reciente primero)",
            "9. Ver cola de espera",
            "0. Salir"
    };

    public static void main(String[] args) {
        GestorBiblioteca gestor = new GestorBiblioteca();
        Scanner scanner = new Scanner(System.in);
        cargarDatosDeEjemplo(gestor);

        boolean continuar = true;
        while (continuar) {
            InterfazConsola.mostrarMenu(OPCIONES);
            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    registrarLibro(gestor, scanner);
                    break;
                case "2":
                    registrarUsuario(gestor, scanner);
                    break;
                case "3":
                    prestarLibro(gestor, scanner);
                    break;
                case "4":
                    devolverLibro(gestor, scanner);
                    break;
                case "5":
                    listar("Catálogo de libros", gestor.getCatalogo());
                    break;
                case "6":
                    listar("Usuarios registrados", gestor.getUsuarios());
                    break;
                case "7":
                    listar("Préstamos activos", gestor.getPrestamosActivos());
                    break;
                case "8":
                    listar("Historial de movimientos", gestor.getHistorial());
                    break;
                case "9":
                    listar("Cola de espera", gestor.getColaEspera());
                    break;
                case "0":
                    continuar = false;
                    InterfazConsola.mostrarExito("¡Hasta luego!");
                    break;
                default:
                    InterfazConsola.mostrarError("Opción no válida.");
            }
        }

        scanner.close();
    }

    private static void registrarLibro(GestorBiblioteca gestor, Scanner scanner) {
        InterfazConsola.mostrarSeccion("Registrar libro");
        InterfazConsola.mostrarPrompt("Título: ");
        String titulo = scanner.nextLine();
        InterfazConsola.mostrarPrompt("Autor: ");
        String autor = scanner.nextLine();
        InterfazConsola.mostrarPrompt("Cantidad disponible: ");
        int cantidad = leerEntero(scanner);
        gestor.registrarLibro(new Libro(titulo, autor, cantidad));
        InterfazConsola.mostrarExito("Libro registrado correctamente.");
    }

    private static void registrarUsuario(GestorBiblioteca gestor, Scanner scanner) {
        InterfazConsola.mostrarSeccion("Registrar usuario");
        InterfazConsola.mostrarPrompt("Id de usuario: ");
        String id = scanner.nextLine();
        InterfazConsola.mostrarPrompt("Nombre: ");
        String nombre = scanner.nextLine();
        gestor.registrarUsuario(new Usuario(id, nombre));
        InterfazConsola.mostrarExito("Usuario registrado correctamente.");
    }

    private static void prestarLibro(GestorBiblioteca gestor, Scanner scanner) {
        InterfazConsola.mostrarSeccion("Prestar libro");
        InterfazConsola.mostrarPrompt("Id de usuario: ");
        String idUsuario = scanner.nextLine();
        InterfazConsola.mostrarPrompt("Título del libro: ");
        String titulo = scanner.nextLine();
        InterfazConsola.mostrarInfo(gestor.prestarLibro(idUsuario, titulo));
    }

    private static void devolverLibro(GestorBiblioteca gestor, Scanner scanner) {
        InterfazConsola.mostrarSeccion("Devolver libro");
        InterfazConsola.mostrarPrompt("Id de usuario: ");
        String idUsuario = scanner.nextLine();
        InterfazConsola.mostrarPrompt("Título del libro: ");
        String titulo = scanner.nextLine();
        InterfazConsola.mostrarInfo(gestor.devolverLibro(idUsuario, titulo));
    }

    private static int leerEntero(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            InterfazConsola.mostrarAviso("Valor no válido, se usará 0.");
            return 0;
        }
    }

    private static void listar(String titulo, List<?> elementos) {
        InterfazConsola.mostrarSeccion(titulo);
        if (elementos.isEmpty()) {
            InterfazConsola.mostrarVacio();
            return;
        }
        for (Object elemento : elementos) {
            System.out.println(elemento);
        }
    }

    private static void cargarDatosDeEjemplo(GestorBiblioteca gestor) {
        gestor.registrarLibro(new Libro("Cien años de soledad", "Gabriel García Márquez", 2));
        gestor.registrarLibro(new Libro("El Quijote", "Miguel de Cervantes", 1));
        gestor.registrarUsuario(new Usuario("U1", "Ana Pérez"));
        gestor.registrarUsuario(new Usuario("U2", "Luis Gómez"));
    }
}
