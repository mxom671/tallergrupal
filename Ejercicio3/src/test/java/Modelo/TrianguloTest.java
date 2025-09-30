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
public class TrianguloTest {

    private Triangulo triangulo;

    @BeforeEach
    public void setUp() {
        // base=3, altura=4, tercer parámetro (no importa, se ignora en tu clase)
        triangulo = new Triangulo(3, 4, 0);
    }

    @Test
    public void testAreaTriangulo() {
        System.out.println("Ejecutando prueba de integración - área triángulo");
        double esperado = 6; // (3*4)/2
        assertEquals(esperado, triangulo.calcularArea(), 0.001);
    }

    @Test
    public void testPerimetroTriangulo() {
        System.out.println("Ejecutando prueba de integración - perímetro triángulo");
        double esperado = 3 + 4 + 5; // triángulo 3-4-5
        assertEquals(esperado, triangulo.calcularPerimetro(), 0.001);
    }

    @Test
    public void testTipoTriangulo() {
        System.out.println("Ejecutando prueba de integración - tipo triángulo");
        assertEquals("Escaleno", triangulo.tipoTriangulo());
    }
}