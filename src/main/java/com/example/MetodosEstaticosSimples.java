package com.example;

public class MetodosEstaticosSimples {
    public static void ejemploDeclaracionLlamada() {
         System.out.println("Ejemplo de declaración y llamada de método.");
    }

    public static void ejemploPasoParametros(String nombre) {
        System.out.println("Hola, " + nombre + "!");
    }

    public static int ejemploRetornoValores() {
       int numero = 10;
        return numero * 2;
    }

    public static void ejemploSobrecarga() {
        System.out.println("Método sin parámetros.");
    }

    public static void ejemploSobrecarga(int n) {
        System.out.println("Método con parámetro: " + n);
    }
}