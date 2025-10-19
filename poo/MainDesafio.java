package poo;

public class MainDesafio {
    public static void main(String[] args) {
        Academia alumnos1 = new Academia("CodeChads Academy");

        Alumno a1 = new Alumno("Marcos", 80, 55, 90);
        Alumno a2 = new Alumno("Roberto", 60, 70, 75);
        Alumno a3 = new Alumno("Alberto", 100, 90, 85);
        Alumno a4 = new Alumno("Sebastian", 50, 40, 30);

        alumnos1.agregarAlumno(a1);
        alumnos1.agregarAlumno(a2);
        alumnos1.agregarAlumno(a3);
        alumnos1.agregarAlumno(a4);

        // Ejecutamos los métodos del primer alumno (puede hacerse con todos si querés)
        a1.mostrarNotas();
        a1.verificarAprobacion();
        a1.mayorVariacion();
        a1.verificarProgresivo();
        a1.ordenarNotas();
        a1.evaluacionFinal();

        // Ranking general
        alumnos1.rankingAlumnos();
    }
}
