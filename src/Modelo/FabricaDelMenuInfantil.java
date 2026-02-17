
package Modelo;

/**
 *
 * @author USUARIO
 */
public class FabricaDelMenuInfantil implements FabricaDelMenu{
    @Override
    public Entrada crearEntrada() {
        return new EntradaInfantil();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoPrincipalInfantil();
    }

    @Override
    public Postre crearPostre() {
        return new PostreInfantil();
    }

    @Override
    public Bebida crearBebida() {
        return new BebidaInfantil();
    }
}
