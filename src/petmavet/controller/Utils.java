/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package petmavet.controller;

import javax.swing.JTable;

/**
 *
 * @author Robson
 */
public class Utils {

    public static void clearTable(JTable jTable) {
       for (int i = 0; i < jTable.getRowCount(); i++) {
          for(int j = 0; j < jTable.getColumnCount(); j++) {
              jTable.setValueAt("", i, j);
          }
       }
    }
    
}
