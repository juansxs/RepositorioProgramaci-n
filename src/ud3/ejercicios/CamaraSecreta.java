package ud3.ejercicios;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/** @author Juan */
public class CamaraSecreta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el tamaño de la contraseña: ");
        int tamañoContrasenha = sc.nextInt();
        int[] contrasenha = generarArrayAleatorio(tamañoContrasenha);
        // System.out.println(Arrays.toString(contrasenha)); 

        String[] comprobacion = new String[tamañoContrasenha];
        for (int i = 0; i < comprobacion.length; i++) {
            comprobacion[i] = "=";
        }

        String[] contrasenhaSignos;

        do {
            System.out.println("Adivina la contraseña: ");
            int[] intento = intentoUsuario(sc, tamañoContrasenha);
            contrasenhaSignos = contraseñaDeAyuda(intento, contrasenha);
            System.out.println(Arrays.toString(contrasenhaSignos));
        } while (!Arrays.equals(contrasenhaSignos, comprobacion));

        System.out.println("¡Cámara abierta!");
    }

    public static int[] generarArrayAleatorio(int tamañoContrasenha) {
        final int NUMERO_MINIMO = 1;
        final int NUMERO_MAXIMO = 5;
        Random rnd = new Random();
        int[] t = new int[tamañoContrasenha];

        for (int i = 0; i < t.length; i++) {
            t[i] = rnd.nextInt(NUMERO_MINIMO, NUMERO_MAXIMO + 1);
        }

        return t;
    }

    public static int[] intentoUsuario(Scanner sc, int tamañoContrasenha) {
        int[] contraseñaUsuario = new int[tamañoContrasenha];
        for (int i = 0; i < contraseñaUsuario.length; i++) {
            contraseñaUsuario[i] = sc.nextInt();
        }
        return contraseñaUsuario;
    }

    public static String[] contraseñaDeAyuda(int[] contrasenhaUsuario, int[] contrasenha) {
        String[] contrasenhaSignos = new String[contrasenha.length];

        for (int i = 0; i < contrasenhaSignos.length; i++) {
            if (contrasenhaUsuario[i] == contrasenha[i]) {
                contrasenhaSignos[i] = "=";
            } else if (contrasenhaUsuario[i] > contrasenha[i]) {
                contrasenhaSignos[i] = ">";
            } else {
                contrasenhaSignos[i] = "<";
            }
        }
        return contrasenhaSignos;
    }
}