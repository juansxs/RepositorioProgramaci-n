package ud3.ejercicios;

public class Carrito {

    static boolean contiene(int[] carrito, int codigo) {
        for (int e : carrito) {
            if (e == codigo) {
                return true;
            }
        }
        return false;
    }

    static int[] anadir(int[] carrito, int codigo) {
        if (contiene(carrito, codigo)) {
            return copiar(carrito);
        }
        int[] nuevo = new int[carrito.length + 1];
        for (int i = 0; i < carrito.length; i++) {
            nuevo[i] = carrito[i];
        }
        nuevo[nuevo.length - 1] = codigo;
        return nuevo;
    }

    static int[] quitar(int[] carrito, int codigo) {
        if (!contiene(carrito, codigo)) {
            return copiar(carrito);
        }
        int[] nuevo = new int[carrito.length - 1];
        int j = 0;
        for (int i = 0; i < carrito.length; i++) {
            if (carrito[i] != codigo) {
                nuevo[j] = carrito[i];
                j++;
            }
        }
        return nuevo;
    }

    static int[] sinDuplicados(int[] t) {
        int[] resultado = new int[0];
        for (int e : t) {
            resultado = anadir(resultado, e);
        }
        return resultado;
    }

    static int[] unir(int[] c1, int[] c2) {
        int[] resultado = copiar(c1);
        for (int e : c2) {
            resultado = anadir(resultado, e);
        }
        return resultado;
    }

    static int[] comunes(int[] c1, int[] c2) {
        int[] resultado = new int[0];
        for (int e : c1) {
            if (contiene(c2, e)) {
                resultado = anadir(resultado, e);
            }
        }
        return resultado;
    }

    // Método auxiliar: devuelve una copia independiente del array
    static int[] copiar(int[] t) {
        int[] copia = new int[t.length];
        for (int i = 0; i < t.length; i++) {
            copia[i] = t[i];
        }
        return copia;
    }

    static void imprimir(int[] t) {
        for (int e : t)
            System.out.print(e + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] carrito = {7, 3, 9};
        carrito = anadir(carrito, 5);
        imprimir(carrito);
        carrito = quitar(carrito, 3);
        imprimir(carrito);
    }
}