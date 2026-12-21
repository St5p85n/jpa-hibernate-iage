package com.gl.service;

import com.gl.dao.EtudiantDAO;

public class EtudiantService {
    private final EtudiantDAO etudiantDAO;

    public EtudiantService(EtudiantDAO etudiantDAO) {
        this.etudiantDAO = etudiantDAO;
    }

}
