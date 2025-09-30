/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio3;
import Modelo.Circulo;
import Modelo.Rectangulo;
import Modelo.Cuadrado;
import Modelo.Triangulo;
import javax.swing.JOptionPane;

/**
 *
 * @author migue
 */
public class FigurasMain {

    public static void main(String[] args) {
        
      Circulo cir = new Circulo(8);
      JOptionPane.showMessageDialog(null, "Círculo \n" +"Área: " + cir.calcularArea() + "\n"+"Perímetro: " + cir.calcularPerimetro());
        
      Rectangulo rec = new Rectangulo(8, 3);
      JOptionPane.showMessageDialog(null, "Rectángulo \n " +"Área: " + rec.calcularArea() + "\n" +"Perímetro: "+ rec.calcularPerimetro());
        
      Cuadrado cua = new Cuadrado(6);
      JOptionPane.showMessageDialog(null, "Cuadrado \n" +"Área: " + cua.calcularArea() + "\n" +"Perímetro: " + cua.calcularPerimetro());
        
      Triangulo tri = new Triangulo(3, 5, 5);
      JOptionPane.showMessageDialog(null, "Triángulo Rectángulo \n" +"Área: " + tri.calcularArea() + "\n"
      +"Hipotenusa: " + tri.calcularHipotenusa() + "\n"+"Perímetro: " + tri.calcularPerimetro() + "\n"
      +"Tipo: " + tri.tipoTriangulo());
    }
}
