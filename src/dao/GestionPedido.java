package dao;

import java.text.SimpleDateFormat;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import model.Pedido;
import util.JpaUtil;

public class GestionPedido {
    // Constructor
    public GestionPedido() {
    }

    //CREATE: -------------------------------------------------------------------
    // Método para crear un Pedido
    public void createPedido(Pedido pedido) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(pedido);
            System.out.printf("\nPedido con ID %d creado correctamente",pedido.getId());
            tx.commit();

        }catch(Exception e) {
            if(tx != null && tx.isActive())
                tx.rollback();
            System.err.println("\nError al crear el pedido: " + e.getMessage());
            e.printStackTrace();

        }finally {
            if(em != null){
                em.close();
            }
        }
    }

    //READ: -------------------------------------------------------------------
    // Método para obtener un pedido por su ID
    public void encontrarPedidoPorId(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try{
            Pedido pedido = em.find(Pedido.class, id);
            if(pedido != null){
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                String fechaFormateada = (pedido.getFecha() != null) ? sdf.format(pedido.getFecha()) : "Sin fecha";

                System.out.printf("\nPedido encontrado: Con ID %d, TOTAL: %.2f, FECHA: %s\n",
                                pedido.getId(), pedido.getTotal(),fechaFormateada);
            }else{
                System.out.printf("\nNo se encontró el pedido con ID %d", id);
            }
        }catch(Exception e){
            System.err.println("\nError al encontrar el pedido: " + e.getMessage());
            e.printStackTrace();
        }finally {
            if(em != null){
                em.close();
            }
        }
    }

    // Método para listar todos los pedidos
    public void listarPedidos() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            List<Pedido> pedidos = em.createNamedQuery("Pedido.findAll", Pedido.class).getResultList();

            if(!pedidos.isEmpty()){
                System.out.println("\n--- Listado de Pedidos: ---");
                for(Pedido pedido : pedidos) {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    String fechaFormateada = (pedido.getFecha() != null) ? sdf.format(pedido.getFecha()) : "Sin fecha";

                    String nombreCompletoCliente = pedido.getCliente().getNombre() + " " + pedido.getCliente().getApellido1();
                    String nombreCompletoComercial = pedido.getComercial().getNombre() + " " + pedido.getComercial().getApellido1();

                    System.out.printf("ID: %4d | Total: € %-8.2f | Fecha: %-15s | Cliente: %-20s | Comercial: %-20s\n",
                                    pedido.getId(), pedido.getTotal(), fechaFormateada, nombreCompletoCliente, nombreCompletoComercial);
                }
            }else {
                System.out.println("\nNo hay pedidos registrados.");
            }
        }catch(Exception e) {
            System.err.println("\nError al listar los pedidos: " + e.getMessage());
            e.printStackTrace();
        }finally {
            if(em != null){
                em.close();
            }
        }
    }

    // Método para obtener un pedido por su ID
    public Pedido getPedidoById(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Pedido pedido = em.find(Pedido.class, id);
            if(pedido != null) {
                return pedido;
            }else {
                System.out.println("\nNo se encontró el pedido con ID " + id);
                return null;
            }
        }catch(Exception e) {
            System.err.println("\nError al obtener el pedido por ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // UPDATE: -------------------------------------------------------------------
    // Método para actualizar un Pedido
    public void actualizarPedido(Pedido pedido) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            Pedido pedidoEncontrado = em.find(Pedido.class, pedido.getId());
            if(pedidoEncontrado != null) {
                em.merge(pedido);
                System.out.printf("\nPedido con ID %d actualizado correctamente\n", pedido.getId());
            }else {
                System.out.println("\nNo se encontró el pedido con ID " + pedido.getId());
            }
            tx.commit();
        }catch(Exception e){
            if(tx != null && tx.isActive())
                tx.rollback();
            System.err.println("\nError al actualizar el pedido: " + e.getMessage());
            e.printStackTrace();
        }finally {
            if(em != null){
                em.close();
            }
        }
    }

    // DELETE: -------------------------------------------------------------------
    // Método para eliminar un pedido
    public void eliminarPedido(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            Pedido pedido = em.find(Pedido.class, id);
            if(pedido != null){
                em.remove(pedido);
                System.out.printf("\nPedido con ID %d eliminado correctamente\n", pedido.getId());
            }else{
                System.out.println("\nNo se encontró el cliente con ID " + id);
            }
            tx.commit();
        }catch(Exception e){
            if(tx != null && tx.isActive())
                tx.rollback();
            System.err.println("\nError al eliminar el pedido: " + e.getMessage());
            e.printStackTrace();
        }finally {
            if(em != null){
                em.close();
            }
        }
    }
}
