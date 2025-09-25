/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo.Figuras;

/**
 *
 * @author jose
 */
public class Rectangulo {
    double lado_a;
    double lado_b;
    double area;
    double perimetro;

    public Rectangulo(double lado_a, double lado_b) {
        this.lado_a = lado_a;
        this.lado_b = lado_b;
        this.area = this.lado_a * this.lado_b;
        this.perimetro = ( 2 * this.lado_a) + ( 2 * this.lado_b);
    }

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }    
}
