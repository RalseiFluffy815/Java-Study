/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Algorithms;

import Algorithms.Matrix;
import java.util.ArrayList;

/**
 *
 * @author ubuntu
 */
public class AlgorithmsMain {
    public static void main(String[] args){
//        int size = 2;
//        ArrayList<ArrayList<Integer>> matrixA = new ArrayList<>();
//        ArrayList<ArrayList<Integer>> matrixB = new ArrayList<>();
//        
//        // Crear espacions para matriz
//        for(int i = 0; i < size; i++){
//            matrixA.add(new ArrayList<Integer>());
//            matrixB.add(new ArrayList<Integer>());
//        }
//        
//        //Rellenar matriz A
//        for(int i = 0; i < size; i++){
//            for(int j = 0; j < size; j++){
//                matrixA.get(i).add(j + 1);
//            }
//        }
//        
//        //Rellenar matriz B
//        for(int i = 0; i < size; i++){
//            for(int j = 0; j < size; j++){
//                matrixB.get(i).add(j + 1);
//            }
//        }
//        
//        System.out.println(matrixA);
//        System.out.println(matrixB);
        
        // int matrixMultiply = Matrix.multiplyMatrixTrad(matrixA, matrixB);
        // System.out.println(matrixMultiply);
        
        // ======================
        
//        System.out.println("Multiplicacion de matriz con array nativos");
//        int[][] matrizA = Matrix.fillMatrix(1000);
//        int[][] matrizB = Matrix.fillMatrix(1000);
//        System.out.println(matrizA.length);
//        System.out.println(matrizB.length);
//        long resultado = Matrix.multiplyMatrixTradArray(matrizA, matrizB);
//        System.out.println(resultado);
        int n = 4096;
        int[][] matrixA = Matrix.fillMatrix(n);
        int[][] matrixB = Matrix.fillMatrix(n);
        
        long startTime = System.nanoTime();
        int[][] mStrassen = Matrix.strassen(matrixA, matrixB);
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        System.out.println("Tiempo de ejecucion: " + duration / 1000000.0 + "milisegundos");
    }
    
}
