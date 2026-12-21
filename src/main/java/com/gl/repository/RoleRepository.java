package com.gl.repository;

import com.gl.model.Etudiant;
import com.gl.model.Role;

import java.util.List;

public interface RoleRepository {
    void save(Role role);
    Role findById(Long id);
    List<Role> findAll();
    void delete(Long id);
    void  update(Role role);
}
