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
public class CuadradoTest {

    private Cuadrado cuadrado;

    @BeforeEach
    public void setUp() {
        cuadrado = new Cuadrado(4); // Lado de ejemplo
    }

    @Test
    public void testAreaCuadrado() {
        System.out.println("Ejecutando prueba de integración - área cuadrado");
        double esperado = 16; // lado * lado
        assertEquals(esperado, cuadrado.calcularArea(), 0.001);
    }

    @Test
    public void testPerimetroCuadrado() {
        System.out.println("Ejecutando prueba de integración - perímetro cuadrado");
        double esperado = 16; // 4 * lado
        assertEquals(esperado, cuadrado.calcularPerimetro(), 0.001);
    }
}
