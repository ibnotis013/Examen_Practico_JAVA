package edu.ledo.examen.services;

import java.util.List;

import edu.ledo.examen.dtos.PrestamoResponseDTO;

public interface IPrestamoService {
public List<PrestamoResponseDTO> listarPrestamos();
public List<PrestamoResponseDTO> buscarPrestamoPorId(Long id);
public PrestamoResponseDTO actualizarPrestamoPorId(Long id);
public void borrarPrestamoPorId(Long id);

}
