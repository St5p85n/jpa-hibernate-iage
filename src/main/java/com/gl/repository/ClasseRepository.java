package com.gl.repository;

import com.gl.model.Classe;
import com.gl.model.Role;

import java.util.List;

public interface ClasseRepository {
    void save(Classe classe);
    Classe findById(Long id);
    List<Classe> findAll();
    void delete(Long id);
    void  update(Classe classe);
}
