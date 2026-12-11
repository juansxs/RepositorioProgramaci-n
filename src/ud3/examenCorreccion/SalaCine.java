package ud3.examenCorreccion;

import java.util.Arrays;

public class SalaCine {
    static int[] buscarAsientos(boolean[][] sala, int n) {
        if (n <= 0) {
            return null;
        }
        if (sala == null) {
            return null;
        }
        if (sala.length < 0 || sala[0].length < 0) {
            return null;
        }
        int[] sitios = new int[2];
        int fila = 0;
        int columna = 0;
        int contadorAsientosSeguidos = 0;
        for (int i = 0; i < sala.length; i++) {
            for (int j = 1; j < sala[i].length; j++) {
                fila = i;
                columna = j;
                boolean asientoActual = sala[i][j];
                boolean asientoPosterior = sala[i][j - 1];
                if (asientoActual == asientoPosterior && asientoActual == false) {
                    contadorAsientosSeguidos++;
                    if (contadorAsientosSeguidos == n) {
                        int[] posicion = {columna, fila};
                        return posicion;
                    }
                }
            }
        }
        return sitios;



    }
    public static void main(String[] args) {
        boolean[] fila1 = {true, true, false, false, true, false};     
        boolean[] fila2 = {false, false, false, true, false, false};
        boolean[] fila3 = {true, false, false, false, false, true};
        boolean[][] prueba = {fila1, fila2, fila3};
        System.out.println(Arrays.toString(buscarAsientos(prueba, 3)));
    }
}
