/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author migue
 */
public class Circulo {
    
    private double radio;
    private double pi=3.1416;
    
    public Circulo(double radio) {
        this.radio = radio;
    }
    
    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    
    public double calcularArea() {
  
        return pi*(radio*radio);
    }
    
    public double calcularPerimetro() {
 
        return 2 * pi * radio;
    }
    
}
