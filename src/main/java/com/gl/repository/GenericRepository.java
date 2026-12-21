package com.gl.repository;

import java.util.List;

public interface GenericRepository <T,ID>{
    void save(T entity);
    void update(T entity);
    void delete(T entity);
    T findById(Long id);
    List<T> findAll();
}
