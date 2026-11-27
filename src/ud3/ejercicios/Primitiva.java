package ud3.ejercicios;

import java.util.Arrays;

/** @author Juan */
public class Primitiva {
    public static void main(String[] args) {
        int[] apuesta = { 1, 2, 3, 4, 5, 6 };
        int[] ganadora = { 1, 2, 6, 7, 8, 9 };
        System.out.println(Arrays.toString(apuesta));
        System.out.println(Arrays.toString(ganadora));
    }

    static int numAciertos(int[] apuesta, int[] ganadora) {
        int contadorAciertos = 0;

        for (int i = 0; i < ganadora.length; i++) {
            if (ganadora[i] == apuesta[i]) {
                contadorAciertos++;
            }
        }

        return contadorAciertos;
    }
    /*
     * static int[] tablaAleatoria(int numInicio, int numFin, int longitud) {
     */

}
