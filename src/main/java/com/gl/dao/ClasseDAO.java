package com.gl.dao;

import com.gl.config.JPAConfig;
import com.gl.model.Classe;
import com.gl.repository.ClasseRepository;
import com.gl.repository.GImplementaTion2;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ClasseDAO extends GImplementaTion2<Classe,Long> {

    public ClasseDAO(Class<Classe> entityClass) {
        super(entityClass);
    }
}
