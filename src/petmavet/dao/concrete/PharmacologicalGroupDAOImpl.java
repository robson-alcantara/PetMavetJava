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
import petmavet.controller.PharmacologicalGroupsController;
import petmavet.dao.interfaces.PharmacologicalGroupDAO;
import petmavet.model.PharmacologicalGroup;

/**
 *
 * @author robson
 */
public class PharmacologicalGroupDAOImpl implements PharmacologicalGroupDAO {

    private final PharmacologicalGroupsController pharmacologicalGroupsController;
    private int lastInsertDependentId;

    PharmacologicalGroupDAOImpl(PharmacologicalGroupsController pharmacologicalGroupsController) {
        this.pharmacologicalGroupsController = pharmacologicalGroupsController;
    }

    @Override
    public List<PharmacologicalGroup> findAll() {
        ArrayList<PharmacologicalGroup> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(pharmacologicalGroupsController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.pharmacological_groups order by name ");

            while (resultSet.next()) {
                
                PharmacologicalGroup pharmacologicalGroup = new PharmacologicalGroup();
                
                pharmacologicalGroup.setId(resultSet.getInt(1));                
                pharmacologicalGroup.setName(resultSet.getString(2));

                result.add(pharmacologicalGroup);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

    @Override
    public List<PharmacologicalGroup> findByTerm(String term) {
        ArrayList<PharmacologicalGroup> result = new ArrayList<>();
        
        if( ( term == null ) || ( term.isEmpty() ) ) {
            result = (ArrayList<PharmacologicalGroup>) findAll();
        }
        
        else {
            result = new ArrayList<>(); 

            try {
                Statement statement = DAOFactoryImpl.getConnection(pharmacologicalGroupsController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.pharmacological_groups where name like '%" + term + "%' collate utf8mb4_general_ci"
                        + " order by name ");

                while (resultSet.next()) {

                    PharmacologicalGroup pharmacologicalGroup = new PharmacologicalGroup();

                    pharmacologicalGroup.setId(resultSet.getInt(1));                
                    pharmacologicalGroup.setName(resultSet.getString(2));

                    result.add(pharmacologicalGroup);
                }
            } catch (SQLException ex) {
                LogController.reportException(UserDAOImpl.class.getName(), ex);

            }                    
        }
        
        return result;
    }

    @Override
    public boolean update(PharmacologicalGroup pharmacologicalGroup) {
        String query = "UPDATE `petmavet`.`pharmacological_groups`\n" +
            "SET\n" +            
            "`name` = ?,\n" +                
            "`user_id_updated` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(pharmacologicalGroupsController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, pharmacologicalGroup.getName());
            preparedStatement.setInt(column++, pharmacologicalGroup.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
                        
            preparedStatement.setInt(column++, pharmacologicalGroup.getId());
            
            row = preparedStatement.executeUpdate();            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(UserDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(PharmacologicalGroup pharmacologicalGroup) {
        String query = "INSERT INTO `petmavet`.`pharmacological_groups`\n" +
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
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(pharmacologicalGroupsController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, pharmacologicalGroup.getName());
            preparedStatement.setInt(column++, pharmacologicalGroup.getUserId());
            preparedStatement.setInt(column++, pharmacologicalGroup.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(pharmacologicalGroupsController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertDependentId = rs.getInt(1);
                pharmacologicalGroup.setId(lastInsertDependentId);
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
    public boolean delete(PharmacologicalGroup pharmacologicalGroup) {
        boolean valid = false;
        
        try {
            String query = "delete from pharmacological_groups where id = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(pharmacologicalGroupsController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, pharmacologicalGroup.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }
    
}
