package Actividades;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Clase5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> estudiantes = new ArrayList<>();

        try {
            System.out.print("¿Cuántos estudiantes desea ingresar?: ");
            int cantidad = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            for (int i = 0; i < cantidad; i++) {
                System.out.print("Ingrese el nombre del estudiante " + (i + 1) + ": ");
                String nombre = sc.nextLine();
                estudiantes.add(nombre);
            }

            System.out.println("\nLista de estudiantes:");
            for (String estudiante : estudiantes) {
                System.out.println("- " + estudiante);
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        }

        sc.close();
    }
}