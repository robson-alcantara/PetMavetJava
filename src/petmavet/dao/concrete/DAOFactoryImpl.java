package petmavet.dao.concrete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import petmavet.controller.JComboBoxModelController;
import petmavet.controller.LaboratoriesController;
import petmavet.controller.LogController;
import petmavet.controller.LotsController;
import petmavet.controller.MedicinesController;
import petmavet.controller.PharmacologicalClassesController;
import petmavet.controller.PharmacologicalGroupsController;
import petmavet.controller.PresentationsController;
import petmavet.controller.ProvidersController;
import petmavet.controller.SalesController;
import petmavet.controller.UnitiesController;
import petmavet.controller.UsersController;
import petmavet.dao.interfaces.DAOFactory;
import petmavet.dao.interfaces.JComboBoxItensDAO;
import petmavet.dao.interfaces.LaboratoryDAO;
import petmavet.dao.interfaces.LotDAO;
import petmavet.dao.interfaces.MedicineDAO;
import petmavet.dao.interfaces.PharmacologicalClassDAO;
import petmavet.dao.interfaces.PharmacologicalGroupDAO;
import petmavet.dao.interfaces.PresentationDAO;
import petmavet.dao.interfaces.ProviderDAO;
import petmavet.dao.interfaces.SaleDAO;
import petmavet.dao.interfaces.UnityDAO;
import petmavet.dao.interfaces.UserDAO;

public final class DAOFactoryImpl implements DAOFactory{
    public static Connection getConnection( String host) {
        return DataBaseConnection.getConnection(host);
    }
    
    public static String getUser() {
        return DataBaseConnection.getUser();
    }

    public static String getPassword() {
        return DataBaseConnection.getPassword();
    }    

    @Override
    public UserDAO getUserDAO(UsersController userController) {
        return new UserDAOImpl(userController);
    }

    @Override
    public JComboBoxItensDAO getJComboBoxItensDAO(JComboBoxModelController jComboBoxModelController) {
        return new JComboBoxItensDAOImpl(jComboBoxModelController);
    }

    @Override
    public PharmacologicalGroupDAO getPharmacologicalGroupDAO(PharmacologicalGroupsController pharmacologicalGroupsController) {
        return new PharmacologicalGroupDAOImpl(pharmacologicalGroupsController);
    }
    
    @Override
    public PresentationDAO getPresentationDAO(PresentationsController presentationsController) {
        return new PresentationDAOImpl(presentationsController);
    }    
    
    @Override
    public LaboratoryDAO getLaboratoryDAO(LaboratoriesController laboratoriesController) {
        return new LaboratoryDAOImpl(laboratoriesController);
    }  

    @Override
    public PharmacologicalClassDAO getPharmacologicalClassDAO(PharmacologicalClassesController pharmacologicalClassesController) {
        return new PharmacologicalClassDAOImpl(pharmacologicalClassesController);
    }

    @Override
    public UnityDAO getUnityDAO(UnitiesController unitiesController) {
        return new UnityDAOImpl(unitiesController);
    }   
    
    @Override
    public ProviderDAO getProviderDAO(ProvidersController providersController) {
        return new ProviderDAOImpl(providersController);
    }    
    
    @Override
    public MedicineDAO getMedicineDAO(MedicinesController medicinesController) {
        return new MedicineDAOImpl(medicinesController);
    }  

    @Override
    public LotDAO getLotDAO(LotsController lotsController) {
        return new LotDAOImpl(lotsController);
    }      
    
    @Override
    public SaleDAO getSaleDAO(SalesController salesController) {
        return new SaleDAOImpl(salesController);
    }    
    
    private static class DataBaseConnection {

        private static volatile DataBaseConnection DataBaseConnection;
        private static Connection connection;
        private final static String user = "funpref";
        private final static String password = "fund0pr3v1";
//        private final static String user = "chemtech";
//        private final static String password = "chemtech";        

        private DataBaseConnection(String host) throws Exception {            
            String url = "jdbc:mysql://" + host + "/petmavet?useUnicode=true&characterEncoding=utf-8";            
            
            try {
                Class.forName("com.mysql.jdbc.Driver");
                connection = DriverManager.getConnection(url, user, password);
                
            } catch (SQLException ex) {
                LogController.reportException(DataBaseConnection.class.getName(), ex);
                throw ex;
            }
        }

        public static Connection getConnection(String host) {
            if (DataBaseConnection == null) {
                synchronized (DataBaseConnection.class) {
                    if (DataBaseConnection == null) {
                        try {
                            DataBaseConnection = new DataBaseConnection( host );
                        } catch (Exception e) {
                            e.printStackTrace(System.out);
                            LogController.reportException(DataBaseConnection.class.getName(), e);                            
                            return null;
                        }
                    }
                }
            }
            return DataBaseConnection.connection;
        }

        public static void closeConnection() {
            if (connection != null) {
                try {
                    connection.close();
                } catch (Exception ex) {
                    LogController.reportException(DataBaseConnection.class.getName(), ex);
                }
            }
        }

        public static String getUser() {
            return user;
        }

        public static String getPassword() {
            return password;
        }
        
        
    }
    
}
