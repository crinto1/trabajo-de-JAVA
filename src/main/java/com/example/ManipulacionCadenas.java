package com.example;

public class ManipulacionCadenas {
    public static void demostrarConcatenacion() {
        String palabra1 = "Hola";
        String palabra2 = "Mundo";

        String resultado = palabra1 + " " + palabra2;

        System.out.println("Concatenación: " + resultado);
    }

    public static void demostrarMetodosUtiles() {
        String texto = "   Java es genial   ";

        String limpio = texto.trim();

        String reemplazo = limpio.replace("genial", "poderoso");

        String[] palabras = limpio.split(" ");

        System.out.println("Texto original: '" + texto + "'");
        System.out.println("Sin espacios: '" + limpio + "'");
        System.out.println("Reemplazo: " + reemplazo);

        System.out.println("Palabras:");
        for (String palabra : palabras) {
            System.out.println("- " + palabra);
        }
    }

    public static void demostrarInmutabilidad() {
        String texto = "Hola";

        String nuevo = texto.concat(" Mundo");

        System.out.println("Original: " + texto);
        System.out.println("Nuevo: " + nuevo);

        System.out.println("¿Son el mismo objeto? " + (texto == nuevo));
    }

    public static void usarStringBuilder() {
        StringBuilder sb = new StringBuilder();

        sb.append("Java ");
        sb.append("es ");
        sb.append("muy ");
        sb.append("eficiente ");
        sb.append("para ");
        sb.append("manejar ");
        sb.append("texto.");

        System.out.println("Párrafo: " + sb.toString());
    }
}