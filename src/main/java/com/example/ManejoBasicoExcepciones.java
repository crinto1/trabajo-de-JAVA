package com.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ManejoBasicoExcepciones {

    public static void ejemploTryCatchDivision() {
        try {
            int resultado = 10 / 0;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir entre cero.");
        }
    }

    public static void ejemploTryCatchInput() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingrese un número: ");
            int numero = scanner.nextInt();

            int resultado = 100 / numero;
            System.out.println("Resultado: " + resultado);

        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un número entero.");

        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir entre cero.");
        }
    }

    public static void ejemploBloqueFinally() {
         try {
            int resultado = 10 / 2;
            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            System.out.println("Ocurrió un error.");

        } finally {
            System.out.println("Este bloque siempre se ejecuta.");
        }
    }

    public static void evitarCierrePrograma() {
        try {
            String texto = null;
            System.out.println(texto.length());

        } catch (NullPointerException e) {
            System.out.println("Error controlado: texto es nulo.");
        }

        System.out.println("El programa continúa ejecutándose.");
    }

    }
