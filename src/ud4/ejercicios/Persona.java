package ud4.ejercicios;

public class Persona {
   String nombre;
   byte edad;
   double estatura;
   //final String dni = null; // Una vez asignado no podrá cambiarse    

   public static void main(String[] args) {
      //Persona p = null;
      
      //System.out.println(p.nombre);

      Persona p = new Persona();
      p.nombre = "Pepa";
      p.edad = 18;
      p.estatura = 1.87;

      Persona per2 = new Persona();

      System.out.println(p); // Imprime referencias
      System.out.println(per2);
      
     
      per2.nombre = "Skibidi";
      System.out.println(per2.nombre + " (" + p.edad + ")");

      per2.saludar();
      System.out.println("Fin del programa");
    //p.dni = "123123123Z";
      p.cumplirAnhos();
      System.out.println(p.edad);
   }

   void saludar() {
      System.out.println("Hola, mi nombre es " + nombre);
      System.out.println("Encantado de conocerte");
   }

   void cumplirAnhos() {
      edad++;
   }


}
