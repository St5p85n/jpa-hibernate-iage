package com.gl;

import com.gl.config.JPAConfig;
import com.gl.dao.EtudiantDAO;
import com.gl.model.Etudiant;
import com.gl.repository.EtudiantRepository;
import jakarta.persistence.EntityManager;

import java.util.logging.Level;
import java.util.logging.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ///Logger logger = Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        EtudiantRepository repo = new EtudiantDAO();
        Etudiant e = repo.findById(1L);
        e.setNom("Ba");
        repo.update(e);
    }
}
