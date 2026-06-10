/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.backend.dao;

import co.edu.uvpalmira.fpoe.exfinal.persistence.dao.LibroDAO;
import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Libro;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.junit.Assert;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 *
 * @author ajvelez
 */
public class LibroDAOTest {

    private LibroDAO libroDAO;

    public LibroDAOTest() {
        //AV-TODO
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("FPOEX-PU-Test");
       this.libroDAO = new LibroDAO(emf);
    }

    @Test
    public void testFind() {
        try {
            Libro libro = this.libroDAO.findByISBN(9788417400989L);
            assertEquals("Sé un algoritmo irrepetible", libro.getTitulo());
        } catch (Exception ex) {
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, ex.getLocalizedMessage(), ex);
            Assert.fail();
        }
    }

}
