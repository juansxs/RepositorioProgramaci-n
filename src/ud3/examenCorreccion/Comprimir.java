package ud3.examenCorreccion;

import java.util.Arrays;

public class Comprimir {
    static int[] comprimir(int t[]) {

        if (t == null) {
            return null;
        } else if (t.length == 0) {
            return t;
        }

        int[] tAux = new int[t.length];
        for (int i = 0; i < tAux.length - 1; i++) {

            int valorActual = t[i];
            int valorPosterior = t[i + 1];
            int contadorNumero = 0;
            int contadorVeces = 0;
            int valorAnterior = 0;
            if (i > 0) {
                valorAnterior = t[i - 1];
            }
            int contadorBucle = 0;
            if (valorActual == valorPosterior) {
                contadorNumero++;
            }

            if (valorActual == valorPosterior && contadorVeces == 0) {
                tAux[i] = t[i];
                contadorNumero++;
                contadorVeces++;
                
            } else if (valorActual == valorPosterior && contadorVeces > 0) {
                contadorNumero++;
                tAux[i] = t[i + 1];
                tAux[i + 1] = contadorNumero;
                if (valorActual == valorAnterior) {
                    tAux[i] = t[i + 1];
                }
            }
            contadorNumero = 0;
            contadorBucle++;
        }
        return tAux;

    }

    public static void main(String[] args) {
        int[] prueba = { 5, 5, 5, 2, 2, 7, 5, 5 };
        System.out.println(Arrays.toString(comprimir(prueba)));
    }
}
