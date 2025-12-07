package menu;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Scanner;

import dao.GestionCliente;
import dao.GestionComercial;
import dao.GestionPedido;
import model.Cliente;
import model.Comercial;
import model.Pedido;

public class AccionesPedido {
    static Scanner sc = new Scanner(System.in);

    static GestionPedido gesPedido = new GestionPedido();
    static GestionCliente gesCliente = new GestionCliente();
    static GestionComercial gesComercial = new GestionComercial();

    public static final String[] OpcionesActualizarPedido = {
        "1.- Modificar total",
        "2.- Modificar fecha",
        "3.- Modificar ID cliente",
        "4.- Modificar ID comercial",
        "5.- Volver"};

 // Opciones del submenú de actualización de pedido
    public static int OpcionesActualizarPedido() {
        int opcion;
        System.out.println("\nIndique la opción que desea actualizar --> ");
        for (String opcionActualizar : OpcionesActualizarPedido) {
            System.out.println(opcionActualizar);
        }
        System.out.print("Indique la opción deseada --> ");
        opcion = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        return opcion;
    }

    //---------------------------------------------------------------------------
    // Método para Crear un pedido
    public static void crearPedido() {
        try {
            System.out.println("\nIngrese los datos del nuevo pedido");
            System.out.print("Total (€): ");
            double total = sc.nextDouble();
            sc.nextLine(); // Limpiar el buffer de entrada

            System.out.print("Fecha (dd/mm/aaaa): ");
            String fechaTexto = sc.nextLine();

            //Transformamos la fecha a formato Date
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date fecha = sdf.parse(fechaTexto);

            System.out.print("ID del cliente: ");
            int idCliente = sc.nextInt();

            //Obtenemos el cliente por su ID
            Cliente cliente = gesCliente.getClienteById(idCliente);
            if (cliente == null) return;

            System.out.print("ID del comercial: ");
            int idComercial = sc.nextInt();

            //Obtenemos el comercial por su ID
            Comercial comercial = gesComercial.getComercialById(idComercial);
            if (comercial == null) return;

            //Creamos el pedido
            Pedido pedido = new Pedido(total, fecha, cliente, comercial);
            gesPedido.createPedido(pedido);
        }catch(Exception e) {
            System.err.println("Error al crear el pedido: " + e.getMessage());
            e.printStackTrace();
        }
    }

    //---------------------------------------------------------------------------
    //Método para buscar un pedido por su ID
    public static void buscarPedidoPorId() {
        System.out.print("\nIngrese el ID del pedido a buscar: ");
        int id = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        gesPedido.encontrarPedidoPorId(id);
    }

    //---------------------------------------------------------------------------
    //Método para listar todos los pedidos
    public static void listarPedidos() {
        gesPedido.listarPedidos();
    }

    //---------------------------------------------------------------------------
    //Método para actualizar un pedido
    public static void actualizarPedido() {
        System.out.print("\nIngrese el ID del pedido a actualizar: ");
        int id = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        Pedido pedido = gesPedido.getPedidoById(id);
        if (pedido == null) return;
        boolean actualizado = false;
        do {

        int opcionActualizar = OpcionesActualizarPedido();
        switch (opcionActualizar) {
            case 1: // Modificar total
                System.out.print("\nIngrese el nuevo total(€): ");
                double nuevoTotal = sc.nextDouble();
                sc.nextLine(); // Limpiar el buffer de entrada
                pedido.setTotal(nuevoTotal);
                gesPedido.actualizarPedido(pedido);
                break;
            case 2: // Modificar fecha
                System.out.print("\nIngrese la nueva fecha (dd/mm/aaaa): ");
                String nuevaFechaTexto = sc.nextLine();
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                try {
                    Date nuevaFecha = sdf.parse(nuevaFechaTexto);
                    pedido.setFecha(nuevaFecha);
                    gesPedido.actualizarPedido(pedido);
                } catch (Exception e) {
                    System.err.println("Error, fecha con formato incorrecto: " + e.getMessage());
                    e.printStackTrace();
                }
                break;
            case 3: // Modificar cliente
                System.out.print("\nIngrese el ID del nuevo cliente asociado: ");
                int nuevoIdCliente = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer de entrada
                Cliente nuevoCliente = gesCliente.getClienteById(nuevoIdCliente);
                if (nuevoCliente == null) break;
                pedido.setCliente(nuevoCliente);
                gesPedido.actualizarPedido(pedido);
                break;
            case 4: // Modificar comercial
                System.out.print("\nIngrese el ID del nuevo comercial asociado: ");
                int nuevoIdComercial = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer de entrada
                Comercial nuevoComercial = gesComercial.getComercialById(nuevoIdComercial);
                if (nuevoComercial == null) break;
                pedido.setComercial(nuevoComercial);
                gesPedido.actualizarPedido(pedido);
                break;
            case 5: // Volver
                actualizado = true;
                break;
            default:
                System.out.println("\nOpción inválida. Por favor, vuelva a intentarlo.");
                break;
            }
        }while(!actualizado);
    }

    //---------------------------------------------------------------------------
    //Método para eliminar un pedido
    public static void eliminarPedido() {
        System.out.print("\nIngrese el ID del pedido a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        gesPedido.eliminarPedido(id);
    }
}
