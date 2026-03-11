package com.example;

public class TiposDeDatosPrimitivos {
    public static void demostrarEnteros() {
        byte b = 120;
        short s = 30000;
        int i = 1000000;
        long l = 1000000000L;
        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
    }

    public static void demostrarFlotantes() {
        float f = 10.5f;
        double d = 20.99;
        System.out.println(f);
        System.out.println(d);
    }

    public static void demostrarCaracteres() {
        char letra = 'A';
        System.out.println(letra);
    }

    public static void demostrarBooleanos() {
        boolean esReal = true;
        boolean esFalso = false;
        System.out.println(esReal);
        System.out.println(esFalso);
    }
}