package ud3.ejercicios;

import java.util.Scanner;

/**@author Juan */
public class Espacios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una frase para saber cuantos espacios tiene: ");
        String frase = sc.nextLine();
        sc.close();
        System.out.println(contarEspacios(frase));

    }
    
    public static int contarEspacios(String cad) {
        int contadorEspacios = 0;
        for (int i = 0; i < cad.length(); i++) {
            if (Character.isSpaceChar(cad.charAt(i))) {
                contadorEspacios++;
            }
        }
        return contadorEspacios;
    }
}
