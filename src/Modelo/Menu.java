
package Modelo;

/**
 *
 * @author USUARIO
 */
public class Menu {
    private Entrada entrada;
    private PlatoPrincipal platoPrincipal;
    private Bebida bebida;
    private Postre postre;

    public Menu(FabricaDelMenu fabricaDelMenu) {
        this.entrada = fabricaDelMenu.crearEntrada();
        this.platoPrincipal = fabricaDelMenu.crearPlatoPrincipal();
        this.bebida = fabricaDelMenu.crearBebida();
        this.postre = fabricaDelMenu.crearPostre();
    }
    
    public void consumirEntrada(){
        entrada.consumir();
    }
    
    public void consumirPlatoPrincipal(){
        platoPrincipal.consumir();
    }
    
    public void consumirPostre(){
        postre.consumir();
    }
    
    public void consumirBebida(){
        bebida.consumir();
    }
}
