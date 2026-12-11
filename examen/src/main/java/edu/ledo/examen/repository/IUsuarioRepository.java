package edu.ledo.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ledo.examen.entity.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario,Long>{

}
