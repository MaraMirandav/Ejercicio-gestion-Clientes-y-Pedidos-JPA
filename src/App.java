import java.util.Scanner;

import menu.MenuCliente;
import menu.MenuPedido;

public class App {
    static Scanner sc = new Scanner(System.in);
    public static final String[] OpcionesMenuPrincipal = {
        "1.- Gestionar Clientes",
        "2.- Gestionar Pedidos",
        "3.- Salir"};

    //---------------------------------------------------------------------------
    //Opciones del menú principal
    public static int opcionMenuPrincipal() {
        int opcion;

        System.out.println("\n¡Bienvenido/a! ¿Cómo te podemos ayudar? Indica la opción que deseas gestionar: ");
        for (String opcionMenu : OpcionesMenuPrincipal) {
            System.out.println(opcionMenu);
        }
        System.out.print("Indique la opción deseada --> ");
        opcion = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        return opcion;
    }

    //---------------------------------------------------------------------------
    public static void menuPrincipal() {
        boolean actualizado = false;
        do {
            int opcionMenuPrincipal = opcionMenuPrincipal();
            switch (opcionMenuPrincipal) {
                case 1: // Gestionar clientes
                    MenuCliente.menuCliente();
                    break;
                case 2: // Gestionar pedidos
                    MenuPedido.menuPedido();
                    break;
                case 3: // Salir
                    System.out.println("\n¡Hasta pronto!");
                    actualizado = true;
                    break;
                default: // Opción inválida
                    System.out.println("\nOpción inválida. Por favor, vuelva a intentarlo.");
                    break;
            }
        }while (!actualizado);
    }

    public static void main(String[] args) {
        menuPrincipal();
    }
}
