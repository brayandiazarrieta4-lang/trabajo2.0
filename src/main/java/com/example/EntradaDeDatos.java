package com.example;

import java.util.Scanner;

public class EntradaDeDatos {
    public static void leerVariosTipos() {
        try (Scanner sc = new Scanner(System.in)) {
            int i = sc.nextInt();
            double d = sc.nextDouble();
            String s = sc.next();
            System.out.println(i + " " + d + " " + s);
        }
    }

    public static void manejarSaltoDeLineaPendiente() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String texto = sc.nextLine();
        System.out.println(n + texto);
    }
}