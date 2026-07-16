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
import petmavet.controller.PharmacologicalClassesController;
import petmavet.dao.interfaces.PharmacologicalClassDAO;
import petmavet.model.PharmacologicalClass;

/**
 *
 * @author robson
 */
public class PharmacologicalClassDAOImpl implements PharmacologicalClassDAO {

    private final PharmacologicalClassesController pharmacologicalClassesController;
    private int lastInsertDependentId;

    PharmacologicalClassDAOImpl(PharmacologicalClassesController pharmacologicalClassesController) {
        this.pharmacologicalClassesController = pharmacologicalClassesController;
    }

    @Override
    public List<PharmacologicalClass> findAll() {
        ArrayList<PharmacologicalClass> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(pharmacologicalClassesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.pharmacological_classes order by name ");

            while (resultSet.next()) {
                
                PharmacologicalClass pharmacologicalClass = new PharmacologicalClass();
                
                pharmacologicalClass.setId(resultSet.getInt(1));                
                pharmacologicalClass.setName(resultSet.getString(2));

                result.add(pharmacologicalClass);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

    @Override
    public List<PharmacologicalClass> findByTerm(String term) {
        ArrayList<PharmacologicalClass> result = new ArrayList<>();
        
        if( ( term == null ) || ( term.isEmpty() ) ) {
            result = (ArrayList<PharmacologicalClass>) findAll();
        }
        
        else {
            result = new ArrayList<>(); 

            try {
                Statement statement = DAOFactoryImpl.getConnection(pharmacologicalClassesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.pharmacological_classes where name like '%" + term + "%' collate utf8mb4_general_ci"
                        + " order by name ");

                while (resultSet.next()) {

                    PharmacologicalClass pharmacologicalClass = new PharmacologicalClass();

                    pharmacologicalClass.setId(resultSet.getInt(1));                
                    pharmacologicalClass.setName(resultSet.getString(2));

                    result.add(pharmacologicalClass);
                }
            } catch (SQLException ex) {
                LogController.reportException(UserDAOImpl.class.getName(), ex);

            }                    
        }
        
        return result;
    }

    @Override
    public boolean update(PharmacologicalClass pharmacologicalClass) {
        String query = "UPDATE `petmavet`.`pharmacological_classes`\n" +
            "SET\n" +            
            "`name` = ?,\n" +                
            "`user_id_updated` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(pharmacologicalClassesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, pharmacologicalClass.getName());
            preparedStatement.setInt(column++, pharmacologicalClass.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
                        
            preparedStatement.setInt(column++, pharmacologicalClass.getId());
            
            row = preparedStatement.executeUpdate();            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(UserDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(PharmacologicalClass pharmacologicalClass) {
        String query = "INSERT INTO `petmavet`.`pharmacological_classes`\n" +
            "(`name`,\n" +                
            "`user_id_created`,\n" +
            "`user_id_updated`,\n" +
            "`created_at`,\n" +
            "`updated_at`)\n" +
            "VALUES\n" +
            "(?,\n" +
            "?,\n" +
            "?,\n" +
            "?,\n" +
            "?)";
        
        String sqlLastInsertId = "SELECT LAST_INSERT_ID()";        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(pharmacologicalClassesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, pharmacologicalClass.getName());
            preparedStatement.setInt(column++, pharmacologicalClass.getUserId());
            preparedStatement.setInt(column++, pharmacologicalClass.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(pharmacologicalClassesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertDependentId = rs.getInt(1);
                pharmacologicalClass.setId(lastInsertDependentId);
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
    public boolean delete(PharmacologicalClass pharmacologicalClass) {
        boolean valid = false;
        
        try {
            String query = "delete from pharmacological_classes where id = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(pharmacologicalClassesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, pharmacologicalClass.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }
    
}
