package ud3.ejercicios;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**@author Juan */
public class CamaraSecreta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Introduce el tamaño de la contraseña: ");
        int tamañoContraseña = sc.nextInt();
        int[] contraseña = generarArrayAleatorio(tamañoContraseña);
        System.out.println(Arrays.toString(contraseña));
        System.out.println("Adivina la contraseña: ");
        int numeroElegido = sc.nextInt();
        System.out.println("PISTA: " + arrayDelUsuario(numeroElegido, contraseña));
    }

    public static int[] generarArrayAleatorio(int tamañoContraseña) {
        final int NUMERO_MINIMO = 1;
        final int NUMERO_MAXIMO = 5;
        Random rnd = new Random();
        int[] t = new int[tamañoContraseña];

        for (int i = 0; i < t.length; i++) {
            t[i] = rnd.nextInt(NUMERO_MINIMO, NUMERO_MAXIMO + 1);
        }

        return t;
    }

    public static String arrayDelUsuario(int numeroElegido, int[] contraseña) {
        String distanciaEntreNumeros = " ";

        for (int i = 0; i < contraseña.length; i++) {
            if (numeroElegido == contraseña[i]) {
                distanciaEntreNumeros = "Igual";
            } else if (numeroElegido > contraseña[i]) {
                distanciaEntreNumeros = "Menor";
            } else if (numeroElegido < contraseña[i]) {
                distanciaEntreNumeros = "Mayor";
            }
        }
        return distanciaEntreNumeros;
    }
}
