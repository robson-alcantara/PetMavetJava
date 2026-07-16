/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.Presentation;

/**
 *
 * @author robson
 */
public interface PresentationDAO {
    public List<Presentation> findAll(); 
    
    public List<Presentation> findByTerm(String term);

    public boolean update(Presentation user);

    public boolean insert(Presentation user);
    
    public boolean delete(Presentation user);    
}
