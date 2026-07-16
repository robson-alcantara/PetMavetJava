/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.Sale;

/**
 *
 * @author robson
 */
public interface SaleDAO {
    public List<Sale> findAll();     

    public boolean update(Sale user);

    public boolean insert(Sale user);
    
    public boolean delete(Sale user);    
}
