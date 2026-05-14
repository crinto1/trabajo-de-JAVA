package com.example;

public class Operadores {
    public static void demostrarAritmeticos() {
        int a = 10, b = 3;

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (a / b));
        System.out.println("Módulo: " + (a % b));
    }

    public static void demostrarIncrementoDecremento() {
        int x = 5;

        System.out.println("Valor inicial: " + x);
        System.out.println("Post-incremento: " + (x++));
        System.out.println("Después del post-incremento: " + x);

        System.out.println("Pre-incremento: " + (++x));

        System.out.println("Post-decremento: " + (x--));
        System.out.println("Después del post-decremento: " + x);

        System.out.println("Pre-decremento: " + (--x));
    }

    public static void demostrarRelacionales() {
        int a = 10, b = 20;

        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
    }

    public static void demostrarLogicos() {
        boolean x = true;
        boolean y = false;

        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));
    }

    public static void demostrarAsignacionCompuesta() {
        int n = 10;

        n += 5;
        System.out.println("n += 5 → " + n);

        n -= 3;
        System.out.println("n -= 3 → " + n);

        n *= 2;
        System.out.println("n *= 2 → " + n);

        n /= 4;
        System.out.println("n /= 4 → " + n);

        n %= 3;
        System.out.println("n %= 3 → " + n);

    }

    public static void demostrarOperadorTernario() {
        int edad = 18;

        String resultado = (edad >= 18) ? "Mayor de edad" : "Menor de edad";

        System.out.println(resultado);
    }
}