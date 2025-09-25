/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo.Figuras;

/**
 *
 * @author jose
 */
public class Circulo {
    double radio;
    double area;
    double perimetro;

    public Circulo(double radio) {
        this.radio = radio;
        this.area = Math.PI * Math.pow(radio, 2);
        this.perimetro = 2 * Math.PI * this.radio;
    }

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }    
}
