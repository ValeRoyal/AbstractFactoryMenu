package Control;

import Modelo.FabricaDelMenu;
import Modelo.FabricaDelMenuGourmet;
import Modelo.FabricaDelMenuInfantil;
import Modelo.FabricaDelMenuSaludable;
import Modelo.FabricaDelMenuVegetariano;
import Modelo.FabricaInforme;
import Modelo.FabricaInformeMenu;
import Modelo.Menu;
import java.util.Scanner;

/**
 *
 * @author Valen Aguilar
 */
public class ControlPrincipal {

    private Scanner leer;

    public ControlPrincipal() {
        leer = new Scanner(System.in);
        System.out.println("WELCOME TO...\nRESTAURANT THE RATATUILLE, EL CHEFCITO");
        elegirMenu();
    }

    public void elegirMenu() {

        FabricaDelMenu fabrica = null;
        int tipomenu;

        do {
            System.out.println("""
        Seleccione el numero de menu que desea:
        1. Menu Infantil
        2. Menu Saludable
        3. Menu Vegetariano
        4. Menu Gourmet
        """);

            tipomenu = leer.nextInt();

            switch (tipomenu) {
                case 1:
                    System.out.println("Has eleccionado Menu Infantil.");
                    fabrica = new FabricaDelMenuInfantil();
                    break;

                case 2:
                    System.out.println("Has eleccionado Menu Saludable.");
                    fabrica = new FabricaDelMenuSaludable();
                    break;

                case 3:
                    System.out.println("Has eleccionado Menu Vegetariano.");
                    fabrica = new FabricaDelMenuVegetariano();
                    break;

                case 4:
                    System.out.println("Has eleccionado Menu Gourmet.");
                    fabrica = new FabricaDelMenuGourmet();
                    break;

                default:
                    System.out.println("Opcion no valida. Intenta nuevamente.");
            }

        } while (tipomenu < 1 || tipomenu > 4);

        Menu menu = new Menu(fabrica);
        consumirMenu(menu, tipomenu);
    }

    public void consumirMenu(Menu menu, int tipomenu) {

        boolean entradaConsumida = false;
        boolean platoConsumido = false;
        boolean bebidaConsumida = false;
        boolean postreConsumido = false;

        int opcion;
        
        //Profe, aclaro aquí no es el menu de opcines se repite muchas veces sino que
        //si el cliente no se come todo no se rompe el ciclo sino hasta que se coma todo o en su defecto que por sí mismo le de salir
        //Porque pues imagíate pediste todo el menu y con pedir una de todas las cosas ya te sacar
        //No, pues eso así es robo
        
        do {
            System.out.println("""
        \n¿Que deseas consumir?
        1. Entrada
        2. Plato Principal
        3. Bebida
        4. Postre
        5. Todo el menu
        6. Salir
        """);

            opcion = leer.nextInt();

            switch (opcion) {

                case 1:
                    if (!entradaConsumida) {
                        menu.consumirEntrada();
                        entradaConsumida = true;
                    } else {
                        System.out.println("Ups, ya te comiste la entrada.");
                    }
                    break;

                case 2:
                    if (!platoConsumido) {
                        menu.consumirPlatoPrincipal();
                        platoConsumido = true;
                    } else {
                        System.out.println("Ups, ya te comiste el plato principal.");
                    }
                    break;

                case 3:
                    if (!bebidaConsumida) {
                        menu.consumirBebida();
                        bebidaConsumida = true;
                    } else {
                        System.out.println("Ups, ya te comiste la bebida.");
                    }
                    break;

                case 4:
                    if (!postreConsumido) {
                        menu.consumirPostre();
                        postreConsumido = true;
                    } else {
                        System.out.println("Ups, ya te comiste el postre.");
                    }
                    break;

                case 5:
                    if (!entradaConsumida) {
                        menu.consumirEntrada();
                        entradaConsumida = true;
                    }
                    if (!platoConsumido) {
                        menu.consumirPlatoPrincipal();
                        platoConsumido = true;
                    }
                    if (!bebidaConsumida) {
                        menu.consumirBebida();
                        bebidaConsumida = true;
                    }
                    if (!postreConsumido) {
                        menu.consumirPostre();
                        postreConsumido = true;
                    }
                    break;

                case 6:
                    System.out.println("Gracias por visitarnos. Espero el menu haya sido de su agrado querido cliente.");
                    break;

                default:
                    System.out.println("Opcion invalida. Debes seleccionar alguna opción del 1 al 6.");
            }

        } while (opcion != 6 && (!entradaConsumida || !platoConsumido || !bebidaConsumida || !postreConsumido));

        System.out.println("\nHas terminado tu menu.");
        generarInforme(tipomenu);
    }

    private void generarInforme(int tipo) {
        String nombreMenu = switch (tipo) {
            case 1 -> "Infantil";
            case 2 -> "Saludable";
            case 3 -> "Vegetariano";
            case 4 -> "Gourmet";
            default -> "Desconocido";
        };

        // Uso del Sistema de Generación de Informes Modulares
        FabricaInforme fabricaInforme = new FabricaInformeMenu("Menu consumido: " + nombreMenu);

        String reporte = fabricaInforme.crearEncabezado().generar() +
                         fabricaInforme.crearCuerpo().generar() +
                         fabricaInforme.crearPieDePagina().generar();

        System.out.println("\n--- INFORME GENERADO POR EL SISTEMA MODULAR ---");
        System.out.println(reporte);
    }

}
