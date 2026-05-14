package com.example;

import java.util.Scanner;

public class EntradaDeDatos {

    public static void leerVariosTipos() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese una línea de texto: ");
        String texto = scanner.nextLine();

        System.out.print("Ingrese un número decimal: ");
        double numero = scanner.nextDouble();

        System.out.println("Texto ingresado: " + texto);
        System.out.println("Número decimal: " + numero);

        scanner.close();
    }

    public static void manejarSaltoDeLineaPendiente() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        scanner.nextLine(); // limpia el buffer

        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);

        scanner.close();
    }
}