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
import petmavet.dao.interfaces.PharmacologicalClassDAO;
import petmavet.model.PharmacologicalClass;
import petmavet.view.PharmacologicalClassJInternalFrame;

/**
 *
 * @author robson
 */
public class PharmacologicalClassesController {

    private final PharmacologicalClassDAO pharmacologicalClassDAO;
    private final PetMavetController petMavetController;
    private PharmacologicalClassJInternalFrame pharmacologicalClassJInternalFrame = null;

    PharmacologicalClassesController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        pharmacologicalClassDAO = new DAOFactoryImpl().getPharmacologicalClassDAO(this);
    }
    
    public void showPharmacologicalClassJInternalFrame() {
        try {            
            if( pharmacologicalClassJInternalFrame == null ) {
                pharmacologicalClassJInternalFrame = PharmacologicalClassJInternalFrame.getPharmacologicalClassJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(pharmacologicalClassJInternalFrame);
                pharmacologicalClassJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - pharmacologicalClassJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            pharmacologicalClassJInternalFrame.reset();
            pharmacologicalClassJInternalFrame.populate( findAll() );
            
            pharmacologicalClassJInternalFrame.toFront();
            pharmacologicalClassJInternalFrame.setSelected(true);
            pharmacologicalClassJInternalFrame.setClosable(true);
            pharmacologicalClassJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(PharmacologicalClassesController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(PharmacologicalClassesController.class.getName(), ex);
        }
    }    

    public boolean insert(PharmacologicalClass pharmacologicalClass) {
        return pharmacologicalClassDAO.insert(pharmacologicalClass);
        
    }

    public boolean update(PharmacologicalClass pharmacologicalClass) {
        return pharmacologicalClassDAO.update(pharmacologicalClass);
    }

    public ArrayList<PharmacologicalClass> findByTerm(String term) {
        return (ArrayList<PharmacologicalClass>) pharmacologicalClassDAO.findByTerm(term);
    }
    
    public ArrayList<PharmacologicalClass> findAll() {
        return (ArrayList<PharmacologicalClass>) pharmacologicalClassDAO.findAll();    
    }    

    public boolean delete(PharmacologicalClass pharmacologicalClass) {
        return pharmacologicalClassDAO.delete(pharmacologicalClass);
    }

    public int getUserId() {
        return petMavetController.getUserId();
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }
    
}
