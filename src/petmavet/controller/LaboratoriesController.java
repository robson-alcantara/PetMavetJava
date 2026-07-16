/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.controller;

import java.beans.PropertyVetoException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import petmavet.dao.concrete.DAOFactoryImpl;
import petmavet.dao.interfaces.LaboratoryDAO;
import petmavet.model.Laboratory;
import petmavet.view.LaboratoryJInternalFrame;

/**
 *
 * @author robson
 */
public class LaboratoriesController {

    private final LaboratoryDAO laboratoryDAO;
    private final PetMavetController petMavetController;
    private LaboratoryJInternalFrame laboratoryJInternalFrame = null;

    LaboratoriesController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        laboratoryDAO = new DAOFactoryImpl().getLaboratoryDAO(this);
    }
    
    public void showLaboratoryJInternalFrame() {
        try {            
            if( laboratoryJInternalFrame == null ) {
                laboratoryJInternalFrame = LaboratoryJInternalFrame.getLaboratoryJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(laboratoryJInternalFrame);
                laboratoryJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - laboratoryJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            laboratoryJInternalFrame.reset();
            laboratoryJInternalFrame.populate( findAll() );
            
            laboratoryJInternalFrame.toFront();
            laboratoryJInternalFrame.setSelected(true);
            laboratoryJInternalFrame.setClosable(true);
            laboratoryJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(LaboratoriesController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(LaboratoriesController.class.getName(), ex);
        }
    }    

    public boolean insert(Laboratory laboratory) {
        return laboratoryDAO.insert(laboratory);
        
    }

    public boolean update(Laboratory laboratory) {
        return laboratoryDAO.update(laboratory);
    }

    public ArrayList<Laboratory> findByTerm(String term) {
        return (ArrayList<Laboratory>) laboratoryDAO.findByTerm(term);
    }
    
    public ArrayList<Laboratory> findAll() {
        return (ArrayList<Laboratory>) laboratoryDAO.findAll();    
    }    

    public boolean delete(Laboratory laboratory) {
        return laboratoryDAO.delete(laboratory);
    }

    public int getUserId() {
        return petMavetController.getUserId();
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }    
}
