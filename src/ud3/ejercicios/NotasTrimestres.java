package ud3.ejercicios;

import java.util.Random;
import java.util.Scanner;

import ud3.ArraysUtil;

/** @author Juan */
public class NotasTrimestres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrizNotas = matrizAleatoria(5, 3);
        ArraysUtil.imprimirMatriz(matrizNotas);
        System.out.println("\nLa media del primer trimestre es de: " + mediaTrimestres(matrizNotas, 1));
        System.out.println("La media del primer trimestre es de: " + mediaTrimestres(matrizNotas, 2));
        System.out.println("La media del primer trimestre es de: " + mediaTrimestres(matrizNotas, 3));

        System.out.print("\nIntroduce el número del alumno del cuál quieras saber la media: ");
        int notaAlumno = sc.nextInt();
        sc.close();
        System.out.printf("La media de ese alumno es de: %.2f", mediaAlumno(matrizNotas, notaAlumno));
    }

    public static int[][] matrizAleatoria(int numFilas, int numColumnas) {
        Random rnd = new Random();
        int t[][] = new int[numFilas][numColumnas];
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                t[i][j] = rnd.nextInt(10) + 1;
            }
        }
        return t;
    }

    public static double mediaTrimestres(int[][] matriz, int trimestre) {

        int media = 0;
        int totalOperaciones = 0;
        for (int i = 0; i < matriz.length; i++) {
            media += matriz[i][trimestre - 1];
            totalOperaciones++;
        }

        double mediaTotal = (double) media / totalOperaciones;

        return mediaTotal;

    }

    public static double mediaAlumno(int[][] matriz, int numeroAlumno) {
        int media = 0;
        int totalOperaciones = 0;

        for (int i = 0; i < matriz[0].length; i++) {
            media += matriz[numeroAlumno - 1][i];
            totalOperaciones++;
        }
        double mediaTotal = (double) media / totalOperaciones;
        return mediaTotal;
    }

}
