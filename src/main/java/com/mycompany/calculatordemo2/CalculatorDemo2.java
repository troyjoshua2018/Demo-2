/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculatordemo2;

/**
 *
 * @author troyj
 */
import javax.swing.JOptionPane;

public class CalculatorDemo2 {

    public static void main(String[] args) {
        int selection;
        boolean isYes;
        
        selection = JOptionPane.showConfirmDialog(null, "Do you want tp upgrade to first class?");
        
        isYes = (selection == JOptionPane.YES_OPTION);
        
        JOptionPane.showMessageDialog(null, "You responded " + isYes);
    }
}
