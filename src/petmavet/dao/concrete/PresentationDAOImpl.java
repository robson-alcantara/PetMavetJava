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
import petmavet.controller.PresentationsController;
import petmavet.dao.interfaces.PresentationDAO;
import petmavet.model.Presentation;

/**
 *
 * @author robson
 */
public class PresentationDAOImpl implements PresentationDAO {

    private final PresentationsController presentationController;
    private int lastInsertDependentId;

    PresentationDAOImpl(PresentationsController presentationController) {
        this.presentationController = presentationController;
    }

    @Override
    public List<Presentation> findAll() {
        ArrayList<Presentation> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(presentationController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.presentations order by name ");

            while (resultSet.next()) {
                
                Presentation presentation = new Presentation();
                
                presentation.setId(resultSet.getInt(1));                
                presentation.setName(resultSet.getString(2));

                result.add(presentation);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

    @Override
    public List<Presentation> findByTerm(String term) {
        ArrayList<Presentation> result = new ArrayList<>();
        
        if( ( term == null ) || ( term.isEmpty() ) ) {
            result = (ArrayList<Presentation>) findAll();
        }
        
        else {
            result = new ArrayList<>(); 

            try {
                Statement statement = DAOFactoryImpl.getConnection(presentationController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.presentations where name like '%" + term + "%' collate utf8mb4_general_ci"
                        + " order by name ");

                while (resultSet.next()) {

                    Presentation presentation = new Presentation();

                    presentation.setId(resultSet.getInt(1));                
                    presentation.setName(resultSet.getString(2));

                    result.add(presentation);
                }
            } catch (SQLException ex) {
                LogController.reportException(UserDAOImpl.class.getName(), ex);

            }                    
        }
        
        return result;
    }

    @Override
    public boolean update(Presentation presentation) {
        String query = "UPDATE `petmavet`.`presentations`\n" +
            "SET\n" +            
            "`name` = ?,\n" +                
            "`user_id_updated` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(presentationController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, presentation.getName());
            preparedStatement.setInt(column++, presentation.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
                        
            preparedStatement.setInt(column++, presentation.getId());
            
            row = preparedStatement.executeUpdate();            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(UserDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(Presentation presentation) {
        String query = "INSERT INTO `petmavet`.`presentations`\n" +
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
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(presentationController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            preparedStatement.setString(column++, presentation.getName());
            preparedStatement.setInt(column++, presentation.getUserId());
            preparedStatement.setInt(column++, presentation.getUserId());
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            preparedStatement.setTimestamp(column++, new Timestamp( (new Date()).getTime() ));
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(presentationController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertDependentId = rs.getInt(1);
                presentation.setId(lastInsertDependentId);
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
    public boolean delete(Presentation presentation) {
        boolean valid = false;
        
        try {
            String query = "delete from presentations where id = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(presentationController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, presentation.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }
    
}
