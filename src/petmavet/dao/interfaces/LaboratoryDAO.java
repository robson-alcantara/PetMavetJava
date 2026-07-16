/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.Laboratory;

/**
 *
 * @author robson
 */
public interface LaboratoryDAO {
    public List<Laboratory> findAll(); 
    
    public List<Laboratory> findByTerm(String term);

    public boolean update(Laboratory user);

    public boolean insert(Laboratory user);
    
    public boolean delete(Laboratory user);    
}
