package ud4.ejercicios;

import java.time.LocalDate;
import java.util.Scanner;

public class AlumnoLeerMostrar {
    Scanner sc = new Scanner(System.in);


    public static Alumno leerAlumno(Scanner sc) {
        Alumno alumno = new Alumno();
        System.out.println("Dime el nombre del alumno: ");
        String nombre = sc.nextLine();
        System.out.println("Dime el primer apellido del alumno: ");
        String apellido1 = sc.nextLine();
        System.out.println("Dime el segundo apellido del alumno: ");
        String apellido2 = sc.nextLine();
        System.out.println("Dime la fecha de nacimiento del alumno \"AAAA-MM-DD\": ");
        LocalDate fechaNacimiento = LocalDate.parse(sc.nextLine());
        System.out.println("Introduce su nota de programación");
        int notaProgramacion = sc.nextInt();
        System.out.println("Dime su nota en contornos: ");
        int notaContornos = sc.nextInt();

        alumno.nombre = nombre;
        alumno.apellido1 = apellido1;
        alumno.apellido2 = apellido2;
        alumno.fechaNacimiento = fechaNacimiento;
        alumno.notaProgramacion = notaProgramacion;
        alumno.notaContornos = notaContornos;



        return alumno;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Alumno alumno = leerAlumno(sc);
        mostrar(alumno);
        mostrarOrdenado(alumno);
        sc.close();
    }

    
    /**
     * Muestra por consola los detalles de un Alumno
     * @param alumno Alumno a mostrar
     */
    public static void mostrar(Alumno alumno) {

        System.out.println("Nombre alumno: " + alumno.nombre);

        System.out.println("Primer apellido del alumno: " + alumno.apellido1);

        System.out.println("Segundo apellido del alumno: " + alumno.apellido2);

        System.out.println("Fecha de nacimiento del alumno \"AAAA-MM-DD\": " + alumno.fechaNacimiento);
    
        System.out.println("Nota de programación: " + alumno.notaProgramacion);

        System.out.println("Nota en contornos: " + alumno.notaContornos);

    }

    public static void mostrarOrdenado(Alumno alumno) {
        System.out.println("Nombre del alumno ordenado: " + alumno.apellido1 + " " + alumno.apellido2 +" "+ alumno.nombre);
    }

}
