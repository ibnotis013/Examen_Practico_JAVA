package edu.ledo.examen.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "prestamos")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id") 
    private Usuario usuarios;

    @ManyToOne
    @JoinColumn(name = "libro_id")
    private Libro libros;


    private LocalDate fecha;

    private Integer dias;

    

    public Prestamo() {
    }

    public Prestamo(LocalDate fecha, Integer dias, Usuario usuarios, Libro libros) {
        this.fecha = fecha;
        this.dias = dias;
        this.usuarios = usuarios;
        this.libros = libros;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Integer getDias() {
        return dias;
    }

    public void setDias(Integer dias) {
        this.dias = dias;
    }

    public Usuario getUsuario() {
        return usuarios;
    }

    public void setUsuario(Usuario usuarios) {
        this.usuarios = usuarios;
    }

    public Libro getLibro() {
        return libros;
    }

    public void setLibro(Libro libros) {
        this.libros = libros;
    }

    
    

}
