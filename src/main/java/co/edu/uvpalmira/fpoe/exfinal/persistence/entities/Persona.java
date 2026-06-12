/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.persistence.entities;

import co.edu.uvpalmira.fpoe.persistence.jpalib.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

/**
 *
 * @author Sala Sistemas
 */
@Entity
@NamedQueries({@NamedQuery(name="Persona.findByNuip",
        query = "SELECT p FROM Persona as p where p.nuip= :nuip")})
public class Persona extends AbstractEntity{
    @Column(nullable = false, unique = true)
    private long nuip;
    @Column(nullable = false, length=30)
    private String nombres;
    @Column(nullable = false ,length=30)
    private String apellidos;

    public Persona() {
    }

    public Persona(long nuip, String nombres, String apellidos) {
        this.nuip = nuip;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public long getNuip() {
        return nuip;
    }

    public void setNuip(long nuip) {
        this.nuip = nuip;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
}
