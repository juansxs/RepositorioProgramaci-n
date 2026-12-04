package ud3.ejercicios;

import java.time.Duration;
import java.time.LocalTime;

/**@author Juan */
public class HorarioSemanal {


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
