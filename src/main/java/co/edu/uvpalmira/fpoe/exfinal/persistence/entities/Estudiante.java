/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

/**
 *
 * @author Sala Sistemas
 */
@Entity
@NamedQueries({@NamedQuery(name="Estudiante.findByCodigo",
        query="SELECT e FROM Estudiante as e WHERE e.codigo=:codigo")})
public class Estudiante extends Persona{
    @Column(nullable = false, unique = true) 
    private long codigo;

    public Estudiante() {
    }

    public Estudiante(long codigo, long nuip, String nombres, String apellidos) {
        super(nuip, nombres, apellidos);
        this.codigo = codigo;
    }

    public long getCodigo() {
        return codigo;
    }

    public void setCodigo(long codigo) {
        this.codigo = codigo;
    }
    
}
