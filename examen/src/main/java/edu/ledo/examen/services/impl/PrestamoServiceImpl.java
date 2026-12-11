package edu.ledo.examen.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ledo.examen.repository.IPrestamoRepository;
import edu.ledo.examen.services.IPrestamoService;

@Service
public class PrestamoServiceImpl implements IPrestamoService{

    @Autowired
    private IPrestamoRepository prestamorepo;

        

}
