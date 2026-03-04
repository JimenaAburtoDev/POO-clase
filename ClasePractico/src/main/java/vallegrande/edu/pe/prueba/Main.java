package vallegrande.edu.pe.prueba;


public class Main {

 public static void main(String []args){
  Mascota miMascota = new Mascota ("Rocko","perro", 4);

  System.out.println("Información inicial de mi mascota:");
  miMascota.mostrarInformacion();


  miMascota.cumplirAños();


  System.out.println("\nInformación después de cumplir años:");
    miMascota.mostrarInformacion();
 }
}