/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author migue
 */
public class Triangulo {
    
    private double base;
    private double altura;

    public Triangulo(int base, int altura, int par2) {
        this.base = base;
        this.altura = altura;
    }

    Triangulo(int i, int i0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    
     public double calcularArea() {
        return (base * altura) / 2;
    }
    
    public double calcularHipotenusa() {
        return Math.sqrt(Math.pow(base, 2) + Math.pow(altura, 2));
    }
    
    public double calcularPerimetro() {
        return base + altura + calcularHipotenusa();
    }
    
    
    public String tipoTriangulo() {
        double hipotenusa = calcularHipotenusa();
        
        if (base == altura && base == hipotenusa) {
            return "Equilátero"; 
            
        } else if (base == altura || base == hipotenusa || altura == hipotenusa) {
            return "Isósceles"; 
        } else {
            return "Escaleno"; 
        }
    }
}
