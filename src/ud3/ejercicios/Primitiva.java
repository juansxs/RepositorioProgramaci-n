package ud3.ejercicios;

import java.util.Arrays;
import java.util.Random;

/** @author Juan */
public class Primitiva {
    public static void main(String[] args) {
        int[] apuesta = { 1, 2, 3, 4, 5, 6 };
        int[] ganadora = { 1, 2, 6, 4, 8, 3 };

        System.out.println(numAciertos(apuesta, ganadora));
        System.out.println(Arrays.toString(tablaAleatoria(10, 20, 8)));
    }

    static int numAciertos(int[] apuesta, int[] ganadora) {
        int contadorAciertos = 0;

        Arrays.sort(ganadora);

        for (int i = 0; i < apuesta.length; i++) {
            if (Arrays.binarySearch(ganadora, apuesta[i]) >= 0) {
                contadorAciertos++;
            }
        }

        return contadorAciertos;
    }

    static int[] tablaAleatoria(int numInicio, int numFin, int longitud) {
        Random rnd = new Random();

        int[] t = new int[longitud];

        for (int i = 0; i < t.length; i++) {
            t[i] = rnd.nextInt(numInicio, numFin + 1);

        }

        return t;
    }

}
