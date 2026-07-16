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
import petmavet.dao.interfaces.PharmacologicalGroupDAO;
import petmavet.model.PharmacologicalGroup;
import petmavet.view.PharmacologicalGroupJInternalFrame;

/**
 *
 * @author robson
 */
public class PharmacologicalGroupsController {

    private final PharmacologicalGroupDAO pharmacologicalGroupDAO;
    private final PetMavetController petMavetController;
    private PharmacologicalGroupJInternalFrame pharmacologicalGroupJInternalFrame = null;

    PharmacologicalGroupsController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        pharmacologicalGroupDAO = new DAOFactoryImpl().getPharmacologicalGroupDAO(this);
    }
    
    public void showPharmacologicalGroupJInternalFrame() {
        try {            
            if( pharmacologicalGroupJInternalFrame == null ) {
                pharmacologicalGroupJInternalFrame = PharmacologicalGroupJInternalFrame.getPharmacologicalGroupJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(pharmacologicalGroupJInternalFrame);
                pharmacologicalGroupJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - pharmacologicalGroupJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            pharmacologicalGroupJInternalFrame.reset();
            pharmacologicalGroupJInternalFrame.populate( findAll() );
            
            pharmacologicalGroupJInternalFrame.toFront();
            pharmacologicalGroupJInternalFrame.setSelected(true);
            pharmacologicalGroupJInternalFrame.setClosable(true);
            pharmacologicalGroupJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(PharmacologicalGroupsController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(PharmacologicalGroupsController.class.getName(), ex);
        }
    }    

    public boolean insert(PharmacologicalGroup pharmacologicalGroup) {
        return pharmacologicalGroupDAO.insert(pharmacologicalGroup);
        
    }

    public boolean update(PharmacologicalGroup pharmacologicalGroup) {
        return pharmacologicalGroupDAO.update(pharmacologicalGroup);
    }

    public ArrayList<PharmacologicalGroup> findByTerm(String term) {
        return (ArrayList<PharmacologicalGroup>) pharmacologicalGroupDAO.findByTerm(term);
    }
    
    public ArrayList<PharmacologicalGroup> findAll() {
        return (ArrayList<PharmacologicalGroup>) pharmacologicalGroupDAO.findAll();    
    }    

    public boolean delete(PharmacologicalGroup pharmacologicalGroup) {
        return pharmacologicalGroupDAO.delete(pharmacologicalGroup);
    }

    public int getUserId() {
        return petMavetController.getUserId();
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }
    
}
