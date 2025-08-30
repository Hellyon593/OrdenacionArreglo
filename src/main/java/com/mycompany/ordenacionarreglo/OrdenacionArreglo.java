/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ordenacionarreglo;

/**
 *
 * @author SERVER
 */
   public class OrdenacionArreglo {

    // Escribe un programa que incluya una matriz bidimensional con valores numéricos 
    //(puede ser una matriz pequeña de 3x3).   
       public static void main(String[] args) {
        
        int[][] matriz = {
            {9, 2, 7},
            {5, 1, 8},
            {3, 6, 4}
        };
        //Muestra la matriz original y la matriz con la fila ordenada.   
        System.out.println("Matriz Original:");
        matrizA(matriz);

        ordenarFila(matriz, 0);

        System.out.println("Matriz con la fila 1 ordenada:");
        matrizA(matriz);
    }
       
    public static void matrizA(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }

    // Implementa una función que ordene una fila específica de la matriz en 
    //orden ascendente utilizando un algoritmo de ordenación de tu elección 
    //(por ejemplo, Bubble Sort o QuickSort).
    
    public static void ordenarFila(int[][] matriz, int fila) {
        int n = matriz[fila].length;

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (matriz[fila][j] > matriz[fila][j + 1]) {
                    int temp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j + 1];
                    matriz[fila][j + 1] = temp;
                }
            }
        }
    }

    
}
