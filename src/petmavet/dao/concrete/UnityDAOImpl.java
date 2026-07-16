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
import petmavet.controller.UnitiesController;
import petmavet.dao.interfaces.UnityDAO;
import petmavet.model.Unity;

/**
 *
 * @author robson
 */
public class UnityDAOImpl implements UnityDAO {

    private final UnitiesController unitiesController;
    private int lastInsertDependentId;

    UnityDAOImpl(UnitiesController unitiesController) {
        this.unitiesController = unitiesController;
    }

    @Override
    public List<Unity> findAll() {
        ArrayList<Unity> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(unitiesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.unities order by initials ");

            while (resultSet.next()) {
                
                Unity unity = new Unity();
                
                unity.setId(resultSet.getInt(1));                
                unity.setInitials(resultSet.getString(2));
                unity.setDescription(resultSet.getString(3));

                result.add(unity);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

    @Override
    public List<Unity> findByTerm(String term) {
        ArrayList<Unity> result = new ArrayList<>();
        
        if( ( term == null ) || ( term.isEmpty() ) ) {
            result = (ArrayList<Unity>) findAll();
        }
        
        else {
            result = new ArrayList<>(); 

            try {
                Statement statement = DAOFactoryImpl.getConnection(unitiesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.unities where initials like '%" + term + "%' or description like '%" + term + "%' collate utf8mb4_general_ci"
                        + " order by initials ");

                while (resultSet.next()) {

                    Unity unity = new Unity();

                    unity.setId(resultSet.getInt(1));                
                    unity.setInitials(resultSet.getString(2));
                    unity.setDescription(resultSet.getString(3));

                    result.add(unity);
                }
            } catch (SQLException ex) {
                LogController.reportException(UserDAOImpl.class.getName(), ex);

            }                    
        }
        
        return result;
    }

    @Override
    public boolean update(Unity unity) {
        String query = "UPDATE `petmavet`.`unities`\n" +
            "SET\n" +            
            "`initials` = ?,\n" +                
            "`decription` = ?,\n" +                
            "`user_id_updated` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(unitiesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, unity.getInitials());
            preparedStatement.setString(column++, unity.getDescription());
            preparedStatement.setInt(column++, unity.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
                        
            preparedStatement.setInt(column++, unity.getId());
            
            row = preparedStatement.executeUpdate();            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(UserDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(Unity unity) {
        String query = "INSERT INTO `petmavet`.`unities`\n" +
            "(`initials`,\n" +             
            "`description`,\n" +                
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
            "?)";
        
        String sqlLastInsertId = "SELECT LAST_INSERT_ID()";        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(unitiesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, unity.getInitials());
            preparedStatement.setString(column++, unity.getDescription());
            preparedStatement.setInt(column++, unity.getUserId());
            preparedStatement.setInt(column++, unity.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(unitiesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertDependentId = rs.getInt(1);
                unity.setId(lastInsertDependentId);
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
    public boolean delete(Unity unity) {
        boolean valid = false;
        
        try {
            String query = "delete from unities where id = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(unitiesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, unity.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }
    
}
