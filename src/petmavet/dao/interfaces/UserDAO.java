/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.dao.interfaces;

import java.util.List;
import petmavet.model.User;

/**
 *
 * @author robson
 */
public interface UserDAO {
    
    public User findByID(int userID);
    
    public List<User> findAll(); 
    
    public List<User> findByTerm(String term);

    public boolean update(User user);

    public boolean insert(User user);
    
    public boolean delete(User user);

    public int getId();
}
