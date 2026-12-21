package com.gl.dao;

import com.gl.config.JPAConfig;
import com.gl.model.Role;
import com.gl.repository.GImplementaTion2;
import com.gl.repository.RoleRepository;
import jakarta.persistence.EntityManager;

import java.util.List;

public class RoleDAO extends GImplementaTion2<Role,Long> {

    public RoleDAO(Class<Role> entityClass) {
        super(entityClass);
    }

}
