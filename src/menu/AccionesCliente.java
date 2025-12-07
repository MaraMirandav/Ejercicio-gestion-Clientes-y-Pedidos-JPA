package menu;

import java.util.Scanner;

import dao.GestionCliente;
import model.Cliente;

public class AccionesCliente {
    static Scanner sc = new Scanner(System.in);
    static GestionCliente gesCliente = new GestionCliente();
    public static final String[] OpcionesActualizarCliente = {
        "1.- Modificar nombre",
        "2.- Modificar primer apellido",
        "3.- Modificar segundo apellido",
        "4.- Modificar ciudad",
        "5.- Modificar categoría",
        "6.- Volver"};

 // Opciones del submenú de actualización de clientes
    public static int opcionActualizarCliente() {
        int opcion;
        System.out.println("\nIndique la opción que desea actualizar --> ");
        for (String opcionActualizar : OpcionesActualizarCliente) {
            System.out.println(opcionActualizar);
        }
        System.out.print("Indique la opción deseada --> ");
        opcion = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        return opcion;
    }

    //---------------------------------------------------------------------------
    // Método para Crear un cliente
    public static void crearCliente() {
        System.out.println("\nIngrese los datos del nuevo/a cliente");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Primer apellido: ");
        String apellido1 = sc.nextLine();
        System.out.print("Segundo apellido: ");
        String apellido2 = sc.nextLine();
        System.out.print("Ciudad: ");
        String ciudad = sc.nextLine();
        System.out.print("Categoría: ");
        int categoria = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada

        Cliente cliente = new Cliente(nombre, apellido1, apellido2, ciudad, categoria);
        gesCliente.CreateCliente(cliente);
    }

    //---------------------------------------------------------------------------
    //Método para buscar un cliente por su ID
    public static void buscarClientePorId() {
        System.out.print("\nIngrese el ID del cliente a buscar: ");
        int id = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        gesCliente.encontrarClientePorId(id);
    }

    //---------------------------------------------------------------------------
    //Método para listar todos los clientes
    public static void listarClientes() {
        gesCliente.listarClientes();
    }

    //---------------------------------------------------------------------------
    //Método para actualizar un cliente
    public static void actualizarCliente() {
        System.out.print("\nIngrese el ID del cliente a actualizar: ");
        int id = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        Cliente cliente = gesCliente.getClienteById(id);
        if (cliente == null) return;
        boolean actualizado = false;
        do {

        int opcionActualizar = opcionActualizarCliente();
        switch (opcionActualizar) {
            case 1: // Modificar nombre
                System.out.print("\nIngrese el nuevo nombre: ");
                String nuevoNombre = sc.nextLine();
                cliente.setNombre(nuevoNombre);
                gesCliente.actualizarCliente(cliente);
                break;
            case 2: // Modificar primer apellido)
                System.out.print("\nIngrese el nuevo primer apellido: ");
                String nuevoApellido1 = sc.nextLine();
                cliente.setApellido1(nuevoApellido1);
                gesCliente.actualizarCliente(cliente);
                break;
            case 3: // Modificar segundo apellido
                System.out.print("\nIngrese el nuevo segundo apellido: ");
                String nuevoApellido2 = sc.nextLine();
                cliente.setApellido2(nuevoApellido2);
                gesCliente.actualizarCliente(cliente);
                break;
            case 4: // Modificar ciudad
                System.out.print("\nIngrese la nueva ciudad: ");
                String nuevaCiudad = sc.nextLine();
                cliente.setCiudad(nuevaCiudad);
                gesCliente.actualizarCliente(cliente);
                break;
            case 5: // Modificar categoría
                System.out.print("\nIngrese la nueva categoría: ");
                int nuevaCategoria = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer de entrada
                cliente.setCategoria(nuevaCategoria);
                gesCliente.actualizarCliente(cliente);
                break;
            case 6: // Volver
                actualizado = true;
                break;
            default:
                System.out.println("\nOpción inválida. Por favor, vuelva a intentarlo.");
                break;
            }
        }while(!actualizado);
    }

    //---------------------------------------------------------------------------
    //Método para eliminar un cliente
    public static void eliminarCliente() {
        System.out.print("\nIngrese el ID del cliente a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        gesCliente.eliminarCliente(id);
    }
}
