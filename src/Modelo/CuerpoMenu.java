package Modelo;

/**
 * Implementación concreta del cuerpo para un informe de menú.
 */
public class CuerpoMenu implements Cuerpo {
    private String detalleMenu;

    public CuerpoMenu(String detalleMenu) {
        this.detalleMenu = detalleMenu;
    }

    @Override
    public String generar() {
        return "Detalle del Consumo:\n" + detalleMenu + "\n";
    }
}
