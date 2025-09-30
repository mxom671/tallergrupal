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
public class RectanguloTest {
    
   private Rectangulo rectangulo;

    @BeforeEach
    public void setUp() {
        rectangulo = new Rectangulo(3, 6); // base=3, altura=6
    }

    @Test
    public void testAreaRectangulo() {
        System.out.println("Ejecutando prueba de integración - área rectángulo");
        double esperado = 18; // base * altura
        assertEquals(esperado, rectangulo.calcularArea(), 0.001);
    }

    @Test
    public void testPerimetroRectangulo() {
        System.out.println("Ejecutando prueba de integración - perímetro rectángulo");
        double esperado = 18; // 2*(base+altura) = 2*(3+6)
        assertEquals(esperado, rectangulo.calcularPerimetro(), 0.001);
    }
    
}
