package petmavet.dao.interfaces;

import petmavet.controller.JComboBoxModelController;
import petmavet.controller.LaboratoriesController;
import petmavet.controller.LotsController;
import petmavet.controller.MedicinesController;
import petmavet.controller.PharmacologicalClassesController;
import petmavet.controller.PharmacologicalGroupsController;
import petmavet.controller.PresentationsController;
import petmavet.controller.ProvidersController;
import petmavet.controller.SalesController;
import petmavet.controller.UnitiesController;
import petmavet.controller.UsersController;

public interface DAOFactory {
    
    public UserDAO getUserDAO( UsersController usersController );    
    
    public JComboBoxItensDAO getJComboBoxItensDAO( JComboBoxModelController jComboBoxModelController );
    
    public PharmacologicalGroupDAO getPharmacologicalGroupDAO( PharmacologicalGroupsController pharmacologicalGroupsController );
    
    public PharmacologicalClassDAO getPharmacologicalClassDAO( PharmacologicalClassesController pharmacologicalClassesController );
    
    public PresentationDAO getPresentationDAO( PresentationsController presentationsController );
    
    public LaboratoryDAO getLaboratoryDAO( LaboratoriesController laboritoriesController );
    
    public UnityDAO getUnityDAO( UnitiesController unitiesController );
    
    public ProviderDAO getProviderDAO( ProvidersController providersController );
    
    public MedicineDAO getMedicineDAO( MedicinesController medicinesController );    
    
    public LotDAO getLotDAO( LotsController lotsController );    
    
    public SaleDAO getSaleDAO( SalesController salesController );

}
