/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Algorithms;

import java.util.ArrayList;
import java.lang.Math;
import java.util.Arrays;

/**
 *
 * @author ubuntu
 */
public class Matrix {
    
    public static Integer multiplyMatrixTrad(ArrayList<ArrayList<Integer>> A, ArrayList<ArrayList<Integer>> B){
        System.out.println("Multiplicar matriz");
        long startTime = System.nanoTime();
        int lenA = A.size();
        int lenB = B.size();
        if(lenA != lenB){
            System.out.println("Las matrices deben contener la misma cantidad");
            return 0;
        }
        
        int c = 0;
        for(int i = 0; i < lenA; i++){
            ArrayList<Integer> rowA = A.get(i);
            for(int j = 0; j < lenA; j++){
                int valorA = rowA.get(j);
                ArrayList<Integer> columnB = B.get(j);
                for(int k = 0; k < lenA; k++){
                    c = c + (valorA * columnB.get(k));
                }
            }
        }
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        System.out.println("El tiempo de duracion del algoritmo multiplyMatrix:" + duration / 1000000.0);
        return c;
    }
    
    public static int[][] multiplicarTradicional(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n]; // Creamos la matriz resultado

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n; k++) { // Optimización: K en el segundo bucle mejora el acceso a memoria
                for (int j = 0; j < n; j++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C; // Retornamos la matriz completa
    }

    public static int[][] fillMatrix(int n){
        int[][] matrix = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                matrix[i][j] = (int) (Math.random() * 10);
            }
        }
        return matrix;
    }

    public static void printMatrix(int[][] matrix){
        System.out.println("=============================================");
        for(int[] fila : matrix){
            for(int valor : fila){
                System.out.print(valor + " ");
            }
            System.out.println();
        }
        System.out.println("=============================================");
    }

    public static void printMatrix3D(int[][][] matrix){
        System.out.println("=============================================");
        for(int[][] current : matrix){    
            for(int[] fila : current){
                for(int valor : fila){
                    System.out.print(valor + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("=============================================");
    }

    public static int[][] strassen(int[][] A, int[][] B){
        int lenRow = A.length;
        int[][] c = new int[A.length][A.length];
        if(lenRow <= 64){
            return multiplicarTradicional(A, B);
        }
        int[][][] mA = split(A);
        int[][][] mB = split(B);

        int[][] m1 = strassen(suma(mA[0], mA[3]), suma(mB[0], mB[3]));
        int[][] m2 = strassen(suma(mA[2], mA[3]), mB[0]);
        int[][] m3 = strassen(mA[0], resta(mB[1], mB[3]));
        int[][] m4 = strassen(mA[3], resta(mB[2], mB[0]));
        int[][] m5 = strassen(suma(mA[0], mA[1]), mB[3]);
        int[][] m6 = strassen(resta(mA[2], mA[0]), suma(mB[0], mB[1]));
        int[][] m7 = strassen(resta(mA[1], mA[3]), suma(mB[2], mB[3]));

        int[][] c11 = suma(resta(suma(m1, m4), m5), m7);
        int[][] c12 = suma(m3, m5);
        int[][] c21 = suma(m2, m4);
        int[][] c22 = suma(suma(resta(m1, m2), m3), m6);

        c = join(c11, c12, c21, c22, c);

        return c;
    }

    public static int[][][] split(int[][] A){
        int len = A[0].length; // 8
        int mid = len / 2; // 4
        int[][] mtA = new int[mid][mid];
        int[][] mtB = new int[mid][mid];
        int[][] mtC = new int[mid][mid];
        int[][] mtD = new int[mid][mid];

        for(int i = 0; i < mid; i++){ // i < mid -> i < 3
            for(int j = 0; j < mid; j++){
                mtA[i][j] = A[i][j]; // [0][0] -> [0][0] 11
                mtC[i][j] = A[i + mid][j]; // [0][0] -> [4][0] 21
                mtB[i][j] = A[i][j + mid]; // [0][0] -> [0][4] 12
                mtD[i][j] = A[i + mid][j + mid]; // [0][0] -> [4][4] 22
            }
        }

        int[][][] arrays = new int[][][]{mtA, mtB, mtC, mtD};
        return arrays;
    }
        
    public static int[][] join(int[][] c11, int[][] c12, int[][] c21, int[][] c22, int[][] C){
        int mid = c11.length; // Si c11 es 2x2, mid es 2.

        for(int i = 0; i < mid; i++){
            for(int j = 0; j < mid; j++){
                C[i][j] = c11[i][j];                   // Top-Left
                C[i][j + mid] = c12[i][j];             // Top-Right (j + mid)
                C[i + mid][j] = c21[i][j];             // Bottom-Left (i + mid)
                C[i + mid][j + mid] = c22[i][j];       // Bottom-Right
            }
        }
        return C;
    }    
      

        public static int[][] suma(int[][] A, int[][] B){
            int len = A[0].length;
            int[][] C = new int[len][len];
            for(int i = 0; i < len; i++){
                for(int j = 0; j < len; j++){
                    C[i][j] = A[i][j] + B[i][j];
                }
            }
            return C;
        }
        
        public static int[][] resta(int[][] A, int[][] B){
            int len = A[0].length;
            int[][] C = new int[len][len];
            for(int i = 0; i < len; i++){
                for(int j = 0; j < len; j++){
                    C[i][j] = A[i][j] - B[i][j];
                }
            }
            return C;
        }
}
