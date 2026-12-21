package com.gl;

import com.gl.config.JPAConfig;
import com.gl.dao.ClasseDAO;
import com.gl.dao.EtudiantDAO;
import com.gl.dao.RoleDAO;
import com.gl.model.Classe;
import com.gl.model.Etudiant;
import com.gl.model.Role;
import com.gl.repository.ClasseRepository;
import com.gl.repository.EtudiantRepository;
import com.gl.repository.RoleRepository;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
       Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);



    }
}
