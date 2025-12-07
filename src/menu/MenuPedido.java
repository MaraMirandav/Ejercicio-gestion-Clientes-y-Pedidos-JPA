package menu;

import java.util.Scanner;

public class MenuPedido {
    static Scanner sc = new Scanner(System.in);
    public static final String[] OpcionesMenuPedido = {
        "1.- Crear Pedido",
        "2.- Buscar Pedido",
        "3.- Listar todos los Pedidos",
        "4.- Actualizar datos Pedido",
        "5.- Eliminar Pedido",
        "6.- Volver"};

    //Opciones del menú de Pedidos
    public static int opcionMenuPedido() {
        int opcion;

        System.out.println("\n¡Bienvenido/a a gestión de pedidos! ¿Cómo te podemos ayudar?");
        for (String opcionMenu : OpcionesMenuPedido) {
            System.out.println(opcionMenu);
        }
        System.out.print("Indique la opción deseada --> ");
        opcion = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        return opcion;
    }

    //---------------------------------------------------------------------------
    public static void menuPedido() {
        boolean actualizado = false;
        do {
            int opcionMenuPedido = opcionMenuPedido();
            switch (opcionMenuPedido) {
                case 1: // Crear pedido
                    AccionesPedido.crearPedido();
                    break;
                case 2: // Buscar pedido por ID
                    AccionesPedido.buscarPedidoPorId();
                    break;
                case 3: // Listar todos los pedidos
                    AccionesPedido.listarPedidos();
                    break;
                case 4: // Actualizar datos pedido
                    AccionesPedido.actualizarPedido();
                    break;
                case 5: // Eliminar pedido
                    AccionesPedido.eliminarPedido();
                    break;
                case 6: // Volver
                    actualizado = true;
                    break;
                default: // Opción inválida
                    System.out.println("\nOpción inválida. Por favor, vuelva a intentarlo.");
                    break;
            }
        }while (!actualizado);
    }

    public static void main(String[] args) {
        menuPedido();
    }
}

