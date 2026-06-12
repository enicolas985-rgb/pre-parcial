/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.logic;

import co.edu.uvpalmira.fpoe.exfinal.persistence.dao.EditorialDAO;
import co.edu.uvpalmira.fpoe.exfinal.persistence.dao.LibroDAO;
import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Editorial;
import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Libro;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceUnit;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

/**
 *
 * @author ajvelez
 */
@Stateless
public class BussinessLogicImp implements BusinessLogicInterface {

    // AV-TODO: Cambiar
    @PersistenceUnit(name = "FPOE-PU")
    private EntityManagerFactory emf;

    private EditorialDAO editorialDAO;
    
    private LibroDAO libroDAO;

    @PostConstruct
    public void init() {
        this.editorialDAO = new EditorialDAO(this.emf);
        this.libroDAO = new LibroDAO(this.emf);
    }

    @Override
    public List<Editorial> getEditoriales() {
        return this.editorialDAO.findEntities();
    }

    @Override
    public Editorial buscarEditorial(Long nit) throws NoResultException, Exception {
        return this.editorialDAO.findByNIT(nit);
    }
    @Override
    public void guardarEditorial(Editorial editorial) throws SQLIntegrityConstraintViolationException, Exception {
        this.editorialDAO.save(editorial);
    }

    @Override
    public List<Libro> getLibros() {
        return this.libroDAO.findEntities();
    }

    @Override
    public void guardarLibro(Libro libro) throws SQLIntegrityConstraintViolationException, Exception {
        this.libroDAO.save(libro);
    }

    @Override
    public Libro bucarLibro(long isbn) throws NoResultException, Exception {
        return this.libroDAO.findByISBN(isbn);
    }


}
