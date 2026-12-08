package ud3.ejercicios;

import java.util.Scanner;

/**@author Juan */
public class InvertirCadena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una frase para darle la vuelta: ");
        String frase = sc.nextLine();
        sc.close();
        System.out.println(invertirCadena(frase));
    }


    public static String invertirCadena(String cad) {
       String cadReversa = "";
        for (int i = cad.length() - 1; i >= 0; i--) {
            cadReversa += cad.charAt(i);
        }
        return cadReversa;
    }
}
