package ud3.ejemplos;

import java.util.Arrays;
import java.util.Random;

public class Matrices {
    public static void main(String[] args) {
        
        int matrizCuadrada[][] = matrizAleatoria(5, 5);

        imprimirMatriz(matrizCuadrada);
         int matrizHorizontal[][] = matrizAleatoria(2, 5);
         int matrizVertical[][] = matrizAleatoria(5, 2);
        System.out.println("\n");
        imprimirDiagonalPrincipal(matrizCuadrada);
        int[] diagonal = elementosDiagonalPrincipal(matrizCuadrada);
        
        System.out.println("\n" + Arrays.toString(diagonal));
        
        int[] diagonalSecundaria = elementosDiagonalSecundaria(matrizCuadrada);

        System.out.println("SUMA: \n");
        System.out.println(Arrays.toString(diagonalSecundaria));


       // System.out.println("Datos: " + datos);
       // System.out.println("Arrays.toString(datos)" + Arrays.toString(datos));
       // System.out.println("Arrays.toStringEquals(datos)" + Arrays.deepToString(datos));

        System.out.println("\nFin de programa");
    }

    public  static void imprimirMatriz(int[][] datos) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                System.out.printf("%4d", datos[i][j]);
            }
            System.out.println();
        }
    }

    public static int[][] matrizAleatoria(int numFilas, int numColumnas) {
        Random rnd = new Random(1);
        int t[][] = new int[numFilas][numColumnas];
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                t[i][j] = rnd.nextInt(10) + 1;
            }
        }
        return t;
    }

    public static void imprimirDiagonalPrincipal(int[][] datos) {
        int longitudDiagonal = Math.min(datos.length, datos[0].length);
        for (int i = 0; i < longitudDiagonal; i++) { // lo del 0 es para saber cuantas columnas tiene la matriz piensa porque porque lo sabes
            System.out.printf("%4d", datos[i][i]);
        }

    }
    
    public static int[] elementosDiagonalPrincipal (int[][] datos) {
        int[] t = new int[datos.length];

        for (int i = 0; i < t.length; i++) {
            t[i] = datos[i][i];
        }
        
        return t;
    }

    public static int[] elementosDiagonalSecundaria(int[][] datos) {
        int[] t = new int[datos.length];

        for (int i = 0; i < t.length; i++) {
            t[i] = datos[i][datos[0].length - 1 - i];
        }

        return t;
    }
}
