package com.example;

public class VariablesYConstantes {
    public static void demostrarDeclaracionAsignacion() {        
        int edad = 18;
        double estatura = 1.75;

        System.out.println("Edad: " + edad);
        System.out.println("Estatura: " + estatura);
    }

    public static void demostrarConvencionesNombres() {
        int puntuacionMaximaJuego = 100;
        String nombreCompletoUsuario = "Thailver Medina";

        System.out.println("Puntuación máxima: " + puntuacionMaximaJuego);
        System.out.println("Usuario: " + nombreCompletoUsuario);
    }

    public static void demostrarConstantes() {
        final int LIMITE_MAXIMO = 100;
        final double PI = 3.14159;

        System.out.println("Límite máximo: " + LIMITE_MAXIMO);
        System.out.println("Valor de π: " + PI);
    }
}