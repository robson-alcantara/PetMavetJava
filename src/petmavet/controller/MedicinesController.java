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
import petmavet.dao.interfaces.MedicineDAO;
import petmavet.model.Medicine;
import petmavet.model.combobox.ComboBoxItem;
import petmavet.view.MedicineJInternalFrame;

/**
 *
 * @author robson
 */
public class MedicinesController {

    private final MedicineDAO medicineDAO;
    private final PetMavetController petMavetController;
    private MedicineJInternalFrame medicineJInternalFrame = null;

    MedicinesController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        medicineDAO = new DAOFactoryImpl().getMedicineDAO(this);
    }
    
    public void showMedicineJInternalFrame() {
        try {            
            if( medicineJInternalFrame == null ) {
                medicineJInternalFrame = MedicineJInternalFrame.getMedicineJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(medicineJInternalFrame);
                medicineJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - medicineJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            medicineJInternalFrame.reset();
            medicineJInternalFrame.populate( findAll() );
            
            medicineJInternalFrame.toFront();
            medicineJInternalFrame.setSelected(true);
            medicineJInternalFrame.setClosable(true);
            medicineJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(MedicinesController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(MedicinesController.class.getName(), ex);
        }
    }    

    public boolean insert(Medicine medicine) {
        return medicineDAO.insert(medicine);
        
    }

    public boolean update(Medicine medicine) {
        return medicineDAO.update(medicine);
    }

    public ArrayList<Medicine> findByTerm(String term) {
        return (ArrayList<Medicine>) medicineDAO.findByTerm(term);
    }
    
    public ArrayList<Medicine> findAll() {
        return (ArrayList<Medicine>) medicineDAO.findAll();    
    }    
    
    public ComboBoxItem getComboBoxItem(int idPermition, String table) {
        return petMavetController.getjComboBoxModelController().getComboBoxItem(idPermition, table);
    }    

    public boolean delete(Medicine medicine) {
        return medicineDAO.delete(medicine);
    }

    public int getUserId() {
        return petMavetController.getUserId();
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }    

    public double getUnityQuantityByMedicineId(int medicineId) {
        return medicineDAO.getUnityQuantityByMedicineId(medicineId);
    }

    Medicine findById(int medicineId) {
        return medicineDAO.findById(medicineId);
    }
}
