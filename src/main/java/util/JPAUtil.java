package util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    // Instancia única de la fábrica (Singleton)
    private static final EntityManagerFactory factory;

    // El bloque estático se ejecuta solo una vez al cargar la clase en memoria
    static {
        try {
            // Debe coincidir exactamente con el 'name' de tu persistence-unit
            factory = Persistence.createEntityManagerFactory("proyFinal");
        } catch (Throwable ex) {
            System.err.println("Error inicializando el EntityManagerFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Método público para obtener conexiones (EntityManager) en los DAOs / Servlets
    public static EntityManager getEntityManager() {
        return factory.createEntityManager();
    }

    // Método para cerrar la fábrica de forma limpia al apagar el servidor
    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}
//Samuel Monroy - Nicolas Amaya - Brandon Romero - Esteban Abello