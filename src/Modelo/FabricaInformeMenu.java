package Modelo;

/**
 * Fábrica concreta para generar informes de menú.
 */
public class FabricaInformeMenu implements FabricaInforme {
    private String detalle;

    public FabricaInformeMenu(String detalle) {
        this.detalle = detalle;
    }

    @Override
    public Encabezado crearEncabezado() {
        return new EncabezadoMenu();
    }

    @Override
    public Cuerpo crearCuerpo() {
        return new CuerpoMenu(detalle);
    }

    @Override
    public PieDePagina crearPieDePagina() {
        return new PieDePaginaMenu();
    }
}
