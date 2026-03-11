package com.example;

public class Operadores {
    public static void demostrarAritmeticos() {
        System.out.println(10 + 5);
        System.out.println(10 - 5);
        System.out.println(10 * 5);
        System.out.println(10 / 2);
        System.out.println(10 % 3);
    }

    public static void demostrarIncrementoDecremento() {
        int x = 5;
        x++;
        System.out.println(x);
        x--;
        System.out.println(x);
    }

    public static void demostrarRelacionales() {
        System.out.println(10 > 5);
        System.out.println(10 == 10);
        System.out.println(10 != 5);
    }

    public static void demostrarLogicos() {
        System.out.println(true && false);
        System.out.println(true || false);
        System.out.println(!true);
    }

    public static void demostrarAsignacionCompuesta() {
        int x = 10;
        x += 5;
        System.out.println(x);
    }

    public static void demostrarOperadorTernario() {
        int edad = 20;
        String res = (edad >= 18) ? "Si" : "No";
        System.out.println(res);
    }
}