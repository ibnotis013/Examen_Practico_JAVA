package edu.ledo.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ledo.examen.entity.Libro;

public interface ILibroRespository extends JpaRepository<Libro,Long>{

}
