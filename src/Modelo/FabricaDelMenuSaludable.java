
package Modelo;

/**
 *
 * @author USUARIO
 */
public class FabricaDelMenuSaludable implements FabricaDelMenu{

    @Override
    public Entrada crearEntrada() {
        return new EntradaSaludable();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoPrincipalSaludable();
    }

    @Override
    public Postre crearPostre() {
        return new PostreSaludable();
    }

    @Override
    public Bebida crearBebida() {
        return new BebidaSaludable();
    }
    
}
