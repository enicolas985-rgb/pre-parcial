/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.backend.dao;

import co.edu.uvpalmira.fpoe.exfinal.persistence.dao.EditorialDAO;
import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Editorial;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.junit.Assert;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

//import org.junit.jupiter.api.Order;
//import org.junit.jupiter.api.TestMethodOrder;
/**
 *
 * @author ajvelez
 */
public class EditorialDAOTest {

    private EditorialDAO editorialDAO;

    public EditorialDAOTest() {
        //AV-TODO
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("FPOEX-PU-Test");
        this.editorialDAO = new EditorialDAO(emf);
    }

    @Test
    public void testFind() {
        try {
            Editorial editorial = this.editorialDAO.findByNIT(8903990106L);
            assertEquals("Editorial Universidad del Valle", editorial.getNombre());
        } catch (Exception ex) {
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, ex.getLocalizedMessage(), ex);
            Assert.fail();
        }
    }

}
