package Modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Implementación concreta del encabezado para un informe de menú.
 */
public class EncabezadoMenu implements Encabezado {
    @Override
    public String generar() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        return "==========================================\n" +
               "       RESTAURANTE EL CHEFCITO - REPORTE\n" +
               "       Fecha: " + dtf.format(LocalDateTime.now()) + "\n" +
               "==========================================\n";
    }
}
