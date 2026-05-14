package com.example;

public class EstructurasCondicionales {

    public static void ejemploIf() {
        int edad = 20;

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        }
    }

    public static void ejemploIfElse() {
        int edad = 16;

        if (edad >= 18) {
            System.out.println("Puede votar.");
        } else {
            System.out.println("No puede votar.");
        }
    }

    public static void ejemploIfElseIfElse() {
        int nota = 85;

        if (nota >= 90) {
            System.out.println("Excelente");
        } else if (nota >= 70) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }

    public static void ejemploSwitch() {
        int dia = 3;

        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Número inválido");
        }
    }

    public static void ejemploSwitchExpression() {
        String estacion = "verano";

        String clima = switch (estacion) {
            case "primavera" -> "Clima templado";
            case "verano" -> "Clima caluroso";
            case "otoño" -> "Clima fresco";
            case "invierno" -> "Clima frío";
            default -> "Estación desconocida";
        };

        System.out.println(clima);
    }
}