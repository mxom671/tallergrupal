/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author migue
 */
public class EjercicioDos {
    
    private double nota;
    
    public EjercicioDos(double nota) {
        
        this.nota=nota;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
    
    public static int contarNotas(EjercicioDos[] notas) {
    int contador = 0;
     
    for (int i = 0; i < notas.length; i++) {
        EjercicioDos m = notas[i];
        
        if (m.getNota() >= 3.0) {
        contador++;
    }}
        return contador;
    }
   
}
