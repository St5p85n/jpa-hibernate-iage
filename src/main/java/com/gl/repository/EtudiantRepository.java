package com.gl.repository;

import com.gl.model.Etudiant;

import java.util.List;

public interface EtudiantRepository {
    void save(Etudiant etudiant);
    Etudiant findById(Long id);
    List<Etudiant> findAll();
    void delete(Long id);
    void  update(Etudiant etudiant);
}
