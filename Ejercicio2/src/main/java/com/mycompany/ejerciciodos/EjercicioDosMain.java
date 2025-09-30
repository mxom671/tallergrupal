/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciodos;
import Modelo.EjercicioDos;
import javax.swing.JOptionPane;
/**
 *
 * @author migue
 */
public class EjercicioDosMain {

    private static EjercicioDos[] m;
    
    public static void main(String[] args) {
     
    int numeroNotas = 5;
    
    m = new EjercicioDos[numeroNotas];
    
    
    for(int i = 0; i<m.length; i++){
                
        double nota = Double.parseDouble(JOptionPane.showInputDialog("Nota definitiva " + (i+1) + ":"));

        m[i] = new EjercicioDos(nota); 
                
        } 
    
    int mostrarNotas=EjercicioDos.contarNotas(m);
    
         JOptionPane.showMessageDialog(null, "Notas mayores o iguales a 3.0 : " + mostrarNotas);
    
    }
}
