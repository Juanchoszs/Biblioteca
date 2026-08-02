/**
 * Representa un libro dentro del catálogo de la biblioteca.
 */
public class Libro {
    private String titulo;
    private String autor;
    private int cantidadDisponible;

    public Libro(String titulo, String autor, int cantidadDisponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.cantidadDisponible = cantidadDisponible;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void aumentarDisponibilidad() {
        cantidadDisponible++;
    }

    public void disminuirDisponibilidad() {
        cantidadDisponible--;
    }

    /**
     * Devuelve una representación de cadena del libro.
     *
     * @return una cadena que representa el libro
     */
    @Override
    public String toString() {
        return titulo + " - " + autor + " (Disponibles: " + cantidadDisponible + ")";
    }
}
