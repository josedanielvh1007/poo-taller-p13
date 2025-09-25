/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import javax.swing.JOptionPane;

/**
 *
 * @author jose
 */
public class Notas {
    int mayqTres;

    public Notas() {
        this.mayqTres = getNotas();
    }
    
    private static int getNotas() {
       double[] notas = new double[5];
       int supTres = 0;
       
       for (int i = 0; i < notas.length; i++) {
           
           do {
           notas[i] = Double.parseDouble(JOptionPane.showInputDialog("Ingrese nota " + ( i + 1)));
           } while (notas[i] < 0 || notas[i] >5);
           
           if (notas[i] >= 3) {
               supTres ++;
           }
       }
       return supTres; 
    }

    public int getMayqTres() {
        return mayqTres;
    }
}
