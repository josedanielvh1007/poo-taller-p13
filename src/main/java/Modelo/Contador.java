/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author jose
 */
public class Contador {
    
    int numero;
    int digitos;

    public Contador(int numero) {
        this.numero = numero;
        this.digitos = contarDigitos(this.numero);
    }
    
    private static int contarDigitos(int numero) {
        int digitos = 0;
        do {           
            numero /= 10;
            digitos++;
        } while (numero != 0);
        return digitos;
    }

    public int getDigitos() {
        return digitos;
    }
    
}
