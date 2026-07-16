/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.Lot;

/**
 *
 * @author robson
 */
public interface LotDAO {
    
    public Lot findById(int lotId);
    
    public List<Lot> findByTermWithMedicine(String term);
    
    public List<Lot> findAll(); 
    
    public List<Lot> findByTerm(String term);

    public boolean update(Lot user);

    public boolean insert(Lot user);
    
    public boolean delete(Lot user);    


}
