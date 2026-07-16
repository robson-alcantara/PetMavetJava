/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.Medicine;

/**
 *
 * @author robson
 */
public interface MedicineDAO {
    public Medicine findById(int medicineId);
    
    public List<Medicine> findAll(); 
    
    public List<Medicine> findByTerm(String term);

    public boolean update(Medicine user);

    public boolean insert(Medicine user);
    
    public boolean delete(Medicine user);    

    public double getUnityQuantityByMedicineId(int medicineId);    
}
