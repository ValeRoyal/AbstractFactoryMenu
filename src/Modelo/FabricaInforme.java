package Modelo;

/**
 * Interfaz de la Fábrica Abstracta para la generación de informes modulares.
 */
public interface FabricaInforme {
    Encabezado crearEncabezado();
    Cuerpo crearCuerpo();
    PieDePagina crearPieDePagina();
}
