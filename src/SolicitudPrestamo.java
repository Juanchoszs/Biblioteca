/**
 * Solicitud de un usuario para un libro que no tenía copias disponibles.
 * Se encola en orden de llegada (FIFO) en GestorBiblioteca.
 */
public class SolicitudPrestamo {
    private Usuario usuario;
    private String tituloLibro;

    public SolicitudPrestamo(Usuario usuario, String tituloLibro) {
        this.usuario = usuario;
        this.tituloLibro = tituloLibro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    @Override
    public String toString() {
        return usuario.getNombre() + " espera por \"" + tituloLibro + "\"";
    }
}
