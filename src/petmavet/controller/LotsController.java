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
import petmavet.dao.interfaces.LotDAO;
import petmavet.model.Lot;
import petmavet.model.combobox.ComboBoxItem;
import petmavet.view.LotJInternalFrame;

/**
 *
 * @author robson
 */
public class LotsController {

    private final LotDAO lotDAO;
    private final PetMavetController petMavetController;
    private LotJInternalFrame lotJInternalFrame = null;

    LotsController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        lotDAO = new DAOFactoryImpl().getLotDAO(this);
    }
    
    public void showLotJInternalFrame() {
        try {            
            if( lotJInternalFrame == null ) {
                lotJInternalFrame = LotJInternalFrame.getLotJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(lotJInternalFrame);
                lotJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - lotJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            lotJInternalFrame.reset();
            lotJInternalFrame.populate( findAll() );
            
            lotJInternalFrame.toFront();
            lotJInternalFrame.setSelected(true);
            lotJInternalFrame.setClosable(true);
            lotJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(LotsController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(LotsController.class.getName(), ex);
        }
    }    

    public boolean insert(Lot lot) {
        return lotDAO.insert(lot);
        
    }

    public boolean update(Lot lot) {
        return lotDAO.update(lot);
    }

    public ArrayList<Lot> findByTermWithMedicine(String term) {
        return (ArrayList<Lot>) lotDAO.findByTermWithMedicine(term);
    }
    
    public ArrayList<Lot> findAll() {
        return (ArrayList<Lot>) lotDAO.findAll();    
    }    
    
    public ComboBoxItem getComboBoxItem(int id, String table) {
        return petMavetController.getjComboBoxModelController().getComboBoxItem(id, table);
    }     

    public boolean delete(Lot lot) {
        return lotDAO.delete(lot);
    }

    public int getUserId() {
        return petMavetController.getUserId();
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }    

    public double getUnityQuantityByMedicineId(int medicineId) {
        return petMavetController.getUnityQuantityByMedicineId(medicineId);
    }

    Lot findById(int lotId) {
        return lotDAO.findById(lotId);
    }
}
