package com.example;

public class ArreglosUnidimensionales {
    public static void declararCrearInicializar() {
        int[] n = {1, 2, 3};
        System.out.println(n[0]);
    }

    public static void mostrarLongitud() {
        int[] n = new int[5];
        System.out.println(n.length);
    }

    public static void recorrerConForClasico() {
        int[] n = {10, 20};
        for (int i = 0; i < n.length; i++) {
            System.out.println(n[i]);
        }
    }

    public static void recorrerConForEach() {
        int[] n = {10, 20};
        for (int x : n) {
            System.out.println(x);
        }
    }
}