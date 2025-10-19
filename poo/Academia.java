package poo;

import java.util.ArrayList;
import java.util.List;

public class Academia {
    private String nombre;
    private List<Alumno> alumnos = new ArrayList<>();

    public Academia(String nombre) {
        this.nombre = nombre;
    }

    public void agregarAlumno(Alumno alumno) {
        alumnos.add(alumno);
    }

    public void rankingAlumnos() {
        double mejorPromedio = -1;
        Alumno mejor = null;

        double menorDesvio = Double.MAX_VALUE;
        Alumno masRegular = null;

        int peorTercera = Integer.MAX_VALUE;
        Alumno peor3 = null;

        for (Alumno a : alumnos) {
            if (a.getPromedio() > mejorPromedio) {
                mejorPromedio = a.getPromedio();
                mejor = a;
            }

            if (a.getDesviacion() < menorDesvio) {
                menorDesvio = a.getDesviacion();
                masRegular = a;
            }

            if (a.getNota(2) < peorTercera) {
                peorTercera = a.getNota(2);
                peor3 = a;
            }
        }

        System.out.println("\n=== Ranking de la clase ===");
        System.out.println("Mejor promedio: " + mejor.getNombre());
        System.out.println("Más regular: " + masRegular.getNombre());
        System.out.println("Peor en la 3ra prueba: " + peor3.getNombre());
    }
}
