package com.example;

public class EstructurasCondicionales {
    public static void ejemploIf() {
        if (10 > 5) {
            System.out.println("Es mayor");
        }
    }

    public static void ejemploIfElse() {
        if (5 > 10) {
            System.out.println("Si");
        } else {
            System.out.println("No");
        }
    }

    public static void ejemploIfElseIfElse() {
        int x = 10;
        if (x > 10) {
            System.out.println("A");
        } else if (x < 10) {
            System.out.println("B");
        } else {
            System.out.println("C");
        }
    }

    public static void ejemploSwitch() {
        int op = 1;
        switch (op) {
            case 1: System.out.println("Uno"); break;
            default: System.out.println("Otro");
        }
    }
}