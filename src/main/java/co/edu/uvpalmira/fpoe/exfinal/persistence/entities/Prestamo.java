/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.persistence.entities;

import co.edu.uvpalmira.fpoe.persistence.jpalib.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import java.time.LocalDate;

/**
 *
 * @author Sala Sistemas
 */
@Entity
@NamedQueries({@NamedQuery(name="Prestamo.findByEstudiante",
        query="SELECT p FROM Prestamo as p WHERE p.estudiante=:estudiante")})
public class Prestamo extends AbstractEntity{
    @ManyToOne
    private Libro libro;
    @ManyToOne
    private Estudiante estudiante;
    @Column(nullable=false)
    private LocalDate fechaRealizacion;
    @Column(nullable=true)
    private LocalDate fechaDevolucion;
    
    public Prestamo() {
    }

    public Prestamo(Libro libro, Estudiante estudiante, LocalDate fechaRealizacion) {
        this.libro = libro;
        this.estudiante = estudiante;
        this.fechaRealizacion = fechaRealizacion;
    }

    public LocalDate getFechaRealizacion() {
        return fechaRealizacion;
    }

    public void setFechaRealizacion(LocalDate fechaRealizacion) {
        this.fechaRealizacion = fechaRealizacion;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }
    
    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }
    
}
