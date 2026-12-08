package ud3.ejercicios;

import java.time.Duration;
import java.time.LocalTime;

/** @author Juan */
public class HorarioSemanal {

    public static Duration informeHorarioSemanal(LocalTime[][] horario) {
        // Duración de cero horas: between de una hora consigo misma
        LocalTime medianoche = LocalTime.of(0, 0);
        Duration total = Duration.between(medianoche, medianoche);

        // Horario vacío o null: se comprueba ANTES de usar la matriz
        if (horario == null || horario.length == 0) {
            return total;
        }
        int diasTrabajados = 0;
        // Fila 0 = entradas, fila 1 = salidas; cada columna es un día
        for (int j = 0; j < horario[0].length; j++) {

            // El switch traduce la columna al nombre del día
            String dia;
            switch (j) {
                case 0:
                    dia = "Lunes";
                    break;
                case 1:
                    dia = "Martes";
                    break;
                case 2:
                    dia = "Miércoles";
                    break;
                case 3:
                    dia = "Jueves";
                    break;
                case 4:
                    dia = "Viernes";
                    break;
                default:
                    dia = "Día desconocido";
            }
            Duration horasDelDia = Duration.between(horario[0][j], horario[1][j]);
            System.out.println("Horas trabajadas el " + dia + ": " + horasDelDia);
            total = total.plus(horasDelDia);
            diasTrabajados++;
        }

        return total;
    }

    public static void main(String[] args) {
        LocalTime[][] horario = {
            // Horas entrada
            {
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0)
            },
            // Horas salida
            {
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0)
            }
        };
        System.out.println("Total semanal: " + informeHorarioSemanal(horario));
    }
}