package ud3.ejercicios;

import java.util.Arrays;

/**@author Juan */
public class InsertarEnOrden {
    public static void main(String[] args) {
        int[] t = { 1, 3, 4, 5 };
        System.out.println(Arrays.toString(insertarOrdenado(t, 2)));
        System.out.println(Arrays.toString(t));
    }
    
    
    static int[] insertarOrdenado(int[] t, int valor) {
        int[] tAux = new int[t.length + 1];

        tAux[tAux.length - 1] = valor;
        
        for (int i = 0; i < tAux.length - 1; i++) {
            if (t[i] < valor) {
                tAux[i] = t[i];
            } else if (valor > t[i]) {
                tAux[i] = valor;
            }
            tAux[i + 1] = t[i];
            
        }
        

        return tAux;
    }
}
