package com.gl.repository;

import com.gl.config.JPAConfig;
import jakarta.persistence.EntityManager;

import java.util.List;

public abstract class GenericImplementation<T, ID> implements GenericRepository<T,ID>{
    Class<T> entityClass;
    public GenericImplementation(Class<T> entityClass) {
        this.entityClass = entityClass;
    }
    @Override
    public void save(T entity) {
        EntityManager em = JPAConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(T entity) {
        EntityManager em = JPAConfig.getEntityManager();
        em.getTransaction().begin();
        em.merge(entity);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(T entity) {
        EntityManager em = JPAConfig.getEntityManager();
        em.getTransaction().begin();
        em.remove(entity);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public T findById(Long id) {
        EntityManager em = JPAConfig.getEntityManager();
        return em.find(entityClass, id);
    }

    @Override
    public List<T> findAll() {
        EntityManager em = JPAConfig.getEntityManager();
        String jpql = "select t from "+entityClass.getName()+" t";
        return em.createQuery(jpql,entityClass).getResultList();
    }
}
