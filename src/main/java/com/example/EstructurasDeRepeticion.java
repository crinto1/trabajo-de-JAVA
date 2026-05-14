package com.example;

import java.util.Scanner;

public class EstructurasDeRepeticion {
    public static void ejemploWhile() {
        int contador = 10;

        while (contador >= 1) {
            System.out.println(contador);
            contador--;
        }
    }

    public static void ejemploDoWhile() {
        Scanner scanner = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Ingrese un número (0 para salir): ");
            numero = scanner.nextInt();
        } while (numero != 0);

        System.out.println("Programa finalizado.");
    }

    public static void ejemploForClasico() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Número: " + i);
        }
    }

    public static void ejemploForAnidado() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Tabla del " + i);

            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }

            System.out.println();
        }
    }

    public static void ejemploBreakContinue() {
        for (int i = 1; i <= 10; i++) {

            if (i == 7) {
                System.out.println("Número 7 encontrado. Se detiene el bucle.");
                break;
            }

            if (i % 2 == 0) {
                continue;
            }

            System.out.println("Número impar: " + i);
        }
    }

    public static void ejemploEtiquetas() {
         externo:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {

                if (i == 2 && j == 2) {
                    System.out.println("Saliendo con etiqueta...");
                    break externo;
                }

                System.out.println("i = " + i + ", j = " + j);
            }
        }
    }
}
