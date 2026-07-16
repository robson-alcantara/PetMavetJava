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
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import petmavet.controller.LogController;
import petmavet.controller.SalesController;
import petmavet.dao.interfaces.SaleDAO;
import petmavet.model.Sale;
import petmavet.model.SaleItem;

/**
 *
 * @author robson
 */
public class SaleDAOImpl implements SaleDAO {

    private final SalesController salesController;
    private int lastInsertSaleId;
    private int columnGlobal;

    SaleDAOImpl(SalesController salesController) {
        this.salesController = salesController;
    }

    @Override
    public List<Sale> findAll() {
        ArrayList<Sale> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.sales order created_at desc ");

            while (resultSet.next()) {
                
                Sale sale = new Sale();
                
                populateSaleFromResultSet( sale, resultSet );     

                result.add(sale);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

//    @Override
//    public List<Sale> findByTerm(String term) {
//        ArrayList<Sale> result = new ArrayList<>();
//        
//        if( ( term == null ) || ( term.isEmpty() ) ) {
//            result = (ArrayList<Sale>) findAll();
//        }
//        
//        else {
//            result = new ArrayList<>(); 
//
//            try {
//                Statement statement = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
//                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.sales where name like '%" + term + "%' collate utf8mb4_general_ci"
//                        + " order by name ");
//
//                while (resultSet.next()) {
//
//                    Sale sale = new Sale();
//
//                    populateSaleFromResultSet( sale, resultSet );
//
//                    result.add(sale);
//                }
//            } catch (SQLException ex) {
//                LogController.reportException(UserDAOImpl.class.getName(), ex);
//
//            }                    
//        }
//        
//        return result;
//    }

    @Override
    public boolean update(Sale sale) {
        String query = "UPDATE `petmavet`.`sales`\n" +
            "SET\n" +
            "`items_total_quantity` = ?,\n" +
            "`total_value` = ?,\n" +
            "`discount_rate` = ?,\n" +
            "`discount_value` = ?,\n" +
            "`value_to_pay` = ?,\n" +
            "`active` = ?,\n" +
            "`user_id_created` = ?,\n" +
            "`user_id_updated` = ?,\n" +
            "`created_at` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          

            populatePreparedStatementFromSale( preparedStatement, sale, false );
                        
            preparedStatement.setInt(columnGlobal++, sale.getId());
            
            row = preparedStatement.executeUpdate();   
            
            updateSaleItems( sale.getSaleItems() );
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(SaleDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(Sale sale) {
        String query = "INSERT INTO `petmavet`.`sales`\n" +
            "(`items_total_quantity`,\n" +                
            "`total_value`,\n" +
            "`discount_rate`,\n" +
            "`discount_value`,\n" +
            "`value_to_pay`,\n" +
            "`active`,\n" +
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
            "?)";
        
        String sqlLastInsertId = "SELECT LAST_INSERT_ID()";        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          

            populatePreparedStatementFromSale( preparedStatement, sale, true );
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertSaleId = rs.getInt(1);
                sale.setId(lastInsertSaleId);
                
                insertSaleItems( sale.getSaleItems() );
            }
            
            else {
                row = -1;
                result = false;
            }            
            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(SaleDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result;
    }

    @Override
    public boolean delete(Sale sale) {
        boolean valid = false;
        
        try {
            String query = "UPDATE `petmavet`.`sales`\n" +
            "SET\n" +
            "`active` = 0,\n" +
            "WHERE `id` = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, sale.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }

    private void populateSaleFromResultSet(Sale sale, ResultSet resultSet) {
        int column = 1;
        
        try {
            sale.setId(resultSet.getInt(column++));  
            sale.setItemsTotalQuantity(resultSet.getInt(column++));
            sale.setTotalValue(resultSet.getDouble(column++));
            sale.setDiscountRate(resultSet.getDouble(column++));
            sale.setDiscountValue(resultSet.getDouble(column++));
            sale.setValueToPay(resultSet.getDouble(column++));
            sale.setActive(resultSet.getBoolean(column++));
            sale.setUsedUnityQuantity(resultSet.getDouble(column++));
            sale.setSaleItems( findSaleItemsBySaleId( sale.getId() ) );
        } catch (SQLException ex) {
            Logger.getLogger(SaleDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(SaleDAOImpl.class.getName(), ex);
        }
    }

    private void populatePreparedStatementFromSale(PreparedStatement preparedStatement, Sale sale, boolean populateCreateDate) {
        try {
            columnGlobal = 1;                      
            
            preparedStatement.setInt(columnGlobal++, sale.getItemsTotalQuantity());
            preparedStatement.setDouble(columnGlobal++, sale.getTotalValue());
            
            if( sale.getDiscountRate() != null ) {
                preparedStatement.setDouble(columnGlobal++, sale.getDiscountRate());                
            }
            
            else {
                preparedStatement.setNull(columnGlobal++, Types.DECIMAL);
            }
            
            if( sale.getDiscountValue()!= null ) {
                preparedStatement.setDouble(columnGlobal++, sale.getDiscountValue());                
            }
            
            else {
                preparedStatement.setNull(columnGlobal++, Types.DECIMAL);
            }            
            
            
            preparedStatement.setDouble(columnGlobal++, sale.getValueToPay());
            preparedStatement.setBoolean(columnGlobal++, sale.isActive());
            
            if( populateCreateDate ) {
                preparedStatement.setInt(columnGlobal++, salesController.getUserId());
            }
            
            else {
                columnGlobal++;                
            }
            
            preparedStatement.setInt(columnGlobal++, salesController.getUserId());
            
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

    private ArrayList<SaleItem> findSaleItemsBySaleId(int saleId) {
        ArrayList<SaleItem>  saleItems = new ArrayList<SaleItem>();
        SaleItem saleItem;
        
        String query = "SELECT * FROM petmavet.sale_items\n"
                + "where sale_id = " + saleId + "\n"
                + "order id";
        
        int column = 1;
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                
                saleItem = new SaleItem();
                
                saleItem.setId(resultSet.getInt(column++));
                saleItem.setSaleId(resultSet.getInt(column++));
                saleItem.setLotId(resultSet.getInt(column++));
                saleItem.setQuantity(resultSet.getInt(column++));
                saleItem.setUnitValue(resultSet.getDouble(column++));
                saleItem.setTotalValue(resultSet.getDouble(column++));

                saleItems.add(saleItem);
            }
        } catch (SQLException ex) {
            LogController.reportException(SaleDAOImpl.class.getName(), ex);
        } 
        
        return saleItems;        
    }
    
    private boolean insertSaleItems(ArrayList<SaleItem> saleItems) {
        String query = "INSERT INTO `petmavet`.`sale_items`\n" +
            "(`sale_id`,\n" +
            "`lot_id`,\n" +
            "`quantity`,\n" +
            "`unity_value`,\n" +
            "`total_value`)\n" +
            "VALUES\n" +
            "(?,\n" +
            "?,\n" +
            "?,\n" +
            "?,\n" +
            "?);";
        
        String sqlLastInsertId = "SELECT LAST_INSERT_ID()";        
        boolean result = true;
        
        int row = -1;
        int column = 1;
        
        for( SaleItem saleItem : saleItems) {
            try {                
                PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          

                populatePreparedStatementFromSaleItem(preparedStatement, saleItem, true );

                row = preparedStatement.executeUpdate();      

                Statement stmt = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();

                ResultSet rs = stmt.executeQuery(sqlLastInsertId);

                if( rs.next() ) {
                    saleItem.setId(rs.getInt(1));
                }

                else {
                    row = -1;
                    result = false;
                }            

            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
                LogController.reportException(SaleDAOImpl.class.getName(), ex);
                result = false;
            }
        }
        
        return result;
    }    

    private boolean updateSaleItems(ArrayList<SaleItem> saleItems) {
        String query = "UPDATE `petmavet`.`sale_items`\n" +
            "SET\n" +
            "`id` = ?,\n" +
            "`sale_id` = ?,\n" +
            "`lot_id` = ?,\n" +
            "`quantity` = ?,\n" +
            "`unity_value` = ?,\n" +
            "`total_value` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        int row = -1;
        
        for( SaleItem saleItem : saleItems) {        
            try {                
                PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(salesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          

                populatePreparedStatementFromSaleItem( preparedStatement, saleItem, false );

                preparedStatement.setInt(columnGlobal++, saleItem.getId());

                row = preparedStatement.executeUpdate();   
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
                LogController.reportException(SaleDAOImpl.class.getName(), ex);
                result = false;
            }
        }
        
        return result;
    }

    private void populatePreparedStatementFromSaleItem(PreparedStatement preparedStatement, SaleItem saleItem, boolean populateCreateDate) {
        try {
            columnGlobal = 1;                      
            
            preparedStatement.setInt(columnGlobal++, lastInsertSaleId);
            preparedStatement.setInt(columnGlobal++, saleItem.getLotId());
            preparedStatement.setInt(columnGlobal++, saleItem.getQuantity());
            preparedStatement.setDouble(columnGlobal++, saleItem.getUnitValue());
            preparedStatement.setDouble(columnGlobal++, saleItem.getTotalValue());
        } catch (SQLException ex) {
            Logger.getLogger(MedicineDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }    
}
