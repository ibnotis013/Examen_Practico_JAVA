package edu.ledo.examen.dtos;

import java.time.LocalDate;

public record PrestamoRequestDTO(Long usuarioId,
 Long libroId,
 LocalDate fecha,
 Integer dias) {

}
