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
 * @author Univalle
 */
@Entity
@NamedQueries({@NamedQuery(name = "Editorial.findByNIT", 
        query = "SELECT e FROM Editorial AS e WHERE e.nit = :nit")})
public class Editorial extends AbstractEntity {

    @Column(nullable = false, unique = true)
    private Long nit;
    @Column(nullable = false, unique = true)
    private String nombre;

    public Editorial() {
    }

    public Editorial(Long nit, String nombre) {
        this.nit = nit;
        this.nombre = nombre;
    }

    public Long getNit() {
        return nit;
    }

    public void setNit(Long nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}
