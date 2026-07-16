/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.controller;

import java.util.ArrayList;
import java.util.Vector;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import petmavet.dao.concrete.DAOFactoryImpl;
import petmavet.dao.interfaces.JComboBoxItensDAO;
import petmavet.model.combobox.ComboBoxItem;

/**
 *
 * @author robson
 */
public class JComboBoxModelController {
    
    private final PetMavetController petMavetController;
    private final JComboBoxItensDAO jComboBoxItensDAO;
    private ArrayList<ComboBoxItem> comboBoxItemsMaritalStatus;
    private ArrayList<ComboBoxItem> comboBoxItemsIssuingBody;
    private ArrayList<ComboBoxItem> comboBoxItemsProvince;
    private ArrayList<ComboBoxItem> comboBoxItemsBenefitType;
    private ArrayList<ComboBoxItem> comboBoxItemsStockingOrgan;
    private ArrayList<ComboBoxItem> comboBoxItemsDeficiency;
    private ArrayList<ComboBoxItem> comboBoxItemsDegreeOfEducation;
    private ArrayList<ComboBoxItem> comboBoxItemsCitiesAddress;
    private ArrayList<ComboBoxItem> comboBoxItemsCitiesPlaceOfBirth;
    private ArrayList<ComboBoxItem> comboBoxItemsKinship;
    private ArrayList<ComboBoxItem> comboBoxItemsPermition;
    private ArrayList<ComboBoxItem> comboBoxItemsPharmacologicalGroup;
    private ArrayList<ComboBoxItem> comboBoxItemsPharmacologicalClass;
    private ArrayList<ComboBoxItem> comboBoxItemsPresentation;
    private ArrayList<ComboBoxItem> comboBoxItemsLaboratory;
    private ArrayList<ComboBoxItem> comboBoxItemsUnity;
    private ArrayList<ComboBoxItem> comboBoxItemsMedicine;
    private ArrayList<ComboBoxItem> comboBoxItemsProviders;

    JComboBoxModelController(PetMavetController petMavetController1) {
        this.petMavetController = petMavetController1;
        jComboBoxItensDAO = new DAOFactoryImpl().getJComboBoxItensDAO(this);
    }

    public PetMavetController getPetMavetController() {
        return petMavetController;
    }

