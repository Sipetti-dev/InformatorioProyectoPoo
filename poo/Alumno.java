package poo;

import java.util.Arrays;

public class Alumno {
    private String nombre;
    private int[] notas = new int[5];

    // Constructor: recibe solo las 3 primeras notas
    public Alumno(String nombre, int nota1, int nota2, int nota3) {
        this.nombre = nombre;
        notas[0] = nota1;
        notas[1] = nota2;
        notas[2] = nota3;
        calcularNotasFaltantes();
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas;
    }

    // Calcula nota4 y nota5 según las reglas
    private void calcularNotasFaltantes() {
        if (notas[1] < 60) {
            notas[3] = 100;
        } else {
            notas[3] = notas[1];
        }

        if (notas[0] + notas[2] > 150) {
            notas[4] = 95;
        } else {
            notas[4] = 70;
        }
    }

    public void mostrarNotas() {
        System.out.println("Notas de " + nombre + ":");
        for (int n : notas) System.out.println(n);
        System.out.println();
    }

    // 1. Verificar cantidad de notas aprobadas
    public void verificarAprobacion() {
        int aprobadas = 0;
        for (int n : notas) if (n >= 60) aprobadas++;

        if (aprobadas == notas.length) {
            System.out.println("Resultado: Aprobaste todas. ¡Backend Sensei!");
        } else if (aprobadas == 0) {
            System.out.println("Resultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
        } else {
            System.out.println("Resultado: Algunas aprobadas. Sos un refactor en progreso.");
        }
    }

    // 2. Mayor variación entre dos pruebas consecutivas
    public void mayorVariacion() {
        int mayorSalto = 0;
        int prueba = 0;

        for (int i = 0; i < notas.length - 1; i++) {
            int salto = Math.abs(notas[i + 1] - notas[i]); // corregimos la lógica
            if (salto > mayorSalto) {
                mayorSalto = salto;
                prueba = i + 1;
            }
        }
        System.out.println("Mayor salto fue de " + mayorSalto +
                " puntos entre la prueba " + prueba + " y la prueba " + (prueba + 1) + ".");
    }

    // 3. Verificar progreso
    public void verificarProgresivo() {
        boolean progresivo = true;
        for (int i = 0; i < notas.length - 1; i++) {
            if (notas[i + 1] <= notas[i]) {
                progresivo = false;
                break;
            }
        }
        if (progresivo) {
            System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento 📈");
        } else {
            System.out.println("El nivel no fue progresivo, las notas no progresaron respecto de la anterior");
        }
    }

    // 4. Ordenar notas (burbuja)
    public void ordenarNotas() {
        int[] copia = Arrays.copyOf(notas, notas.length);

        for (int i = 0; i < copia.length - 1; i++) {
            for (int j = 0; j < copia.length - 1 - i; j++) {
                if (copia[j] < copia[j + 1]) {
                    int temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }

        System.out.println("Notas ordenadas de mayor a menor:");
        for (int n : copia) System.out.println(n);
        System.out.println();
    }

    // 5. Evaluación final
    public void evaluacionFinal() {
        int total = 0;
        for (int n : notas) total += n;
        System.out.println("Total: " + total);

        if (total < 250) {
            System.out.println("Normie total 😢");
        } else if (total >= 250 && total < 350) {
            System.out.println("Soft Chad");
        } else if (total >= 350 && total < 450) {
            System.out.println("Chad");
        } else {
            System.out.println("Stone Chad definitivo 💪");
        }
    }

    // Métodos auxiliares para ranking
    public double getPromedio() {
        int total = 0;
        for (int n : notas) total += n;
        return total / 5.0;
    }

    public int getDesviacion() {
        int max = Arrays.stream(notas).max().orElse(0);
        int min = Arrays.stream(notas).min().orElse(0);
        return max - min;
    }

    public int getNota(int index) {
        return notas[index];
    }
}
