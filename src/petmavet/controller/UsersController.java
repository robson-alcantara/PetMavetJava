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
import petmavet.dao.interfaces.UserDAO;
import petmavet.model.User;
import petmavet.model.combobox.ComboBoxItem;
import petmavet.view.UserJInternalFrame;

/**
 *
 * @author robson
 */
public class UsersController {
    
    private final UserDAO userDAO;
    private final PetMavetController petMavetController;
    private UserJInternalFrame userJInternalFrame;

    public UsersController( PetMavetController petMavetController ) {
        this.petMavetController = petMavetController;
        userDAO = new DAOFactoryImpl().getUserDAO(this);                
    }
    
    public void showUserJInternalFrame() {
        showUserJInternalFrame(null);
    }  

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }    

    public void showUserJInternalFrame(User user) {
        try {            
            if( userJInternalFrame == null ) {
                userJInternalFrame = UserJInternalFrame.getUserJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(userJInternalFrame);
                userJInternalFrame.setLocation(petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().x +
                        ( ( petMavetController.getPetMavetJFrame().getJDesktopPane().getWidth() - userJInternalFrame.getWidth() ) / 2 ),
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                
                userJInternalFrame.reset();
            }
                                   
            if( user == null ) {
                userJInternalFrame.populate( findAll() );
                //userJInternalFrame.setManageProfile(false);
            }
            
            else {
                ArrayList<User> userArrayList = new ArrayList<User>();
                userArrayList.add(user);
                userJInternalFrame.populate( userArrayList );                
                //userJInternalFrame.setManageProfile(true);
            }
            
            
            userJInternalFrame.toFront();
            userJInternalFrame.setSelected(true);
            userJInternalFrame.setClosable(true);
            userJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(UsersController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(UsersController.class.getName(), ex);
        }
    }    
    
    public boolean insert(User user) {
        return userDAO.insert(user);
    }

    public boolean update(User user) {
        return userDAO.update(user);
    }

    public boolean delete(User user) {
        return userDAO.delete(user);
    }

    public ArrayList<User> findByTerm(String term) {
        return (ArrayList<User>) userDAO.findByTerm(term);
    }
    
    public ArrayList<User> findAll() {
        return (ArrayList<User>) userDAO.findAll();    
    }

    public ComboBoxItem getComboBoxItem(int idPermition, String table) {
        return petMavetController.getjComboBoxModelController().getComboBoxItem(idPermition, table);
    }

    int getUserId() {
        return 10; // STUB - admin id
    }
    
}
