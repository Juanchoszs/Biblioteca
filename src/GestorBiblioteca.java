import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Estructura de
 * datos lineal distinta para cada necesidad de la biblioteca:
 *
 * - Lista (ArrayList): catalogo de libros, usuarios y prestamos activos.
 *   Necesitamos acceso indexado y recorrido frecuente para buscar por
 *   titulo/id, algo que una lista soporta mejor que una pila o cola.
 * - Pila (Deque usado como stack, LIFO): historial de movimientos. Sirve
 *   para responder "¿que paso mas recientemente?" (por ejemplo, deshacer
 *   el ultimo prestamo) sin recorrer todo el registro.
 * - Cola (Queue, FIFO): solicitudes de prestamo cuando no hay copias
 *   disponibles. El primer usuario en pedir el libro debe ser el primero
 *   en recibirlo cuando se libere una copia.
 */
public class GestorBiblioteca {

    private final List<Libro> catalogo = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Prestamo> prestamosActivos = new ArrayList<>();
    private final Deque<Prestamo> historial = new ArrayDeque<>();
    private final Queue<SolicitudPrestamo> colaEspera = new LinkedList<>();

    public void registrarLibro(Libro libro) {
        catalogo.add(libro);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Libro buscarLibroPorTitulo(String titulo) {
        for (Libro libro : catalogo) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        return null;
    }

    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equalsIgnoreCase(id)) {
                return usuario;
            }
        }
        return null;
    }

    /**
     * Intenta prestar un libro. Si no hay copias disponibles, el usuario
     * queda encolado y será atendido en orden de llegada al devolverse un
     * ejemplar.
     */
    public String prestarLibro(String idUsuario, String tituloLibro) {
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        if (usuario == null) {
            return "No existe un usuario con id " + idUsuario;
        }
        Libro libro = buscarLibroPorTitulo(tituloLibro);
        if (libro == null) {
            return "No existe el libro \"" + tituloLibro + "\"";
        }

        if (libro.getCantidadDisponible() <= 0) {
            colaEspera.add(new SolicitudPrestamo(usuario, tituloLibro));
            return "Sin copias disponibles. " + usuario.getNombre() + " fue puesto en la cola de espera.";
        }

        return ejecutarPrestamo(libro, usuario);
    }

    private String ejecutarPrestamo(Libro libro, Usuario usuario) {
        libro.disminuirDisponibilidad();
        Prestamo prestamo = new Prestamo(libro, usuario, LocalDate.now());
        prestamosActivos.add(prestamo);
        historial.push(prestamo);
        return "Préstamo registrado: " + prestamo;
    }

    /**
     * Devuelve un libro. Si hay solicitudes en espera, la primera de la
     * cola recibe automáticamente el ejemplar recién liberado.
     */
    public String devolverLibro(String idUsuario, String tituloLibro) {
        Prestamo prestamo = null;
        for (Prestamo p : prestamosActivos) {
            if (!p.isDevuelto()
                    && p.getUsuario().getId().equalsIgnoreCase(idUsuario)
                    && p.getLibro().getTitulo().equalsIgnoreCase(tituloLibro)) {
                prestamo = p;
                break;
            }
        }

        if (prestamo == null) {
            return "No se encontró un préstamo activo de \"" + tituloLibro + "\" para el usuario " + idUsuario;
        }

        prestamo.marcarDevuelto();
        prestamosActivos.remove(prestamo);
        prestamo.getLibro().aumentarDisponibilidad();
        historial.push(prestamo);

        StringBuilder resultado = new StringBuilder("Devolución registrada: " + prestamo);

        SolicitudPrestamo siguiente = atenderColaPara(prestamo.getLibro());
        if (siguiente != null) {
            String prestamoAutomatico = ejecutarPrestamo(prestamo.getLibro(), siguiente.getUsuario());
            resultado.append("\nCopia asignada automáticamente desde la cola de espera -> ").append(prestamoAutomatico);
        }

        return resultado.toString();
    }

    private SolicitudPrestamo atenderColaPara(Libro libro) {
        for (SolicitudPrestamo solicitud : colaEspera) {
            if (solicitud.getTituloLibro().equalsIgnoreCase(libro.getTitulo())) {
                colaEspera.remove(solicitud);
                return solicitud;
            }
        }
        return null;
    }

    public List<Libro> getCatalogo() {
        return catalogo;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Prestamo> getPrestamosActivos() {
        return prestamosActivos;
    }

    /** Devuelve el historial del más reciente al más antiguo (orden de la pila). */
    public List<Prestamo> getHistorial() {
        return new ArrayList<>(historial);
    }

    public List<SolicitudPrestamo> getColaEspera() {
        return new ArrayList<>(colaEspera);
    }
}
