package ud3.examenCorreccion;

public class NormalizarNombre {
    static String normalizarNombre(String nombre) {
        StringBuilder nombreNormalizado = new StringBuilder();
        for (int i = 0; i < nombre.length(); i++) {
            if (nombre.charAt(i) != ' ') {
                char letra = nombre.charAt(i);
                nombreNormalizado.append(letra);
            }
            
        }
        String nombreBienEscrito = nombreNormalizado.toString();
        return nombreBienEscrito;
    }

    public static void main(String[] args) {
        System.out.println(normalizarNombre("Hola     soy    Juan"));
    }
}
