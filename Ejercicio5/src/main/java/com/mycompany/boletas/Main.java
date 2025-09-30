package com.mycompany.boletas;

import Modelo.Boletas;
import Modelo.VentaBoletas;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantas ventas desea registrar? ");
        int n = sc.nextInt();
        sc.nextLine();

        VentaBoletas registro = new VentaBoletas(n);

        for (int i = 0; i < n; i++) {
            System.out.println("---- Venta " + (i+1) + " ----");
            System.out.print("Nombre comprador: ");
            String comprador = sc.nextLine();

            System.out.print("Promotora (ej: Cine Colombia / Royal Films): ");
            String promotora = sc.nextLine();

            System.out.print("Tipo funcion (ej: 35mm / 3D): ");
            String tipoFuncion = sc.nextLine();

            System.out.print("Numero de boletas: ");
            int numBoletas = sc.nextInt();
            sc.nextLine();

            System.out.print("Tiene tarjeta? (si/no): ");
            String resp = sc.nextLine();
            boolean tarjeta = resp.equalsIgnoreCase("si");

            Boletas b = new Boletas(comprador, promotora, tipoFuncion, numBoletas, tarjeta);
            registro.agregarVenta(b);
        }

        System.out.println("===== TODAS LAS VENTAS =====");
        registro.mostrarTodas();

        System.out.println("Total Cine Colombia: " + registro.totalPromotora("Cine Colombia"));
        System.out.println("Total Royal Films: " + registro.totalPromotora("Royal Films"));
        System.out.println("Funcion mas vendida: " + registro.funcionMasVendida());
    }
}
