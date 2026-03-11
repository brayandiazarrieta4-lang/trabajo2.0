package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Tema: Variables ---");
        VariablesYConstantes.demostrarDeclaracionAsignacion();
        
        System.out.println("--- Tema: Primitivos ---");
        TiposDeDatosPrimitivos.demostrarEnteros();
        
        System.out.println("--- Tema: Conversion ---");
        ConversionDeTipos.demostrarCastingImplicito();
        
        System.out.println("--- Tema: Operadores ---");
        Operadores.demostrarAritmeticos();
        
        System.out.println("--- Tema: Condicionales ---");
        EstructurasCondicionales.ejemploIf();
        
        System.out.println("--- Tema: Bucles ---");
        EstructurasDeRepeticion.ejemploForClasico();
        
        System.out.println("--- Tema: Arreglos ---");
        ArreglosUnidimensionales.recorrerConForEach();
        
        System.out.println("--- Tema: Excepciones ---");
        ManejoBasicoExcepciones.ejemploTryCatchDivision();
    }
}