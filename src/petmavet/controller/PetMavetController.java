/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.controller;

import java.util.ArrayList;
import petmavet.model.Lot;
import petmavet.view.PetMavetJFrame;

/**
 *
 * @author robson
 */
public class PetMavetController {
    
    private PharmacologicalGroupsController pharmacologicalGroupsController;
    private PharmacologicalClassesController pharmacologicalClassesController;
    private PresentationsController presentationsController;
    private LaboratoriesController laboratoriesController;
    private MedicinesController medicinesController;
    private LotsController lotsController;
    private UsersController usersController;
    private UnitiesController unitiesController;
    private ProvidersController providersController;
    private SalesController salesController;
    private PropertiesController propertiesController;
    private JComboBoxModelController jComboBoxModelController;
    private PetMavetJFrame petMavetJFrame;
    
    public PetMavetController() {
        pharmacologicalGroupsController = new PharmacologicalGroupsController(this);
        pharmacologicalClassesController = new PharmacologicalClassesController(this);
        presentationsController = new PresentationsController(this);
        laboratoriesController = new LaboratoriesController(this);
        medicinesController = new MedicinesController(this);
        lotsController = new LotsController(this);
        usersController = new UsersController(this);
        unitiesController = new UnitiesController(this);
        providersController = new ProvidersController(this);
        salesController = new SalesController(this);
        propertiesController = new PropertiesController(this);
        jComboBoxModelController = new JComboBoxModelController(this);
    }

    public void run() {        
        /* Set the GTK+ or Windows Look and Feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            
            boolean hasWindowsUIManager = false;
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ( info.getName().contains("Windows") ) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    hasWindowsUIManager = true;
                    break;
                }
            }
            
            if( !hasWindowsUIManager ) {
                for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                    if ( "GTK+".equals(info.getName()) ) {
                        javax.swing.UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }                
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PetMavetController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            LogController.reportException(PetMavetController.class.getName(), ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PetMavetController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            LogController.reportException(PetMavetController.class.getName(), ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PetMavetController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            LogController.reportException(PetMavetController.class.getName(), ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PetMavetController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            LogController.reportException(PetMavetController.class.getName(), ex);
        }

        petMavetJFrame = new PetMavetJFrame(this);
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {                                                
                petMavetJFrame.setVisible(true);
            }
        });
       
        
//        petMavetJFrame = new PetMavetJFrame();
//        petMavetJFrame.setVisible(true);
        
    }

    public PetMavetJFrame getPetMavetJFrame() {        
        return petMavetJFrame;
    }

    public UsersController getUsersController() {
        return usersController;
    }

    public PharmacologicalGroupsController getPharmacologicalGroupsController() {
        return pharmacologicalGroupsController;
    }

    public PharmacologicalClassesController getPharmacologicalClassesController() {
        return pharmacologicalClassesController;
    }

    public UnitiesController getUnitiesController() {
        return unitiesController;
    }    

    public PresentationsController getPresentationsController() {
        return presentationsController;
    }  

    public LaboratoriesController getLaboratoriesController() {
        return laboratoriesController;
    }  

    public ProvidersController getProvidersController() {
        return providersController;
    }    

    public PropertiesController getPropertiesController() {
        return propertiesController;
    }

    public JComboBoxModelController getjComboBoxModelController() {
        return jComboBoxModelController;
    }

    public MedicinesController getMedicinesController() {
        return medicinesController;
    }

    public LotsController getLotsController() {
        return lotsController;
    }   

    public SalesController getSalesController() {
        return salesController;
    }    

    public int getUserId() {
        return usersController.getUserId();
    }

    double getUnityQuantityByMedicineId(int medicineId) {
        return medicinesController.getUnityQuantityByMedicineId(medicineId);
    }

    ArrayList<Lot> findLotByTermWithMedicine(String term) {
        return lotsController.findByTermWithMedicine(term);
    }
}
