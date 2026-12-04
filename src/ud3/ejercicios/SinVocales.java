package ud3.ejercicios;

import java.util.Scanner;

import ud3.StringUtil;

/**@author Juan */
public class SinVocales {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una frase para saber cuantos espacios tiene: ");
        String frase = sc.nextLine();
        sc.close();
        System.out.println(sinVocales(frase));
    }
    static String sinVocales(String cad) {
        StringBuilder fraseADevolver = "";
        for (int i = 0; i < cad.length(); i++) {
            if (StringUtil.esVocal(cad.charAt(i))) {
                cad = cad.charAt(i) = ' ';
            }
        }
    }
}
