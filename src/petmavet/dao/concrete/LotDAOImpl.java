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
import java.util.logging.Level;
import java.util.logging.Logger;
import petmavet.controller.LogController;
import petmavet.controller.LotsController;
import petmavet.dao.interfaces.LotDAO;
import petmavet.model.Lot;

/**
 *
 * @author robson
 */
public class LotDAOImpl implements LotDAO {

    private final LotsController lotsController;
    private int lastInsertDependentId;
    private int columnGlobal;

    LotDAOImpl(LotsController lotsController) {
        this.lotsController = lotsController;
    }
    
    @Override
    public Lot findById(int lotId) {
        Lot lot = null;
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(lotsController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.lots where id = " + lotId);

            while (resultSet.next()) {
                
                lot = new Lot();
                
                populateLotFromResultSet( lot, resultSet );                
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return lot;        
    }    

    @Override
    public List<Lot> findAll() {
        ArrayList<Lot> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(lotsController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.lots order by name ");

            while (resultSet.next()) {
                
                Lot lot = new Lot();
                
                populateLotFromResultSet( lot, resultSet );     

                result.add(lot);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

    @Override
    public List<Lot> findByTerm(String term) {
        ArrayList<Lot> result = new ArrayList<>();
        
        if( ( term == null ) || ( term.isEmpty() ) ) {
            result = (ArrayList<Lot>) findAll();
        }
        
        else {
            result = new ArrayList<>(); 

            try {
                Statement statement = DAOFactoryImpl.getConnection(lotsController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.lots where name like '%" + term + "%' collate utf8mb4_general_ci"
                        + " order by name ");

                while (resultSet.next()) {

                    Lot lot = new Lot();

                    populateLotFromResultSet( lot, resultSet );

                    result.add(lot);
                }
            } catch (SQLException ex) {
                LogController.reportException(UserDAOImpl.class.getName(), ex);

            }                    
        }
        
        return result;
    }
    
    @Override
    public List<Lot> findByTermWithMedicine( String term ) {
        ArrayList<Lot> result = new ArrayList<>();
        
        String query = "SELECT * FROM `petmavet`.`lots`\n" +
            "INNER JOIN `petmavet`.`medicines` on `petmavet`.`medicines`.`id` = `petmavet`.`lots`.`medicine_id`\n" +
            "WHERE `petmavet`.`lots`.`name` like '%" + term + "%'\n" +
            "OR `petmavet`.`lots`.`barcode` like '%" + term + "%'\n" +
            "OR `petmavet`.`medicines`.`name` like '%" + term + "%'\n" +
            "OR `petmavet`.`medicines`.`active_principle` like '%" + term + "%'";

        try {
            Statement statement = DAOFactoryImpl.getConnection(lotsController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {

                Lot lot = new Lot();

                populateLotFromResultSet( lot, resultSet );

                result.add(lot);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);

        }        
        
        return result;
    }

    @Override
    public boolean update(Lot lot) {
        String query = "UPDATE `petmavet`.`lots`\n" +
            "SET\n" +
            "`name` = ?,\n" +
            "`medicine_id` = ?,\n" +
            "`provider_id` = ?,\n" +
            "`unit_purchase_price` = ?,\n" +
            "`unit_selling_price` = ?,\n" +
            "`total_amount` = ?,\n" +
            "`remaining_amount` = ?,\n" +
            "`used_unit_quantity` = ?,\n" +
            "`manufacturing_date` = ?,\n" +
            "`expiration_date` = ?,\n" +
            "`barcode` = ?,\n" +
            "`user_id_created` = ?,\n" +
            "`user_id_updated` = ?,\n" +
            "`created_at` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(lotsController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          

            populatePreparedStatementFromLot( preparedStatement, lot, false );
                        
            preparedStatement.setInt(columnGlobal++, lot.getId());
            
            row = preparedStatement.executeUpdate();            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(LotDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(Lot lot) {
        String query = "INSERT INTO `petmavet`.`lots`\n" +
            "(`name`,\n" +                
            "`medicine_id`,\n" +
            "`provider_id`,\n" +
            "`unit_purchase_price`,\n" +
            "`unit_selling_price`,\n" +
            "`total_amount`,\n" +
            "`remaining_amount`,\n" +
            "`used_unit_quantity`,\n" +
            "`manufacturing_date`,\n" +
            "`expiration_date`,\n" +
            "`barcode`,\n" +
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
            "?,\n" +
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
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(lotsController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          

            populatePreparedStatementFromLot( preparedStatement, lot, true );
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(lotsController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertDependentId = rs.getInt(1);
                lot.setId(lastInsertDependentId);
            }
            
            else {
                row = -1;
                result = false;
            }            
            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(LotDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result;
    }

    @Override
    public boolean delete(Lot lot) {
        boolean valid = false;
        
        try {
            String query = "delete from lots where id = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(lotsController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, lot.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }

    private void populateLotFromResultSet(Lot lot, ResultSet resultSet) {
        int column = 1;
        
        try {
            lot.setId(resultSet.getInt(column++));                
            lot.setName(resultSet.getString(column++));
            lot.setMedicineId(resultSet.getInt(column++));
            lot.setProviderId(resultSet.getInt(column++));
            lot.setUnitPurchasePrice(resultSet.getDouble(column++));
            lot.setUnitSellingPrice(resultSet.getDouble(column++));
            lot.setTotalAmount(resultSet.getInt(column++));
            lot.setRemainingAmount(resultSet.getInt(column++));
            lot.setUsedUnityQuantity(resultSet.getDouble(column++));
            lot.setManufacturingDate(resultSet.getDate(column++));
            lot.setExpirationDate(resultSet.getDate(column++));
            lot.setBarCode(resultSet.getString(column++));
        } catch (SQLException ex) {
            Logger.getLogger(LotDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(LotDAOImpl.class.getName(), ex);
        }
    }

    private void populatePreparedStatementFromLot(PreparedStatement preparedStatement, Lot lot, boolean populateCreateDate) {
        try {
            columnGlobal = 1;                      
            
            preparedStatement.setString(columnGlobal++, lot.getName());
            preparedStatement.setInt(columnGlobal++, lot.getMedicineId());
            preparedStatement.setInt(columnGlobal++, lot.getProviderId());
            preparedStatement.setDouble(columnGlobal++, lot.getUnitPurchasePrice());
            preparedStatement.setDouble(columnGlobal++, lot.getUnitSellingPrice());
            preparedStatement.setInt(columnGlobal++, lot.getTotalAmount());
            preparedStatement.setInt(columnGlobal++, lot.getRemainingAmount());
            preparedStatement.setDouble(columnGlobal++, lot.getUsedUnityQuantity());
            preparedStatement.setDate(columnGlobal++, new java.sql.Date(lot.getManufacturingDate().getTime()));
            preparedStatement.setDate(columnGlobal++, new java.sql.Date(lot.getExpirationDate().getTime()));
            preparedStatement.setString(columnGlobal++, lot.getBarCode());
            
            if( populateCreateDate ) {
                preparedStatement.setInt(columnGlobal++, lotsController.getUserId());
            }
            
            else {
                columnGlobal++;                
            }
            
            preparedStatement.setInt(columnGlobal++, lotsController.getUserId());
            
            if( populateCreateDate ) {
                preparedStatement.setTimestamp(columnGlobal++, new Timestamp( (new Date()).getTime() ));
            }
            
            else {
                columnGlobal++;
            }
            
            preparedStatement.setTimestamp(columnGlobal++, new Timestamp( (new Date()).getTime() )); 
        } catch (SQLException ex) {
            Logger.getLogger(MedicineDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
