/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.persistence.dao;

import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Libro;
import co.edu.uvpalmira.fpoe.persistence.jpalib.AbstractDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

/**
 *
 * @author Sala Sistemas
 */
public class LibroDAO extends AbstractDAO<Libro> {
    public LibroDAO( EntityManagerFactory emf) {
        super(Libro.class, emf);
    }
    public Libro findByISBN(long isbn){
        EntityManager em =super.getEntityManager();
     return (Libro) em.createNamedQuery("Libro.findByIsbn")
             .setParameter("isbn", isbn)
             .getSingleResult();
    }
    
}
