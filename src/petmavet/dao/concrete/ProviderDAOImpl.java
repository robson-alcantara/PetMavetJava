/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.concrete;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import petmavet.controller.LogController;
import petmavet.controller.ProvidersController;
import petmavet.dao.interfaces.ProviderDAO;
import petmavet.model.Provider;

/**
 *
 * @author robson
 */
public class ProviderDAOImpl implements ProviderDAO {

    private final ProvidersController providersController;
    private int lastInsertDependentId;

    ProviderDAOImpl(ProvidersController providersController) {
        this.providersController = providersController;
    }

    @Override
    public List<Provider> findAll() {
        ArrayList<Provider> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(providersController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.providers order by name ");

            while (resultSet.next()) {
                
                Provider provider = new Provider();
                
                provider.setId(resultSet.getInt(1));     
                provider.setName(resultSet.getString(2));
                provider.setPhone(resultSet.getString(3));
                provider.setContactName(resultSet.getString(4));
                provider.setContactPhone(resultSet.getString(5));

                result.add(provider);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

    @Override
    public List<Provider> findByTerm(String term) {
        ArrayList<Provider> result = new ArrayList<>();
        
        if( ( term == null ) || ( term.isEmpty() ) ) {
            result = (ArrayList<Provider>) findAll();
        }
        
        else {
            result = new ArrayList<>(); 

            try {
                Statement statement = DAOFactoryImpl.getConnection(providersController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.providers where phone like '%" + term + "%' or name like '%" + term + "%' collate utf8mb4_general_ci" +
                        " or contact_phone like '%" + term + "%' or contact_name like '%" + term + "%' collate utf8mb4_general_ci"
                        + " order by name ");

                while (resultSet.next()) {

                    Provider provider = new Provider();

                    provider.setId(resultSet.getInt(1));                
                    provider.setName(resultSet.getString(2));
                    provider.setPhone(resultSet.getString(3));
                    provider.setContactName(resultSet.getString(4));
                    provider.setContactPhone(resultSet.getString(5));

                    result.add(provider);
                }
            } catch (SQLException ex) {
                LogController.reportException(UserDAOImpl.class.getName(), ex);

            }                    
        }
        
        return result;
    }

    @Override
    public boolean update(Provider provider) {
        String query = "UPDATE `petmavet`.`providers`\n" +
            "SET\n" +            
            "`name` = ?,\n" +                
            "`phone` = ?,\n" +                
            "`contact_name` = ?,\n" +                
            "`contact_phone` = ?,\n" +                  
            "`user_id_updated` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(providersController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, provider.getName());
            preparedStatement.setString(column++, provider.getPhone());
            preparedStatement.setString(column++, provider.getContactName());
            preparedStatement.setString(column++, provider.getContactPhone());            
            preparedStatement.setInt(column++, provider.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
                        
            preparedStatement.setInt(column++, provider.getId());
            
            row = preparedStatement.executeUpdate();            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(UserDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(Provider provider) {
        String query = "INSERT INTO `petmavet`.`providers`\n" +
            "(`name`,\n" +             
            "`phone`,\n" +                
            "`contact_name`,\n" +             
            "`contact_phone`,\n" +                                
            "`user_id_created`,\n" +
            "`user_id_updated`,\n" +
            "`created_at`,\n" +
            "`updated_at`)\n" +
            "VALUES\n" +
            "(?,\n" +
            "?,\n" +
            "?,\n" +
            "?,\n" +
            "?,\n" +                
            "?,\n" +
            "?,\n" +
            "?)";
        
        String sqlLastInsertId = "SELECT LAST_INSERT_ID()";        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(providersController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, provider.getName());
            preparedStatement.setString(column++, provider.getPhone());
            preparedStatement.setString(column++, provider.getContactName());
            preparedStatement.setString(column++, provider.getContactPhone());  
            preparedStatement.setInt(column++, provider.getUserId());
            preparedStatement.setInt(column++, provider.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(providersController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertDependentId = rs.getInt(1);
                provider.setId(lastInsertDependentId);
            }
            
            else {
                row = -1;
                result = false;
            }            
            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(UserDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result;
    }

    @Override
    public boolean delete(Provider provider) {
        boolean valid = false;
        
        try {
            String query = "delete from providers where id = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(providersController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, provider.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }
    
}
