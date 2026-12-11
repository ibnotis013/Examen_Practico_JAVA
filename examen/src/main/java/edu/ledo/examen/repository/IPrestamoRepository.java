package edu.ledo.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ledo.examen.entity.Prestamo;
import edu.ledo.examen.entity.Usuario;

import java.util.List;


public interface IPrestamoRepository extends JpaRepository<Prestamo,Long>{
    //public List<Prestamo> encontrarPrestamoUsuarioId(Usuario id);


}
