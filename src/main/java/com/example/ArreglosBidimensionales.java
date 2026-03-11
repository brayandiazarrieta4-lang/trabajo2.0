package com.example;

public class ArreglosBidimensionales {
    public static void declararCrearMatrices() {
        int[][] matriz = new int[2][2];
        matriz[0][0] = 1;
        matriz[0][1] = 2;
        matriz[1][0] = 3;
        matriz[1][1] = 4;
        System.out.println(matriz[0][0]);
    }

    public static void recorrerMatriz() {
        int[][] m = {{1, 2}, {3, 4}};
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void ejemploUsosTipos() {
        String[][] tabla = {{"A", "B"}, {"C", "D"}};
        System.out.println(tabla[0][0]);
    }
}