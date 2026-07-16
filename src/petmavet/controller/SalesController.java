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
import petmavet.dao.interfaces.SaleDAO;
import petmavet.model.Lot;
import petmavet.model.Medicine;
import petmavet.model.Sale;
import petmavet.model.combobox.ComboBoxItem;
import petmavet.view.SaleJInternalFrame;

/**
 *
 * @author robson
 */
public class SalesController {

    private final SaleDAO saleDAO;
    private final PetMavetController petMavetController;
    private SaleJInternalFrame saleJInternalFrame = null;

    SalesController(PetMavetController petMavetController) {
        this.petMavetController = petMavetController;    
        saleDAO = new DAOFactoryImpl().getSaleDAO(this);
    }
    
    public void showSaleJInternalFrame() {
        try {            
            if( saleJInternalFrame == null ) {
                saleJInternalFrame = SaleJInternalFrame.getSaleJInternalFrame(this);
                petMavetController.getPetMavetJFrame().getJDesktopPane().add(saleJInternalFrame);
                saleJInternalFrame.setLocation(0 +
                        ( ( petMavetController.getPetMavetJFrame().getWidth() - saleJInternalFrame.getWidth() ) / 2 ),                        
                        petMavetController.getPetMavetJFrame().getJDesktopPane().getLocation().y + 10);                                
            }
            
            saleJInternalFrame.reset();
            //saleJInternalFrame.populate( findAll() );
            
            saleJInternalFrame.toFront();
            saleJInternalFrame.setSelected(true);
            saleJInternalFrame.setClosable(true);
            saleJInternalFrame.setVisible(true);        
        } catch (PropertyVetoException ex) {
            Logger.getLogger(SalesController.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(SalesController.class.getName(), ex);
        }
    }    

    public boolean insert(Sale sale) {
        return saleDAO.insert(sale);
        
    }

    public boolean update(Sale sale) {
        return saleDAO.update(sale);
    }

//    public ArrayList<Sale> findByTerm(String term) {
//        return (ArrayList<Sale>) saleDAO.findByTerm(term);
//    }
    
    public ArrayList<Sale> findAll() {
        return (ArrayList<Sale>) saleDAO.findAll();    
    }    
    
    public ComboBoxItem getComboBoxItem(int id, String table) {
        return petMavetController.getjComboBoxModelController().getComboBoxItem(id, table);
    }     

    public boolean delete(Sale sale) {
        return saleDAO.delete(sale);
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

    public ArrayList<Lot> findLotByTermWithMedicine(String term) {
        return petMavetController.findLotByTermWithMedicine(term);        
    }

    public Medicine getMedicineById(int medicineId) {
        return petMavetController.getMedicinesController().findById(medicineId);
    }

    public Lot getLotById(int lotId) {
        return petMavetController.getLotsController().findById(lotId);
    }
}
