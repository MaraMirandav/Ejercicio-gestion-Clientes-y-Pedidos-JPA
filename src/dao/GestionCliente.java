package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import model.Cliente;
import util.JpaUtil;

public class GestionCliente {
    // Constructor
    public GestionCliente() {
    }

    //CREATE: -------------------------------------------------------------------
    // Método para crear un cliente
    public void CreateCliente(Cliente cliente) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(cliente);
            System.out.printf("\nCliente creado correctamente: %s %s\n",
                            cliente.getNombre(), cliente.getApellido1());
            tx.commit();

        }catch(Exception e) {
            if(tx != null && tx.isActive())
                tx.rollback();
            System.err.println("\nError al crear el cliente: " + e.getMessage());
            e.printStackTrace();

        }finally {
            if(em != null){
                em.close();
            }
        }
    }

    //READ: -------------------------------------------------------------------
    // Método para obtener un cliente por su ID
    public void encontrarClientePorId(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try{
            Cliente cliente = em.find(Cliente.class, id);
            if(cliente != null){
                System.out.printf("\nCliente encontrado: %s %s\n",
                                cliente.getNombre(), cliente.getApellido1());
            }else{
                System.out.printf("\nNo se encontró el cliente con ID %d", id);
            }
        }catch(Exception e){
            System.err.println("\nError al encontrar el cliente: " + e.getMessage());
            e.printStackTrace();
        }finally {
            if(em != null){
                em.close();
            }
        }
    }

    // Método para listar todos los clientes
    public void listarClientes() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            List<Cliente> clientes = em.createNamedQuery("Cliente.findAll", Cliente.class).getResultList();

            if(!clientes.isEmpty()){
                System.out.println("\n--- Listado de clientes: ---");
                for(Cliente cliente : clientes) {
                    String nombreCompleto = cliente.getNombre() + " " + cliente.getApellido1() + " " + (cliente.getApellido2() != null ? cliente.getApellido2() : "");
                    int categoria = (cliente.getCategoria() != null) ? cliente.getCategoria() : 0;
                    System.out.printf("ID: %4d | Nombre: %-30s | Ciudad: %-15s | Categoría: %3d\n",
                                    cliente.getId(), nombreCompleto, cliente.getCiudad(), categoria);
                }
            }else {
                System.out.println("\nNo hay clientes registrados.");
            }
        }catch(Exception e) {
            System.err.println("\nError al listar los clientes: " + e.getMessage());
            e.printStackTrace();
        }finally {
            if(em != null){
                em.close();
            }
        }
    }

    // Método para obtener un cliente por su ID
    public Cliente getClienteById(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Cliente cliente = em.find(Cliente.class, id);
            if(cliente != null) {
                return cliente;
            }else {
                System.out.println("\nNo se encontró el cliente con ID " + id);
                return null;
            }
        }catch(Exception e) {
            System.err.println("\nError al obtener el cliente por ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // UPDATE: -------------------------------------------------------------------
    // Método para actualizar un cliente
    public void actualizarCliente(Cliente cliente) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            Cliente clienteEncontrado = em.find(Cliente.class, cliente.getId());
            if(clienteEncontrado != null) {
                em.merge(cliente);
                System.out.printf("\nCliente con ID %d actualizado correctamente: %s %s\n",
                                cliente.getId(), cliente.getNombre(), cliente.getApellido1());
            }else {
                System.out.println("\nNo se encontró el cliente con ID " + cliente.getId());
            }
            tx.commit();
        }catch(Exception e){
            if(tx != null && tx.isActive())
                tx.rollback();
            System.err.println("\nError al actualizar el cliente: " + e.getMessage());
            e.printStackTrace();
        }finally {
            if(em != null){
                em.close();
            }
        }
    }

    // DELETE: -------------------------------------------------------------------
    // Método para eliminar un cliente
    public void eliminarCliente(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            Cliente cliente = em.find(Cliente.class, id);
            if(cliente != null){
                em.remove(cliente);
                System.out.printf("\nCliente con ID %d eliminado correctamente: %s %s\n",
                                cliente.getId(),cliente.getNombre(), cliente.getApellido1());
            }else{
                System.out.println("\nNo se encontró el cliente con ID " + id);
            }
            tx.commit();
        }catch(Exception e){
            if(tx != null && tx.isActive())
                tx.rollback();
            System.err.println("\nError al eliminar el cliente: " + e.getMessage());
            e.printStackTrace();
        }finally {
            if(em != null){
                em.close();
            }
        }
    }
}

