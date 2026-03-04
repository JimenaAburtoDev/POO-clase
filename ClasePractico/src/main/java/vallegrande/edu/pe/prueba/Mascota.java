package vallegrande.edu.pe.prueba;


public class Mascota {

    private String nombre;
    private String tipo;
    private int edad;

    //constructor

    public Mascota(String nombre, String tipo,int edad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = edad;
    }

        //metodo mostrarInformacion
        public void mostrarInformacion(){
            System.out.println("Nombre: " + nombre);
            System.out.println("Tipo: " + tipo);
            System.out.println("Edad: " + edad);
        }

        //metodo cumplirAños
        public void cumplirAños(){
            edad +=1;
    }
}