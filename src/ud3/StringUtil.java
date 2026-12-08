package ud3;

public class StringUtil {

    /**
     * Método que al cuál le introduces un String y te devuelve ese mismo String al revés
     * @param cad
     * @return cadReversa
     */

    public static String invertirCadena(String cad) {
        String cadReversa = "";
        for (int i = cad.length() - 1; i >= 0; i--) {
            cadReversa += cad.charAt(i);
        }
        return cadReversa;
    }

    /**
     * Método que al cuál le introduces un String y te devuelve el número de espacios que contiene
     * @param cad
     * @return contadorEspacios
     */
    public static int contarEspacios(String cad) {
        int contadorEspacios = 0;
        for (int i = 0; i < cad.length(); i++) {
            if (Character.isSpaceChar(cad.charAt(i))) {
                contadorEspacios++;
            }
        }
        return contadorEspacios;
    }

    public static boolean esVocal(char letra) {
        String vocales = "aeiou";
        return vocales.contains(String.valueOf(Character.toLowerCase(letra)));

    }
}
