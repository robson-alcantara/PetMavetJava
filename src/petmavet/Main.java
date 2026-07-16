/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet;

import petmavet.controller.PetMavetController;

/**
 *
 * @author robson
 */
public class Main {      

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        PetMavetController petMavetController = new PetMavetController();
        petMavetController.run();
    }
    
}
