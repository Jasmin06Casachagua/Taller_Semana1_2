package Actividades;

public class Clase3 {

    public static void main(String[] args) {

        Operacion op = new Operacion();

        System.out.println("Suma de 2 enteros: " + op.sumar(5, 3));
        System.out.println("Suma de 2 decimales: " + op.sumar(4.5, 2.3));
        System.out.println("Suma de 3 enteros: " + op.sumar(2, 4, 6));
    }
}