    public ComboBoxModel<Object> getModel(String table ) {
        
        ArrayList<ComboBoxItem> comboBoxItems = null;
        
        switch (table) {
            case "marital_status":
                if( comboBoxItemsMaritalStatus == null ) {
                    comboBoxItemsMaritalStatus = jComboBoxItensDAO.findAll(table);
                }
                
                comboBoxItems = comboBoxItemsMaritalStatus;
                break;
            case "issuing_body":
                if( comboBoxItemsIssuingBody == null ) {
                    comboBoxItemsIssuingBody = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsIssuingBody;
                break;
            case "province":
                if( comboBoxItemsProvince == null ) {
                    comboBoxItemsProvince = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsProvince;
                break;
            case "benefit_type":
                if( comboBoxItemsBenefitType == null ) {
                    comboBoxItemsBenefitType = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsBenefitType;                
                break;
            case "stocking_organ":
                if( comboBoxItemsStockingOrgan == null ) {
                    comboBoxItemsStockingOrgan = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsStockingOrgan;                
                break;                
            case "deficiency":
                if( comboBoxItemsDeficiency == null ) {
                    comboBoxItemsDeficiency = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsDeficiency;                
                break;                                
            case "degree_of_education":
                if( comboBoxItemsDegreeOfEducation == null ) {
                    comboBoxItemsDegreeOfEducation = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsDegreeOfEducation;                
                break;                        
            case "kinship":
                if( comboBoxItemsKinship == null ) {
                    comboBoxItemsKinship = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsKinship;     
                break;
            case "permitions":
                if( comboBoxItemsPermition == null ) {
                    comboBoxItemsPermition = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsPermition;                                
                break;                                        
            case "pharmacological_groups":
                if( comboBoxItemsPharmacologicalGroup == null ) {
                    comboBoxItemsPharmacologicalGroup = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsPharmacologicalGroup;                                
                break;
            case "pharmacological_classes":
                if( comboBoxItemsPharmacologicalClass == null ) {
                    comboBoxItemsPharmacologicalClass = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsPharmacologicalClass;                                
                break;
            case "presentations":
                if( comboBoxItemsPresentation == null ) {
                    comboBoxItemsPresentation = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsPresentation;                                
                break;
            case "laboratories":
                if( comboBoxItemsLaboratory == null ) {
                    comboBoxItemsLaboratory = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsLaboratory;                                
                break;            
            case "unities":
                if( comboBoxItemsUnity == null ) {
                    comboBoxItemsUnity = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsUnity;                                
                break;
            case "medicines":
                if( comboBoxItemsMedicine == null ) {
                    comboBoxItemsMedicine = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsMedicine;                                
                break;                
            case "providers":
                if( comboBoxItemsProviders == null ) {
                    comboBoxItemsProviders = jComboBoxItensDAO.findAll(table);                    
                }
                
                comboBoxItems = comboBoxItemsProviders;                                
                break;                  
            default:
                break;
        }
        
        if( comboBoxItems == null ) {
            comboBoxItems = jComboBoxItensDAO.findAll(table);  
        }
        
        return new DefaultComboBoxModel( new Vector( comboBoxItems ) );        
    }
    
    public ComboBoxModel<Object> getCitiesAddressModel(int idProvince) {
        comboBoxItemsCitiesAddress = jComboBoxItensDAO.findCities(idProvince);
        
        return new DefaultComboBoxModel( new Vector( comboBoxItemsCitiesAddress ) );        
    }    
    
    public ComboBoxModel<Object> getCitiesPlaceOfBirthModel(int idProvince) {
        comboBoxItemsCitiesPlaceOfBirth = jComboBoxItensDAO.findCities(idProvince);
        
        return new DefaultComboBoxModel( new Vector( comboBoxItemsCitiesPlaceOfBirth ) );        
    }    

    public ComboBoxItem getComboBoxItem(int id, String table) {
        ArrayList<ComboBoxItem> comboBoxItems = null;
        
        switch (table) {
            case "marital_status":
                comboBoxItems = comboBoxItemsMaritalStatus;
                break;
            case "issuing_body":
                comboBoxItems = comboBoxItemsIssuingBody;            
                break;
            case "province":
                comboBoxItems = comboBoxItemsProvince;
                break;
            case "benefit_type":
                comboBoxItems = comboBoxItemsBenefitType;
                break;
            case "stocking_organ":
                comboBoxItems = comboBoxItemsStockingOrgan;
                break;                
            case "deficiency":
                comboBoxItems = comboBoxItemsDeficiency;
                break;                      
            case "degree_of_education":
                comboBoxItems = comboBoxItemsDegreeOfEducation;
                break;                                                                               
            case "kinship":
                comboBoxItems = comboBoxItemsKinship;
                break;
            case "permitions":
                comboBoxItems = comboBoxItemsPermition;                
                break;                                                                      
            case "pharmacological_groups":
                comboBoxItems = comboBoxItemsPharmacologicalGroup;                
                break; 
            case "pharmacological_classes":
                comboBoxItems = comboBoxItemsPharmacologicalClass;                
                break; 
            case "presentations":
                comboBoxItems = comboBoxItemsPresentation;                
                break; 
            case "laboratories":
                comboBoxItems = comboBoxItemsLaboratory;                
                break; 
            case "unities":
                comboBoxItems = comboBoxItemsUnity;                
                break;                 
            case "medicines":
                comboBoxItems = comboBoxItemsMedicine;                
                break;                
            case "providers":
                comboBoxItems = comboBoxItemsProviders;                
                break;                
            default:
                break;
        }
        
        return comboBoxItems.get( findComboBoxItemIndex( id, comboBoxItems ) );
    }    
    
    public ComboBoxItem getComboBoxCityAddressItem(int id) {        
        return comboBoxItemsCitiesAddress.get( findComboBoxItemIndex( id, comboBoxItemsCitiesAddress ) );
    }    
    
    public ComboBoxItem getComboBoxCityPlaceOfBirthItem(int id) {        
        return comboBoxItemsCitiesPlaceOfBirth.get( findComboBoxItemIndex( id, comboBoxItemsCitiesPlaceOfBirth ) );
    }    

    private int findComboBoxItemIndex(int id, ArrayList<ComboBoxItem> comboBoxItems) {
        int index = -1;
        
        for( int i = 0; i < comboBoxItems.size(); i++ ) {
            if( comboBoxItems.get(i).getId() == id ) {
                index = i;
                i = comboBoxItems.size();
            }
        }
        
        return index;
    }
}
