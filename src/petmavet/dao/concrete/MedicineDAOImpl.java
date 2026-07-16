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
import petmavet.controller.MedicinesController;
import petmavet.dao.interfaces.MedicineDAO;
import petmavet.model.Medicine;

/**
 *
 * @author robson
 */
public class MedicineDAOImpl implements MedicineDAO {

    private final MedicinesController medicinesController;
    private int lastInsertId;
    private int columnGlobal;

    MedicineDAOImpl(MedicinesController medicinesController) {
        this.medicinesController = medicinesController;
    }
    
    @Override
    public Medicine findById(int medicineId) {
        Medicine medicine = null;
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(medicinesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.medicines where id = " + medicineId);

            while (resultSet.next()) {
                
                medicine = new Medicine();
                
                populateMedicineFromResultSet( medicine, resultSet );                
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return medicine;        
    }

    @Override
    public List<Medicine> findAll() {
        ArrayList<Medicine> result = new ArrayList<>(); 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(medicinesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.medicines order by name ");

            while (resultSet.next()) {
                
                Medicine medicine = new Medicine();
                
                populateMedicineFromResultSet( medicine, resultSet );               

                result.add(medicine);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }

    @Override
    public List<Medicine> findByTerm(String term) {
        ArrayList<Medicine> result = new ArrayList<>();
        
        if( ( term == null ) || ( term.isEmpty() ) ) {
            result = (ArrayList<Medicine>) findAll();
        }
        
        else {
            result = new ArrayList<>(); 

            try {
                Statement statement = DAOFactoryImpl.getConnection(medicinesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
                ResultSet resultSet = statement.executeQuery("SELECT * FROM petmavet.medicines where name like '%" + term + "%' collate utf8mb4_general_ci"
                        + " order by name ");

                while (resultSet.next()) {

                    Medicine medicine = new Medicine();

                    populateMedicineFromResultSet( medicine, resultSet );

                    result.add(medicine);
                }
            } catch (SQLException ex) {
                LogController.reportException(UserDAOImpl.class.getName(), ex);

            }                    
        }
        
        return result;
    }

    @Override
    public boolean update(Medicine medicine) {
        String query = "UPDATE `petmavet`.`medicines`\n" +
            "SET\n" +            
            "`name` = ?,\n" +
            "`active_principle` = ?,\n" +
            "`pharmacological_group_id` = ?,\n" +
            "`pharmacological_class_id` = ?,\n" +
            "`presentation_id` = ?,\n" +
            "`laboratory_id` = ?,\n" +
            "`generic` = ?,\n" +
            "`requires_prescrition` = ?,\n" +
            "`unity_quantity` = ?,\n" +
            "`active_principle_quantity` = ?,\n" +
            "`unity_id` = ?,\n" +
            "`description` = ?,\n" +
            "`user_id_updated` = ?,\n" +
            "`updated_at` = ?\n" +
            "WHERE `id` = ?";
        
        boolean result = true;
        
        int row = -1;
        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(medicinesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          
            
            populatePreparedStatementFromMedicine( preparedStatement, medicine, false );
            
            preparedStatement.setInt(columnGlobal++, medicine.getId());
            
            row = preparedStatement.executeUpdate();            
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            LogController.reportException(UserDAOImpl.class.getName(), ex);
            result = false;
        }
        
        return result; 
    }

    @Override
    public boolean insert(Medicine medicine) {
        String query = "INSERT INTO `petmavet`.`medicines`\n" +
            "(`name`,\n" +  
            "`active_principle`,\n" +
            "`pharmacological_group_id`,\n" +
            "`pharmacological_class_id`,\n" +
            "`presentation_id`,\n" +
            "`laboratory_id`,\n" +
            "`generic`,\n" +
            "`requires_prescrition`,\n" +
            "`unity_quantity`,\n" +                
            "`active_principle_quantity`,\n" +
            "`unity_id`,\n" +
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

        
        try {                
            PreparedStatement preparedStatement = DAOFactoryImpl.getConnection(medicinesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);          

            populatePreparedStatementFromMedicine(preparedStatement, medicine, true);
            
            row = preparedStatement.executeUpdate();      
            
            Statement stmt = DAOFactoryImpl.getConnection(medicinesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();
            
            ResultSet rs = stmt.executeQuery(sqlLastInsertId);

            if( rs.next() ) {
                lastInsertId = rs.getInt(1);
                medicine.setId(lastInsertId);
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
    public boolean delete(Medicine medicine) {
        boolean valid = false;
        
        try {
            String query = "delete from medicines where id = ?";
            PreparedStatement preparedStmt = DAOFactoryImpl.getConnection(medicinesController.getPetMavetController().getPropertiesController().getDbHost()).prepareStatement(query);
            preparedStmt.setInt(1, medicine.getId());

            // execute the preparedstatement
            preparedStmt.execute();
            valid = true;        
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);            
        }           

        return valid;
    }

    private void populateMedicineFromResultSet(Medicine medicine, ResultSet resultSet) {
        int column = 1;
        
        try {
            medicine.setId(resultSet.getInt(column++));                
            medicine.setName(resultSet.getString(column++));
            medicine.setActivePrinciple(resultSet.getString(column++));
            medicine.setPharmacologicalGroupId(resultSet.getInt(column++));
            medicine.setPharmacologicalClassId(resultSet.getInt(column++));
            medicine.setPresentationId(resultSet.getInt(column++));
            medicine.setLaboratoryId(resultSet.getInt(column++));
            medicine.setGeneric(resultSet.getBoolean(column++));
            medicine.setRequiresPrescrition(resultSet.getBoolean(column++));
            medicine.setUnityQuantity(resultSet.getDouble(column++));
            medicine.setActivePrincipleQuantity(resultSet.getDouble(column++));
            medicine.setUnityId(resultSet.getInt(column++));
            medicine.setDescription(resultSet.getString(column++));
        } catch (SQLException ex) {
            Logger.getLogger(MedicineDAOImpl.class.getName()).log(Level.SEVERE, null, ex);
            LogController.reportException(MedicineDAOImpl.class.getName(), ex);
        }
        
        
    }

    private void populatePreparedStatementFromMedicine(PreparedStatement preparedStatement, Medicine medicine, boolean populateCreateDate) {
        
        try {
            columnGlobal = 1;                      
            
            preparedStatement.setString(columnGlobal++, medicine.getName());
            preparedStatement.setString(columnGlobal++, medicine.getActivePrinciple());
            preparedStatement.setInt(columnGlobal++, medicine.getPharmacologicalGroupId());
            preparedStatement.setInt(columnGlobal++, medicine.getPharmacologicalClassId());
            preparedStatement.setInt(columnGlobal++, medicine.getPresentationId());
            preparedStatement.setInt(columnGlobal++, medicine.getLaboratoryId());
            preparedStatement.setBoolean(columnGlobal++, medicine.isGeneric());
            preparedStatement.setBoolean(columnGlobal++, medicine.isRequiresPrescrition());
            preparedStatement.setDouble(columnGlobal++, medicine.getUnityQuantity());
            preparedStatement.setDouble(columnGlobal++, medicine.getActivePrincipleQuantity());
            preparedStatement.setInt(columnGlobal++, medicine.getUnityId());
            preparedStatement.setString(columnGlobal++, medicine.getDescription());
            
            if( populateCreateDate ) {
                preparedStatement.setInt(columnGlobal++, medicinesController.getUserId());
            }
            
            else {
                columnGlobal++;                
            }
            
            preparedStatement.setInt(columnGlobal++, medicinesController.getUserId());
            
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

    @Override
    public double getUnityQuantityByMedicineId(int medicineId) {
        double result = 0.0; 
        
        try {
            Statement statement = DAOFactoryImpl.getConnection(medicinesController.getPetMavetController().getPropertiesController().getDbHost()).createStatement();            
            ResultSet resultSet = statement.executeQuery("SELECT unity_quantity FROM petmavet.medicines where id = " + medicineId);

            if (resultSet.next()) {                
                result = resultSet.getDouble(1);
            }
        } catch (SQLException ex) {
            LogController.reportException(UserDAOImpl.class.getName(), ex);
        }        
        
        return result;
    }
    
}
