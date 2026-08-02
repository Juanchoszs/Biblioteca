import java.time.LocalDate;

/**
 * Representa un evento de préstamo o devolución, usado como registro
 * dentro del historial (pila) y de los préstamos activos (lista).
 */
public class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private LocalDate fecha;
    private boolean devuelto;

    public Prestamo(Libro libro, Usuario usuario, LocalDate fecha) {
        this.libro = libro;
        this.usuario = usuario;
        this.fecha = fecha;
        this.devuelto = false;
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public boolean isDevuelto() {
        return devuelto;
    }

    public void marcarDevuelto() {
        this.devuelto = true;
    }

    @Override
    public String toString() {
        String estado = devuelto ? "Devuelto" : "Prestado";
        return "[" + fecha + "] " + libro.getTitulo() + " -> " + usuario.getNombre() + " (" + estado + ")";
    }
}
