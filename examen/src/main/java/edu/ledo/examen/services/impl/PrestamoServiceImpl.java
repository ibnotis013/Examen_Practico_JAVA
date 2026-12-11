package edu.ledo.examen.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ledo.examen.repository.IPrestamoRepository;

@Service
public class PrestamoServiceImpl {

    @Autowired
    private IPrestamoRepository prestamorepo;
}
