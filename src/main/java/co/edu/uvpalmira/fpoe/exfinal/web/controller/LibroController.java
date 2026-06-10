/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.exfinal.web.controller;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import co.edu.uvpalmira.fpoe.exfinal.logic.BusinessLogicInterface;
import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Editorial;
import co.edu.uvpalmira.fpoe.exfinal.persistence.entities.Libro;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ajvelez
 */
@Named(value = "lbctrl")
@SessionScoped
public class LibroController implements Serializable {
    private Libro libro = new Libro();

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    
    @Inject
    private BusinessLogicInterface logic;

    public List<Editorial> getEditoriales() {
        return logic.getEditoriales();
    }
    public void save(){
        try {
            this.logic.guardarLibro(this.libro);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("El libro "+ this.libro.getTitulo() + " fue guardado"));
            this.libro =new Libro();
        }catch (SQLIntegrityConstraintViolationException ex) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error de restricciones",
            ex.getLocalizedMessage()));
            Logger.getLogger(LibroController.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error no identificado. Contactate con el desarrollador",
            ex.getLocalizedMessage()));
            Logger.getLogger(LibroController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void cancel(){
        this.libro = new Libro ();
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("El proceso fue cancelado"));
    }

}
