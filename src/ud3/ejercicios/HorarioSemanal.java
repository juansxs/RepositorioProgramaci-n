package ud3.ejercicios;

import java.time.Duration;
import java.time.LocalTime;

/**@author Juan */
public class HorarioSemanal {

    public static Duration informeHorarioSemanal(LocalTime[][] horario) {
        /* 
        if (horario == null || horario.length == 0) {
            return Duration = 0;
        }
        */
        Duration horasTrabajadasPorDia

        for (int i = 0; i < horario.length; i++) {
            
            for (int j = 0; j < horario[i].length; j++) {
                horasTrabajadasPorDia = Duration.between(horario[i][j], horario[i][j + 1]);
            }
        }

        return horasTrabajadasPorDia;

    }
    public static void main(String[] args) {
        LocalTime[][] horario = {
            //Horas entrada
            {
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0)
            },
            //Horas salida
            {
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0)
            }
        };
    }
}
