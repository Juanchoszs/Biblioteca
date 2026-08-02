public class InterfazConsola {

    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String CYAN = "\u001B[36m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";

    private static String aplicarColor(String color, String texto) {
        return color + texto + RESET;
    }

    public static void mostrarTitulo(String titulo) {
        System.out.println();
        System.out.println(aplicarColor(BOLD + CYAN, "=== " + titulo + " ==="));
    }

    public static void mostrarSeccion(String titulo) {
        System.out.println();
        System.out.println(aplicarColor(BOLD + YELLOW, "--- " + titulo + " ---"));
    }

    public static void mostrarMenu(String[] opciones) {
        mostrarTitulo("Sistema de Gestión de Biblioteca");
        for (String opcion : opciones) {
            System.out.println("  " + aplicarColor(CYAN, opcion));
        }
        mostrarPrompt("Seleccione una opción: ");
    }

    public static void mostrarPrompt(String mensaje) {
        System.out.print(aplicarColor(BOLD, mensaje));
    }

    public static void mostrarExito(String mensaje) {
        System.out.println(aplicarColor(GREEN, "✓ " + mensaje));
    }

    public static void mostrarAviso(String mensaje) {
        System.out.println(aplicarColor(YELLOW, "• " + mensaje));
    }

    public static void mostrarError(String mensaje) {
        System.out.println(aplicarColor(RED, "✗ " + mensaje));
    }

    public static void mostrarInfo(String mensaje) {
        System.out.println(aplicarColor(CYAN, mensaje));
    }

    public static void mostrarVacio() {
        System.out.println("(vacío)");
    }
}
