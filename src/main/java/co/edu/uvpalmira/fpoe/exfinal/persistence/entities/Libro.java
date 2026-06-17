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
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

/**
 *
 * @author Sala Sistemas
 */
@Entity
@NamedQueries({@NamedQuery(name="Libro.findByIsbn",
        query="SELECT l FROM Libro as l WHERE l.isbn=:isbn")})
public class Libro extends AbstractEntity{
    @Min(value=1)
    @Column(nullable = false, unique = true)
    private long isbn;
    @NotEmpty
    @Column(nullable = false,length=100)
    private String titulo;
    @NotEmpty
    @Column(nullable = false,length=30)
    private String autor;
    @NotEmpty
    @ManyToOne
    private Editorial editorial;

    public Libro() {
    }

    public Libro(long isbn, String titulo, String autor, Editorial editorial) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
    }

    public long getIsbn() {
        return isbn;
    }

    public void setIsbn(long isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }
    
}
