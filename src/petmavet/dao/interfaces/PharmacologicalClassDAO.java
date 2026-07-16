/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.PharmacologicalClass;

/**
 *
 * @author robson
 */
public interface PharmacologicalClassDAO {
    public List<PharmacologicalClass> findAll(); 
    
    public List<PharmacologicalClass> findByTerm(String term);

    public boolean update(PharmacologicalClass user);

    public boolean insert(PharmacologicalClass user);
    
    public boolean delete(PharmacologicalClass user);    
}
