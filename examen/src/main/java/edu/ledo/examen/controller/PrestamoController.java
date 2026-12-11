package edu.ledo.examen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.ledo.examen.entity.Prestamo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/prestamos")

public class PrestamoController {

    @GetMapping("/")
    public ResponseEntity<List<Prestamo>> listarPrestamos() {
        return null;
    }
    


}
