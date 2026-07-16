/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.Unity;

/**
 *
 * @author robson
 */
public interface UnityDAO {
    public List<Unity> findAll(); 
    
    public List<Unity> findByTerm(String term);

    public boolean update(Unity user);

    public boolean insert(Unity user);
    
    public boolean delete(Unity user);    
}
