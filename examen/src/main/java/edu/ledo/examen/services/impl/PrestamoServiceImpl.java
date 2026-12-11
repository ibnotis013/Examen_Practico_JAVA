package edu.ledo.examen.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.ledo.examen.dtos.PrestamoResponseDTO;
import edu.ledo.examen.entity.Prestamo;
import edu.ledo.examen.repository.IPrestamoRepository;
import edu.ledo.examen.services.IPrestamoService;

@Service
public class PrestamoServiceImpl implements IPrestamoService{

    @Autowired
    private IPrestamoRepository prestamorepo;

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDTO> listarPrestamos() {
        
        List<Prestamo> prestamolista = prestamorepo.findAll();
        List<PrestamoResponseDTO> prestamodto = new ArrayList<>();
        for (Prestamo prestamo : prestamolista) {
            prestamodto.add(new PrestamoResponseDTO(prestamo.getId(),prestamo.getUsuario().getNombre(),prestamo.getLibro().getTitulo(),prestamo.getFecha(),prestamo.getDias()));
        }
            return prestamodto;
    }

    @Override
    public List<PrestamoResponseDTO> buscarPrestamoPorId(Long id) {
        



        return null;
    }

    @Override
    public PrestamoResponseDTO actualizarPrestamoPorId(Long id) {
       return null;
    }

    @Override
    public void borrarPrestamoPorId(Long id) {
      
    }

        

}
