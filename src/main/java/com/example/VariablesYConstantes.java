package com.example;

public class VariablesYConstantes {
    public static void demostrarDeclaracionAsignacion() {
        int numero = 10;
        String texto = "Hola";
        System.out.println(numero);
        System.out.println(texto);
    }

    public static void demostrarConvencionesNombres() {
        int miVariableEntera = 100;
        String nombreUsuario = "Admin";
        System.out.println(miVariableEntera);
        System.out.println(nombreUsuario);
    }

    public static void demostrarConstantes() {
        final double IVA = 0.19;
        final int MAXIMO = 500;
        System.out.println(IVA);
        System.out.println(MAXIMO);
    }
}