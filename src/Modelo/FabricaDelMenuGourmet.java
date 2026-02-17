
package Modelo;

/**
 *
 * @author USUARIO
 */
public class FabricaDelMenuGourmet implements FabricaDelMenu{
    @Override
    public Entrada crearEntrada() {
        return new EntradaGourmet();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoPrincipalGourmet();
    }

    @Override
    public Postre crearPostre() {
        return new PostreGourmet();
    }

    @Override
    public Bebida crearBebida() {
        return new BebidaGourmet();
    }
}
