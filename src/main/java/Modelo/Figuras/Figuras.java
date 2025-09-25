/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo.Figuras;
import javax.swing.JOptionPane;

/**
 *
 * @author jose
 */
public class Figuras {

    public Figuras() {
    }
    
    public static void crearFigura() {
        
        int option;
  
        do {
            option = Integer.parseInt(JOptionPane.showInputDialog("""
                                                                  Menu ( cero para salir ):
                                                                  1. Círculo.
                                                                  2. Rectángulo.
                                                                  3. Cuadrado.
                                                                  4. Triángulo rectángulo."""));

        switch (option) {
            case 0 -> JOptionPane.showMessageDialog(null, "Volviendo al menú anterior....");
            case 1 -> crearCirculo();
            case 2 -> crearRectangulo();
            case 3 -> crearCuadrado();
            case 4 -> crearTriangulo();
            default -> JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        } while (option != 0);
    }
    
    private static void crearCirculo() {
        Circulo circle = new Circulo(Double.parseDouble(JOptionPane.showInputDialog("Ingrese el radio :")));
        JOptionPane.showMessageDialog(null, "Área : " + circle.getArea() + "\nPerímetro : " + circle.getPerimetro());
        }
    
    private static void crearRectangulo() {
        Rectangulo rectangle = new Rectangulo(Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado A")), Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado B")));
        JOptionPane.showMessageDialog(null, "Area : " + rectangle.getArea() + "\n Perímetro : " + rectangle.getPerimetro());
        }
    
    private static void crearCuadrado() {
        double lado = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado"));
        Rectangulo square = new Rectangulo(lado, lado);
        JOptionPane.showMessageDialog(null, "Área : " + square.getArea() + "\nPerímetro : " + square.getPerimetro());
        }
    
    private static void crearTriangulo() {
        Triangulo triangle = new Triangulo(Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado A")), Double.parseDouble(JOptionPane.showInputDialog("Ingrese el lado B")));
        JOptionPane.showMessageDialog(null, "Área : " + triangle.getArea() + "\nPerímetro : " + triangle.getPerimetro() + "\n Tipo : " + triangle.getTipo_triang());
        }
    }
