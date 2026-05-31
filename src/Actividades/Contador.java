package Actividades;

public class Contador {

    static int contador = 0;

    public Contador() {
        contador++;
    }

    public static int getContador() {
        return contador;
    }
}
