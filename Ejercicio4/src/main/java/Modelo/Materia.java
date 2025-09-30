package Modelo;

public class Materia {
    String codMat;
    String nomMat;
    int numGrupos;
    Grupo_materia[] grupos;

    public Materia(String codMat, String nomMat, int numGrupos) {
        this.codMat = codMat;
        this.nomMat = nomMat;
        this.numGrupos = numGrupos;
        this.grupos = new Grupo_materia[numGrupos];
    }

    public void agregarGrupo(int pos, Grupo_materia g) {
        grupos[pos] = g;
    }

    public void mostrarMateria() {
        System.out.println("Codigo materia: " + codMat);
        System.out.println("Nombre materia: " + nomMat);
        System.out.println("Numero de grupos: " + numGrupos);
        for (int i = 0; i < numGrupos; i++) {
            System.out.println("---- Grupo " + (i+1) + " ----");
            grupos[i].mostrarGrupo();
            System.out.println("Porcentaje perdida: " + grupos[i].porcentajePerdida() + "%");
        }
    }

    public Grupo_materia buscarGrupo(int codigo) {
        for (int i = 0; i < numGrupos; i++) {
            if (grupos[i].codGrupo == codigo) {
                return grupos[i];
            }
        }
        return null;
    }

    public double mayorPromedio() {
        double mayor = 0;
        for (int i = 0; i < numGrupos; i++) {
            if (grupos[i].promGrupo > mayor) {
                mayor = grupos[i].promGrupo;
            }
        }
        return mayor;
    }

    public void cambiarProfesor(int codigo, String nuevoProfesor) {
        Grupo_materia g = buscarGrupo(codigo);
        if (g != null) {
            g.profesor = nuevoProfesor;
            System.out.println("Profesor cambiado correctamente.");
        } else {
            System.out.println("No existe un grupo con este codigo de grupo");
        }
    }
}
