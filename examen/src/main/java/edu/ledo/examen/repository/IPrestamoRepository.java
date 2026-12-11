package edu.ledo.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ledo.examen.entity.Prestamo;

public interface IPrestamoRepository extends JpaRepository<Prestamo,Long>{

}
