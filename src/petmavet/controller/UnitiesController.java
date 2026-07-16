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
import petmavet.dao.interfaces.UnityDAO;
import petmavet.model.Unity;
import petmavet.view.UnityJInternalFrame;

/**
 *
 * @author robson
 */
public class UnitiesController {

    private final UnityDAO unityDAO;
    private final PetMavetController petMavetController;
    private UnityJInternalFrame unityJInternalFrame = null;

    UnitiesController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        unityDAO = new DAOFactoryImpl().getUnityDAO(this);
    }
    
    public void showUnityJInternalFrame() {
        try {            
            if( unityJInternalFrame == null ) {
                unityJInternalFrame = UnityJInternalFrame.getUnityJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(unityJInternalFrame);
                unityJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - unityJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            unityJInternalFrame.reset();
            unityJInternalFrame.populate( findAll() );
            
            unityJInternalFrame.toFront();
            unityJInternalFrame.setSelected(true);
            unityJInternalFrame.setClosable(true);
            unityJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(UnitiesController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(UnitiesController.class.getName(), ex);
        }
    }    

    public boolean insert(Unity unity) {
        return unityDAO.insert(unity);
        
    }

    public boolean update(Unity unity) {
        return unityDAO.update(unity);
    }

    public ArrayList<Unity> findByTerm(String term) {
        return (ArrayList<Unity>) unityDAO.findByTerm(term);
    }
    
    public ArrayList<Unity> findAll() {
        return (ArrayList<Unity>) unityDAO.findAll();    
    }    

    public boolean delete(Unity unity) {
        return unityDAO.delete(unity);
    }

    public int getUserId() {
        return petMavetController.getUserId();
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }
    
}
