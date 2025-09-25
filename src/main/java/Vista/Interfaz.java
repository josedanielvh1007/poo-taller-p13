/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import javax.swing.JOptionPane;
import Modelo.*;

/**
 *
 * @author jose
 */
public class Interfaz {

    public static void main(String[] args) {
        
        int option;
        
        do {
            option = Integer.parseInt(JOptionPane.showInputDialog("""
                                        Menu (cero para salir) :
                                        1. Contador de dígitos.
                                        2. Contar notas.
                                        3. Figuras geométricas."""));
            switch (option) {
                case 0 -> JOptionPane.showMessageDialog(null, "Saliendo...");
                case 1 -> contadorDigitos();
                case 2 -> contarNotas();
                case 3 -> Modelo.Figuras.Figuras.crearFigura();
                default -> JOptionPane.showMessageDialog(null, "Opción inválida");
            }
            
        } while (option != 0);
    }
    
    private static void contadorDigitos() {
        var num = new Contador(Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número")));
        JOptionPane.showMessageDialog(null, "El número tiene " + num.getDigitos() + " dígitos");
    }
    
    private static void contarNotas() {
        var notas = new Notas();
        JOptionPane.showMessageDialog(null, "Hay " + notas.getMayqTres() + " notas mayores que 3.0");
    }
}
