package edu.ledo.examen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.ledo.examen.dtos.PrestamoResponseDTO;
import edu.ledo.examen.entity.Prestamo;
import edu.ledo.examen.repository.IPrestamoRepository;
import edu.ledo.examen.services.IPrestamoService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/prestamos")

public class PrestamoController {

    @Autowired IPrestamoService prestamoserv;

    @GetMapping("/")
    public ResponseEntity<List<PrestamoResponseDTO>> listarPrestamos() {
        return ResponseEntity.ok(prestamoserv.listarPrestamos());
    }

    @GetMapping("/{id}")
    public ResponseEntity buscarPrestamoPorid(@PathVariable Long id) {
        return new String();
    }
    
    


}
