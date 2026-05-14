package com.example;

public class ConversionDeTipos {

    public static void demostrarCastingImplicitito() {
        int numeroEntero = 25;

        // Conversión automática de int a double
        double numeroDecimal = numeroEntero;

        System.out.println("Entero: " + numeroEntero);
        System.out.println("Convertido a double: " + numeroDecimal);
    }

    public static void demostrarCastingExplicito() {
        double numeroDecimal = 19.99;

        // Conversión manual de double a int
        int numeroEntero = (int) numeroDecimal;

        System.out.println("Double original: " + numeroDecimal);
        System.out.println("Convertido a int: " + numeroEntero);
        System.out.println("Los decimales se pierden.");
    }

    public static void demostrarProblemasDePrecision() {
        long numeroGrande = 40000;

        // Conversión de long a short
        short numeroCorto = (short) numeroGrande;

        System.out.println("Long original: " + numeroGrande);
        System.out.println("Convertido a short: " + numeroCorto);
        System.out.println("Ocurrió overflow por exceder el rango de short.");
    }
}