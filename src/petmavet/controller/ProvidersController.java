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
import petmavet.dao.interfaces.ProviderDAO;
import petmavet.model.Provider;
import petmavet.view.ProviderJInternalFrame;

/**
 *
 * @author robson
 */
public class ProvidersController {

    private final ProviderDAO providerDAO;
    private final PetMavetController petMavetController;
    private ProviderJInternalFrame providerJInternalFrame = null;

    ProvidersController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        providerDAO = new DAOFactoryImpl().getProviderDAO(this);
    }
    
    public void showProviderJInternalFrame() {
        try {            
            if( providerJInternalFrame == null ) {
                providerJInternalFrame = ProviderJInternalFrame.getProviderJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(providerJInternalFrame);
                providerJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - providerJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            providerJInternalFrame.reset();
            providerJInternalFrame.populate( findAll() );
            
            providerJInternalFrame.toFront();
            providerJInternalFrame.setSelected(true);
            providerJInternalFrame.setClosable(true);
            providerJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(ProvidersController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(ProvidersController.class.getName(), ex);
        }
    }    

    public boolean insert(Provider provider) {
        return providerDAO.insert(provider);
        
    }

    public boolean update(Provider provider) {
        return providerDAO.update(provider);
    }

    public ArrayList<Provider> findByTerm(String term) {
        return (ArrayList<Provider>) providerDAO.findByTerm(term);
    }
    
    public ArrayList<Provider> findAll() {
        return (ArrayList<Provider>) providerDAO.findAll();    
    }    

    public boolean delete(Provider provider) {
        return providerDAO.delete(provider);
    }

    public int getUserId() {
        return petMavetController.getUserId();
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }
    
}
