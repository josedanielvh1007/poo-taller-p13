/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo.Figuras;

/**
 *
 * @author jose
 */
public class Triangulo {
    double lado_a;
    double lado_b;
    String tipo_triang;
    double area;
    double perimetro;
    double hipotenuza;

    public Triangulo(double lado_a, double lado_b) {
        this.lado_a = lado_a;
        this.lado_b = lado_b;
        this.area = (this.lado_a * this.lado_b) / 2;
        this.hipotenuza = Math.sqrt(Math.pow(this.lado_a, 2) + Math.pow(this.lado_b, 2));
        this.perimetro = this.lado_a + this.lado_b + this.hipotenuza;
        
        if (this.lado_a != this.lado_b && this.lado_a != this.hipotenuza) { // a != b != h
            this.tipo_triang = "Escaleno";
        } else if (this.lado_a == this.lado_b && this.lado_a == this.hipotenuza) { 
            this.tipo_triang = "Equilatero";
        } else if (((this.lado_a == this.lado_b) && this.lado_a != this.hipotenuza) || (this.lado_a != this.lado_b) && (this.lado_a == this.hipotenuza) || (this.lado_b == this.hipotenuza)) { // a = b or a = h or b = h
            this.tipo_triang = "Isosceles";
        }
    }

    public String getTipo_triang() {
        return tipo_triang;
    }

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }
}
