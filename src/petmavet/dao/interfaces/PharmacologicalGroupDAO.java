/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.PharmacologicalGroup;

/**
 *
 * @author robson
 */
public interface PharmacologicalGroupDAO {
    public List<PharmacologicalGroup> findAll(); 
    
    public List<PharmacologicalGroup> findByTerm(String term);

    public boolean update(PharmacologicalGroup user);

    public boolean insert(PharmacologicalGroup user);
    
    public boolean delete(PharmacologicalGroup user);    
}
