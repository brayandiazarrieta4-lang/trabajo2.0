package com.example;

public class MetodosEstaticosSimples {
    public static void ejemploDeclaracionLlamada() {
        System.out.println("Llamada simple");
    }

    public static void ejemploPasoParametros(String msg, int n) {
        System.out.println(msg + " " + n);
    }

    public static int ejemploRetornoValores() {
        return 100;
    }

    public static void ejemploSobrecarga() {
        System.out.println("Vacio");
    }

    public static void ejemploSobrecarga(int x) {
        System.out.println("Con valor: " + x);
    }
}