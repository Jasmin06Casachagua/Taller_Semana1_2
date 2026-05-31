package Actividades;

public class Clase2 {

    public static void main(String[] args) {

        Persona persona1 = new Persona();
        persona1.setNombre("Juan");
        persona1.setEdad(20);

        Persona persona2 = new Persona();
        persona2.setNombre("Maria");
        persona2.setEdad(25);

        System.out.println("Persona 1:");
        persona1.mostrarDatos();

        System.out.println();

        System.out.println("Persona 2:");
        persona2.mostrarDatos();
    }
}