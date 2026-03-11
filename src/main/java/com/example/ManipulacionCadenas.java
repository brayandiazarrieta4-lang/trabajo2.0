package com.example;

public class ManipulacionCadenas {
    public static void demostrarConcatenacion() {
        String s1 = "Hola";
        String s2 = "Mundo";
        System.out.println(s1 + " " + s2);
        System.out.println(s1.concat(s2));
    }

    public static void demostrarMetodosUtiles() {
        String s = " Java ";
        System.out.println(s.length());
        System.out.println(s.trim());
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.charAt(1));
        System.out.println(s.contains("J"));
    }

    public static void demostrarInmutabilidad() {
        String s = "Original";
        s.concat(" Cambio");
        System.out.println(s);
    }

    public static void usarStringBuilder() {
        StringBuilder sb = new StringBuilder();
        sb.append("A").append("B").append("C");
        System.out.println(sb.toString());
    }
}