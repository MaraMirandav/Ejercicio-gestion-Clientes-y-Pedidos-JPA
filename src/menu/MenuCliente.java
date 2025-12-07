package menu;

import java.util.Scanner;

public class MenuCliente {
    static Scanner sc = new Scanner(System.in);
    public static final String[] OpcionesMenuCliente = {
        "1.- Crear Cliente",
        "2.- Buscar cliente",
        "3.- Listar todos los clientes",
        "4.- Actualizar datos cliente",
        "5.- Eliminar cliente",
        "6.- Volver"};

    //Opciones del menú de clientes
    public static int opcionMenuCliente() {
        int opcion;

        System.out.println("\n¡Bienvenido/a a gestión de clientes! ¿Cómo te podemos ayudar?");
        for (String opcionMenu : OpcionesMenuCliente) {
            System.out.println(opcionMenu);
        }
        System.out.print("Indique la opción deseada --> ");
        opcion = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        return opcion;
    }

    //---------------------------------------------------------------------------
    public static void menuCliente() {
        boolean actualizado = false;
        do {
            int opcionMenuCliente = opcionMenuCliente();
            switch (opcionMenuCliente) {
                case 1: // Crear cliente
                    AccionesCliente.crearCliente();
                    break;
                case 2: // Buscar cliente por ID
                    AccionesCliente.buscarClientePorId();
                    break;
                case 3: // Listar todos los clientes
                    AccionesCliente.listarClientes();
                    break;
                case 4: // Actualizar datos cliente
                    AccionesCliente.actualizarCliente();
                    break;
                case 5: // Eliminar cliente
                    AccionesCliente.eliminarCliente();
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
        menuCliente();
    }
}