/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.Provider;

/**
 *
 * @author robson
 */
public interface ProviderDAO {
    public List<Provider> findAll(); 
    
    public List<Provider> findByTerm(String term);

    public boolean update(Provider user);

    public boolean insert(Provider user);
    
    public boolean delete(Provider user);    
}
