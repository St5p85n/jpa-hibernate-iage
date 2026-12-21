package com.gl.dao;

import com.gl.config.JPAConfig;
import com.gl.model.Etudiant;
import com.gl.repository.EtudiantRepository;
import com.gl.repository.GImplementaTion2;
import jakarta.persistence.EntityManager;

import java.util.List;

public class EtudiantDAO extends GImplementaTion2<Etudiant,Long> {

    public EtudiantDAO(Class<Etudiant> entityClass) {
        super(entityClass);
    }
    public List<Etudiant> findAll2() {
        EntityManager em = JPAConfig.getEntityManager();
        return  em.createNamedQuery("Etudiant.getAll",Etudiant.class).getResultList();
    }
}
