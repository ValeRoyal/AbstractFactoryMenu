package Modelo;

/**
 * Implementación concreta del pie de página para un informe de menú.
 */
public class PieDePaginaMenu implements PieDePagina {
    @Override
    public String generar() {
        return "==========================================\n" +
               "      ¡Gracias por su preferencia!\n" +
               "==========================================\n";
    }
}
