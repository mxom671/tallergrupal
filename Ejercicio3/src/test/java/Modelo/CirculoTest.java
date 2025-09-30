/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author luisb
 */
public class CirculoTest {
     private Circulo circulo;

    @BeforeEach
    public void setUp() {
        circulo = new Circulo(5); // Radio de ejemplo
    }

    @Test
    public void testAreaCirculo() {
        System.out.println("Ejecutando prueba de integración - área círculo");
        double esperado = Math.PI * 25; // π * r^2
        assertEquals(esperado, circulo.calcularArea(), 0.001);
    }

    @Test
    public void testPerimetroCirculo() {
        System.out.println("Ejecutando prueba de integración - perímetro círculo");
        double esperado = 2 * Math.PI * 5;
        assertEquals(esperado, circulo.calcularPerimetro(), 0.001);
    }
} 
  
