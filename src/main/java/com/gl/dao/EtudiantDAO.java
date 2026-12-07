package com.gl.dao;

import com.gl.config.JPAConfig;
import com.gl.model.Etudiant;
import com.gl.repository.EtudiantRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

import java.util.List;

public class EtudiantDAO implements EtudiantRepository {
    @Override
    public void save(Etudiant etudiant) {
        EntityManager em = JPAConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(etudiant);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Etudiant findById(Long id) {
        EntityManager em = JPAConfig.getEntityManager();
        return em.find(Etudiant.class, id);
    }

    @Override
    public List<Etudiant> findAll() {
        EntityManager em = JPAConfig.getEntityManager();
        return em.createQuery("select e from Etudiant e",Etudiant.class)
                .getResultList();
    }

    @Override
    public void delete(Long id) {
        EntityManager em = JPAConfig.getEntityManager();
        em.getTransaction().begin();

        Etudiant etudiant = em.find(Etudiant.class, id);
        em.remove(etudiant);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(Etudiant etudiant) {
        EntityManager em = JPAConfig.getEntityManager();
        em.getTransaction().begin();
        em.merge(etudiant);
        em.getTransaction().commit();
        em.close();
    }
}
