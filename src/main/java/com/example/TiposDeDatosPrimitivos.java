package com.example;

public class TiposDeDatosPrimitivos {
    public static void demostrarEnteros() {
        byte numeroByte = 127;
        short numeroShort = 32000;
        int numeroInt = 2000000;
        long numeroLong = 9000000000L;

        System.out.println("Byte: " + numeroByte);
        System.out.println("Short: " + numeroShort);
        System.out.println("Int: " + numeroInt);
        System.out.println("Long: " + numeroLong);
    }

    public static void demostrarFlotantes() {
        float precioCafeFloat = 4.5f;
        double precioCafeDouble = 4.99;

        System.out.println("Precio café (float): " + precioCafeFloat);
        System.out.println("Precio café (double): " + precioCafeDouble);
    }

    public static void demostrarCaracteres() {
        char inicial = 'T';

        System.out.println("Inicial: " + inicial);
    }

    public static void demostrarBooleanos() {
        boolean luzEncendida = true;

        System.out.println("¿La luz está encendida?: " + luzEncendida);
    }

    public static void demostrarValoresPorDefecto() {
        int numero;

        System.out.println("Las variables locales deben inicializarse antes de usarse.");
    }
}