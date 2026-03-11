package com.example;

public class ConversionDeTipos {
    public static void demostrarCastingImplicito() {
        int entero = 50;
        double decimal = entero;
        System.out.println(decimal);
    }

    public static void demostrarCastingExplicito() {
        double decimal = 10.99;
        int entero = (int) decimal;
        System.out.println(entero);
    }

    public static void demostrarProblemasDePrecision() {
        double d = 123456789.123456789;
        float f = (float) d;
        System.out.println(d);
        System.out.println(f);
    }
}