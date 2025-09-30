package com.mycompany.materia_universidad;

import Modelo.Materia;
import Modelo.Grupo_materia;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Codigo materia: ");
        String codMat = sc.nextLine();

        System.out.println("Nombre materia: ");
        String nomMat = sc.nextLine();

        System.out.println("Numero grupos: ");
        int numGrupos = sc.nextInt();
        sc.nextLine();

        Materia materia = new Materia(codMat, nomMat, numGrupos);

        for (int i = 0; i < numGrupos; i++) {
            System.out.println("Grupo " + (i+1));
            System.out.print("Codigo: ");
            int codGrupo = sc.nextInt();
            sc.nextLine();
            System.out.print("Profesor: ");
            String profesor = sc.nextLine();
            System.out.print("Promedio: ");
            double promGrupo = sc.nextDouble();
            System.out.print("Num estudiantes: ");
            int numEst = sc.nextInt();
            System.out.print("Ganaron: ");
            int ganaron = sc.nextInt();
            sc.nextLine();

            materia.agregarGrupo(i, new Grupo_materia(codGrupo, profesor, promGrupo, numEst, ganaron));
        }

        materia.mostrarMateria();

        System.out.println("Buscar grupo por codigo: ");
        int codBuscar = sc.nextInt();
        Grupo_materia g = materia.buscarGrupo(codBuscar);
        if (g != null) {
            g.mostrarGrupo();
            System.out.println("Perdieron: " + g.porcentajePerdida() + "%");
        } else {
            System.out.println("No existe");
        }

        System.out.println("Mayor promedio: " + materia.mayorPromedio());

        System.out.println("Cambiar profesor de grupo: ");
        int codCambiar = sc.nextInt();
        sc.nextLine();
        System.out.println("Nuevo profesor: ");
        String nuevoProf = sc.nextLine();
        materia.cambiarProfesor(codCambiar, nuevoProf);

        materia.mostrarMateria();
    }
}
