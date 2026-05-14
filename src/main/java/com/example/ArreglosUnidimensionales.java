package com.example;

public class ArreglosUnidimensionales {

    public static void declararCrearInicializar() {
        String[] peliculas = {
            "Interestelar",
            "Matrix",
            "Inception",
            "Avatar",
            "Titanic"
        };

        System.out.println("Arreglo creado e inicializado.");
    }

    public static void mostrarLongitud() {
        int[] numeros = {5, 8, 2, 9, 1, 4, 7, 6, 3, 10};

        System.out.println("Longitud del arreglo: " + numeros.length);
    }

    public static void recorrerConForClasico() {
        int[] numeros = {10, 20, 30, 40, 50};

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }

    public static void recorrerConForEach() {
        String[] peliculas = {
            "Interestelar",
            "Matrix",
            "Inception",
            "Avatar",
            "Titanic"
        };

        for (String pelicula : peliculas) {
            System.out.println(pelicula);
        }
    }

    public static int[] arrayComoParametroYRetorno(int[] array) {
        int[] invertido = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            invertido[i] = array[array.length - 1 - i];
        }

        return invertido;
    }
}