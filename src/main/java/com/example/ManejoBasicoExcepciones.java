package com.example;

public class ManejoBasicoExcepciones {
    public static void ejemploTryCatchDivision() {
        try {
        } catch (ArithmeticException e) {
            System.out.println("Error div 0");
        }
    }

    public static void ejemploBloqueFinally() {
        try {
            System.out.println("Try");
        } finally {
            System.out.println("Finally");
        }
    }
}