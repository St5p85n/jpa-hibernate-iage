package com.gl.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAConfig {
    private static EntityManagerFactory emf = Persistence
            .createEntityManagerFactory("ISIUnit") ;
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    public static void closeEntityManager() {
        emf.close();
    }
}
