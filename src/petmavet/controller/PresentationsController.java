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
import petmavet.dao.interfaces.PresentationDAO;
import petmavet.model.Presentation;
import petmavet.view.PresentationJInternalFrame;

/**
 *
 * @author robson
 */
public class PresentationsController {

    private final PresentationDAO presentationDAO;
    private final PetMavetController petMavetController;
    private PresentationJInternalFrame presentationJInternalFrame = null;

    PresentationsController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        presentationDAO = new DAOFactoryImpl().getPresentationDAO(this);
    }
    
    public void showPresentationJInternalFrame() {
        try {            
            if( presentationJInternalFrame == null ) {
                presentationJInternalFrame = PresentationJInternalFrame.getPresentationJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(presentationJInternalFrame);
                presentationJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - presentationJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            presentationJInternalFrame.reset();
            presentationJInternalFrame.populate( findAll() );
            
            presentationJInternalFrame.toFront();
            presentationJInternalFrame.setSelected(true);
            presentationJInternalFrame.setClosable(true);
            presentationJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(PresentationsController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(PresentationsController.class.getName(), ex);
        }
    }    

    public boolean insert(Presentation presentation) {
        return presentationDAO.insert(presentation);
        
    }

    public boolean update(Presentation presentation) {
        return presentationDAO.update(presentation);
    }

    public ArrayList<Presentation> findByTerm(String term) {
        return (ArrayList<Presentation>) presentationDAO.findByTerm(term);
    }
    
    public ArrayList<Presentation> findAll() {
        return (ArrayList<Presentation>) presentationDAO.findAll();    
    }    

    public boolean delete(Presentation presentation) {
        return presentationDAO.delete(presentation);
    }

    public int getUserId() {
        return petMavetController.getUserId();
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }    
}
