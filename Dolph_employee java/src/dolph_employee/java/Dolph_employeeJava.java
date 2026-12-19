/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dolph_employee.java;
import javax.swing.*;
import javax.swing.UIManager;
/**
 *
 * @author mir
 */
public class Dolph_employeeJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
        for (UIManager.LookAndFeelInfo info :
                UIManager.getInstalledLookAndFeels()) {

            if ("Nimbus".equals(info.getName())) {
                UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }

    } catch (Exception e) {
        System.err.println("Could not set Nimbus Look and Feel: "
                + e.getMessage());
    }

    // Launch application
    java.awt.EventQueue.invokeLater(() -> {
        new Dingg().setVisible(true);
    });    }
    
}
