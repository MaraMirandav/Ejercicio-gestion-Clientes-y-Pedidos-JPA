package dao;

import javax.persistence.EntityManager;

import model.Comercial;
import util.JpaUtil;

public class GestionComercial {
    // Constructor
    public GestionComercial() {
    }

    //READ: -------------------------------------------------------------------
    //Método para obtener un comercial por su ID
    public Comercial getComercialById(int id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Comercial comercial = em.find(Comercial.class, id);
            if(comercial != null) {
                return comercial;
            }else {
                System.out.println("\nNo se encontró el comercial con ID " + id);
                return null;
            }
        }catch(Exception e) {
            System.err.println("\nError al obtener el comercial por ID: " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

}
