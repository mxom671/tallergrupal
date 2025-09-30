package Modelo;

public class Grupo_materia {
    int codGrupo;
    String profesor;
    double promGrupo;
    int numEstudiantes;
    int ganaron;

    public Grupo_materia(int codGrupo, String profesor, double promGrupo, int numEstudiantes, int ganaron) {
        this.codGrupo = codGrupo;
        this.profesor = profesor;
        this.promGrupo = promGrupo;
        this.numEstudiantes = numEstudiantes;
        this.ganaron = ganaron;
    }

    public void mostrarGrupo() {
        System.out.println("Codigo grupo: " + codGrupo);
        System.out.println("Profesor: " + profesor);
        System.out.println("Promedio: " + promGrupo);
        System.out.println("Estudiantes: " + numEstudiantes);
        System.out.println("Ganaron: " + ganaron);
    }

    // (c) porcentaje de pérdida
    public double porcentajePerdida() {
        if (numEstudiantes == 0) return 0;
        return ((numEstudiantes - ganaron) * 100.0) / numEstudiantes;
    }
}
