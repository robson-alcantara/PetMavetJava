/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.controller;

/**
 *
 * @author robson
 */
public class PropertiesController {
    
    private String dbHost;
    private final PetMavetController petMavetController;
    
    public PropertiesController( PetMavetController petMavetController ) {
        this.petMavetController = petMavetController;
        dbHost = "localhost";
    }

    public String getDbHost() {
        return dbHost;
    }    
}
