/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author migue
 */
public class EjercicioUno {

    private int numero;
    
    public EjercicioUno(int numero) {
        
        this.numero=numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    
    public int contarDigitos(){
    
    String numeroCadena = String.valueOf(this.numero);
    return numeroCadena.length();
    }
    
}
