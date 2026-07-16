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
import petmavet.controller.LaboratoriesController;
import petmavet.dao.interfaces.LaboratoryDAO;
import petmavet.model.Laboratory;

/**
 *
 * @author robson
 */
public class LaboratoryDAOImpl implements LaboratoryDAO {

    private final LaboratoriesController laboratoriesController;
    private int lastInsertDependentId;

    LaboratoryDAOImpl(LaboratoriesController laboratoriesController) {
        this.laboratoriesController = laboratoriesController;
    }

    @Override
    public List<Laboratory> findAll() {
        ArrayList<Laboratory> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(laboratoriesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.laboratories order by name ");

            while (resultSet.next()) {
                
                Laboratory laboratory = new Laboratory();
                
                laboratory.setId(resultSet.getInt(1));                
                laboratory.setName(resultSet.getString(2));

                result.add(laboratory);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

    @Override
    public List<Laboratory> findByTerm(String term) {
        ArrayList<Laboratory> result = new ArrayList<>();
        
        if( ( term == null ) || ( term.isEmpty() ) ) {
            result = (ArrayList<Laboratory>) findAll();
        }
        
        else {
            result = new ArrayList<>(); 

            try {
                Statement statement = DAOFactoryImpl.getConnection(laboratoriesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.laboratories where name like '%" + term + "%' collate utf8mb4_general_ci"
                        + " order by name ");

                while (resultSet.next()) {

                    Laboratory laboratory = new Laboratory();

                    laboratory.setId(resultSet.getInt(1));                
                    laboratory.setName(resultSet.getString(2));

                    result.add(laboratory);
                }
            } catch (SQLException ex) {
                LogController.reportException(UserDAOImpl.class.getName(), ex);

            }                    
        }
        
        return result;
    }

    @Override
    public boolean update(Laboratory laboratory) {
        String query = "UPDATE `petmavet`.`laboratories`\n" +
            "SET\n" +            
            "`name` = ?,\n" +                
            "`user_id_updated` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(laboratoriesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, laboratory.getName());
            preparedStatement.setInt(column++, laboratory.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
                        
            preparedStatement.setInt(column++, laboratory.getId());
            
            row = preparedStatement.executeUpdate();            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(UserDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(Laboratory laboratory) {
        String query = "INSERT INTO `petmavet`.`laboratories`\n" +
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
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(laboratoriesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, laboratory.getName());
            preparedStatement.setInt(column++, laboratory.getUserId());
            preparedStatement.setInt(column++, laboratory.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(laboratoriesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertDependentId = rs.getInt(1);
                laboratory.setId(lastInsertDependentId);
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
    public boolean delete(Laboratory laboratory) {
        boolean valid = false;
        
        try {
            String query = "delete from laboratories where id = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(laboratoriesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, laboratory.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }
    
}
