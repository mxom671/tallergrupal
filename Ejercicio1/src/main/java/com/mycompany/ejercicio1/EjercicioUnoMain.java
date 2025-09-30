/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio1;
import Modelo.EjercicioUno;
import javax.swing.JOptionPane;
/**
 *
 * @author migue
 */
public class EjercicioUnoMain {

    public static void main(String[] args) {
        
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un número"));
        
        EjercicioUno m  = new EjercicioUno(numero);
                    
        JOptionPane.showMessageDialog(null, "El número "+ m.getNumero() + " tiene " + m.contarDigitos() + " dígito(s)");
         
         
    }
}
