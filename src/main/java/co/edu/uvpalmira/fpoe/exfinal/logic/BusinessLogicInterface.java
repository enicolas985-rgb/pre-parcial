/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.logic;

import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Editorial;
import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Libro;
import jakarta.persistence.NoResultException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

/**
 *
 * @author ajvelez
 */
public interface BusinessLogicInterface {

    public List<Editorial> getEditoriales();

    public void guardarEditorial(Editorial editorial) throws SQLIntegrityConstraintViolationException, Exception;

    public Editorial buscarEditorial(Long nit) throws NoResultException, Exception;
    
    public List<Libro> getLibros();
    
    public void guardarLibro(Libro libro) throws SQLIntegrityConstraintViolationException, Exception;
    
    public Libro bucarLibro (long isbn) throws NoResultException, Exception;
    

}
